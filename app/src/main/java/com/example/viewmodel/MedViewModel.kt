package com.example.viewmodel

import android.app.Application
import android.util.Log
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import com.example.ai.MedAiService
import com.example.data.local.FlashcardReviewEntity
import com.example.data.local.QuestionAttemptEntity
import com.example.data.repository.MedRepository
import com.example.model.ChatMessage
import com.example.model.ErrorType
import com.example.model.ExamTrack
import com.example.model.FlashcardItem
import com.example.model.FlashcardRating
import com.example.model.McqQuestion
import com.example.model.Subject
import com.google.firebase.ai.type.Content
import com.google.firebase.ai.type.content
import java.util.UUID
import kotlinx.coroutines.CancellationException
import kotlinx.coroutines.Job
import kotlinx.coroutines.TimeoutCancellationException
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.combine
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

private const val TAG = "MedViewModel"

class MedViewModel(application: Application) : AndroidViewModel(application) {

    private val repository = MedRepository(application)
    private val aiService = MedAiService()

    private val _uiState = MutableStateFlow(
        MedAppState(
            allQuestions = repository.getAllStaticQuestions(),
            allFlashcards = repository.getAllFlashcards(),
            tutorMessages = listOf(
                ChatMessage(
                    id = "welcome_tutor",
                    isUser = false,
                    text = "Attending Med-Educator ready. Present a ward case, paste a tricky MCQ, or ask for a Socratic drill or [LOCAL] Ethiopian STG vs International reconciliation."
                )
            )
        )
    )
    val uiState: StateFlow<MedAppState> = _uiState.asStateFlow()

    private var timerJob: Job? = null
    private var tutorJob: Job? = null

    init {
        observePersistence()
    }

    private fun observePersistence() {
        viewModelScope.launch {
            combine(
                repository.userSettings,
                repository.attempts,
                repository.flashcardReviews,
                repository.customAiQuestions
            ) { settings, attempts, reviews, customQuestions ->
                val combinedQuestions = customQuestions + repository.getAllStaticQuestions()
                val stats = computeStats(
                    questions = combinedQuestions,
                    flashcards = repository.getAllFlashcards(),
                    attempts = attempts,
                    reviews = reviews,
                    streakDays = settings.streakDays
                )
                Quadruple(settings, combinedQuestions, attempts, Pair(reviews, stats))
            }.collect { (settings, combinedQuestions, attempts, reviewAndStats) ->
                val (reviews, stats) = reviewAndStats
                _uiState.update { current ->
                    val nextValidation = when {
                        current.apiKeyValidationState is ApiKeyValidationState.Validating -> current.apiKeyValidationState
                        settings.customApiKey.isNotBlank() -> ApiKeyValidationState.Valid(settings.validatedModel)
                        current.apiKeyValidationState is ApiKeyValidationState.Invalid -> current.apiKeyValidationState
                        else -> ApiKeyValidationState.Idle
                    }
                    current.copy(
                        selectedTrack = settings.selectedTrack,
                        customApiKey = settings.customApiKey,
                        validatedModel = settings.validatedModel,
                        apiKeyValidationState = nextValidation,
                        allQuestions = combinedQuestions,
                        recentAttempts = attempts,
                        flashcardReviews = reviews,
                        dashboardStats = stats
                    )
                }
            }
        }
    }

    private fun computeStats(
        questions: List<McqQuestion>,
        flashcards: List<FlashcardItem>,
        attempts: List<QuestionAttemptEntity>,
        reviews: Map<String, FlashcardReviewEntity>,
        streakDays: Int
    ): MedDashboardStats {
        val now = System.currentTimeMillis()
        val totalAttempted = attempts.size
        val correctCount = attempts.count { it.isCorrect }
        val overallAcc = if (totalAttempted == 0) 0 else ((correctCount * 100f) / totalAttempted).toInt()

        val subjectProgress = Subject.entries.map { subject ->
            val subQuestions = questions.filter { it.subject == subject }
            val subAttempts = attempts.filter { it.subjectName == subject.name }
            SubjectProgress(
                subject = subject,
                totalQuestions = subQuestions.size,
                attemptedUnique = subAttempts.map { it.questionId }.distinct().size,
                totalAttempts = subAttempts.size,
                correctAttempts = subAttempts.count { it.isCorrect }
            )
        }

        val dueCount = flashcards.count { card ->
            val rev = reviews[card.id]
            rev == null || rev.nextReviewAtMillis <= now
        }
        val masteredCount = flashcards.count { card ->
            val rev = reviews[card.id]
            rev != null && rev.intervalDays >= 3
        }

        val errorCounts = attempts
            .filter { !it.isCorrect }
            .mapNotNull { runCatching { ErrorType.valueOf(it.errorTypeName) }.getOrNull() }
            .filter { it != ErrorType.NONE }
            .groupingBy { it }
            .eachCount()
            .entries
            .sortedByDescending { it.value }
            .map { it.key to it.value }

        return MedDashboardStats(
            totalAttempted = totalAttempted,
            overallAccuracyPercent = overallAcc,
            streakDays = streakDays,
            dueFlashcardsCount = dueCount,
            masteredFlashcardsCount = masteredCount,
            subjectProgress = subjectProgress,
            topErrorPatterns = errorCounts
        )
    }

    fun selectExamTrack(track: ExamTrack) {
        viewModelScope.launch {
            repository.setSelectedTrack(track)
        }
    }

    fun validateAndSaveApiKey(rawKey: String) {
        val trimmed = rawKey.trim()
        viewModelScope.launch {
            _uiState.update { it.copy(apiKeyValidationState = ApiKeyValidationState.Validating) }
            val result = aiService.validateFreeApiKey(trimmed)
            result.fold(
                onSuccess = { modelName ->
                    repository.saveCustomApiKey(trimmed, modelName)
                    _uiState.update {
                        it.copy(
                            customApiKey = trimmed,
                            validatedModel = modelName,
                            apiKeyValidationState = ApiKeyValidationState.Valid(modelName),
                            tutorState = if (it.tutorState is TutorUiState.Error) TutorUiState.Idle else it.tutorState
                        )
                    }
                },
                onFailure = { err ->
                    _uiState.update {
                        it.copy(
                            apiKeyValidationState = ApiKeyValidationState.Invalid(
                                err.localizedMessage ?: "API key validation failed."
                            )
                        )
                    }
                }
            )
        }
    }

    fun clearCustomApiKey() {
        viewModelScope.launch {
            repository.clearCustomApiKey()
            _uiState.update {
                it.copy(
                    customApiKey = "",
                    validatedModel = "gemini-2.5-flash",
                    apiKeyValidationState = ApiKeyValidationState.Idle
                )
            }
        }
    }

    fun resetApiKeyValidationFeedback() {
        _uiState.update { current ->
            current.copy(
                apiKeyValidationState = if (current.customApiKey.isNotBlank()) {
                    ApiKeyValidationState.Valid(current.validatedModel)
                } else {
                    ApiKeyValidationState.Idle
                }
            )
        }
    }

    fun startQBankSession(subject: Subject?, mode: QBankMode, questionCount: Int = 10) {
        timerJob?.cancel()
        val state = _uiState.value
        val track = state.selectedTrack
        val pool = state.allQuestions
            .filter { subject == null || it.subject == subject }
            .sortedByDescending { q -> if (track in q.priorityTracks) 1 else 0 }

        val queue = if (mode == QBankMode.TIMED_EXAM) {
            pool.shuffled().take(questionCount.coerceAtMost(pool.size))
        } else {
            pool
        }

        val allocatedSeconds = if (mode == QBankMode.TIMED_EXAM) queue.size * 75 else 0

        _uiState.update {
            it.copy(
                qBankSession = QBankSessionState(
                    isActive = true,
                    mode = mode,
                    selectedSubjectFilter = subject,
                    queue = queue,
                    currentIndex = 0,
                    remainingSeconds = allocatedSeconds,
                    totalSecondsAllocated = allocatedSeconds,
                    isExamFinished = false
                )
            )
        }

        if (mode == QBankMode.TIMED_EXAM && allocatedSeconds > 0) {
            startExamTimer()
        }
    }

    private fun startExamTimer() {
        timerJob?.cancel()
        timerJob = viewModelScope.launch {
            while (true) {
                delay(1000L)
                val session = _uiState.value.qBankSession
                if (!session.isActive || session.isExamFinished || session.mode != QBankMode.TIMED_EXAM) {
                    break
                }
                val next = session.remainingSeconds - 1
                if (next <= 0) {
                    finishTimedExam()
                    break
                } else {
                    _uiState.update {
                        it.copy(qBankSession = it.qBankSession.copy(remainingSeconds = next))
                    }
                }
            }
        }
    }

    fun selectAnswer(question: McqQuestion, optionIndex: Int) {
        val session = _uiState.value.qBankSession
        if (session.mode == QBankMode.TUTOR && session.selectedAnswers.containsKey(question.id)) {
            return // Locked in tutor mode after commitment
        }

        val updatedAnswers = session.selectedAnswers.toMutableMap().apply {
            put(question.id, optionIndex)
        }
        val defaultErrorType = if (optionIndex == question.correctIndex) ErrorType.NONE else ErrorType.SEQUENCING_ERROR
        val updatedErrors = session.flaggedErrorTypes.toMutableMap().apply {
            if (!containsKey(question.id)) put(question.id, defaultErrorType)
        }

        _uiState.update {
            it.copy(
                qBankSession = it.qBankSession.copy(
                    selectedAnswers = updatedAnswers,
                    flaggedErrorTypes = updatedErrors
                )
            )
        }

        if (session.mode == QBankMode.TUTOR) {
            viewModelScope.launch {
                repository.recordQuestionAttempt(
                    question = question,
                    examTrack = _uiState.value.selectedTrack,
                    selectedIndex = optionIndex,
                    errorType = defaultErrorType
                )
            }
        }
    }

    fun tagErrorType(question: McqQuestion, errorType: ErrorType) {
        val session = _uiState.value.qBankSession
        val updatedErrors = session.flaggedErrorTypes.toMutableMap().apply {
            put(question.id, errorType)
        }
        _uiState.update {
            it.copy(qBankSession = it.qBankSession.copy(flaggedErrorTypes = updatedErrors))
        }
        val matchingAttempt = _uiState.value.recentAttempts.firstOrNull { it.questionId == question.id }
        if (matchingAttempt != null) {
            viewModelScope.launch {
                repository.updateAttemptErrorType(matchingAttempt, errorType)
            }
        }
    }

    fun toggleProbeHint() {
        _uiState.update {
            it.copy(
                qBankSession = it.qBankSession.copy(showProbeHint = !it.qBankSession.showProbeHint)
            )
        }
    }

    fun nextQuestion() {
        _uiState.update { state ->
            val session = state.qBankSession
            if (session.currentIndex + 1 < session.queue.size) {
                state.copy(
                    qBankSession = session.copy(
                        currentIndex = session.currentIndex + 1,
                        showProbeHint = false,
                        aiSimilarState = AiGenState.Idle
                    )
                )
            } else {
                state
            }
        }
    }

    fun previousQuestion() {
        _uiState.update { state ->
            val session = state.qBankSession
            if (session.currentIndex > 0) {
                state.copy(
                    qBankSession = session.copy(
                        currentIndex = session.currentIndex - 1,
                        showProbeHint = false,
                        aiSimilarState = AiGenState.Idle
                    )
                )
            } else {
                state
            }
        }
    }

    fun finishTimedExam() {
        timerJob?.cancel()
        val session = _uiState.value.qBankSession
        if (!session.isActive || session.isExamFinished) return

        val track = _uiState.value.selectedTrack
        viewModelScope.launch {
            session.queue.forEach { q ->
                val ans = session.selectedAnswers[q.id]
                if (ans != null) {
                    val err = if (ans == q.correctIndex) ErrorType.NONE else ErrorType.SEQUENCING_ERROR
                    repository.recordQuestionAttempt(q, track, ans, err)
                }
            }
        }

        _uiState.update {
            it.copy(qBankSession = it.qBankSession.copy(isExamFinished = true))
        }
    }

    fun computeTimedExamSummary(): TimedExamSummary {
        val session = _uiState.value.qBankSession
        val answered = session.queue.count { session.selectedAnswers.containsKey(it.id) }
        val correct = session.queue.count { session.selectedAnswers[it.id] == it.correctIndex }
        val weak = session.queue
            .filter { session.selectedAnswers[it.id] != null && session.selectedAnswers[it.id] != it.correctIndex }
            .map { it.subject }
            .distinct()
        val used = (session.totalSecondsAllocated - session.remainingSeconds).coerceAtLeast(0)
        return TimedExamSummary(
            totalQuestions = session.queue.size,
            answeredCount = answered,
            correctCount = correct,
            weakSubjects = weak,
            durationSecondsUsed = used
        )
    }

    fun exitQBankSession() {
        timerJob?.cancel()
        _uiState.update { it.copy(qBankSession = QBankSessionState()) }
    }

    fun generateSimilarConcept(seedQuestion: McqQuestion) {
        viewModelScope.launch {
            _uiState.update {
                it.copy(qBankSession = it.qBankSession.copy(aiSimilarState = AiGenState.Loading))
            }
            try {
                val snap = _uiState.value
                val generated = aiService.generateSimilarConceptQuestion(
                    seedQuestion = seedQuestion,
                    examTrack = snap.selectedTrack,
                    customApiKey = snap.customApiKey,
                    preferredModel = snap.validatedModel
                )
                repository.saveCustomAiQuestion(generated)
                _uiState.update { state ->
                    val currentQueue = state.qBankSession.queue.toMutableList()
                    val insertPos = (state.qBankSession.currentIndex + 1).coerceAtMost(currentQueue.size)
                    currentQueue.add(insertPos, generated)
                    state.copy(
                        qBankSession = state.qBankSession.copy(
                            queue = currentQueue,
                            currentIndex = insertPos,
                            showProbeHint = false,
                            aiSimilarState = AiGenState.Success(generated)
                        )
                    )
                }
            } catch (e: TimeoutCancellationException) {
                Log.e(TAG, "Similar concept generation timed out", e)
                _uiState.update {
                    it.copy(
                        qBankSession = it.qBankSession.copy(
                            aiSimilarState = AiGenState.Error("Generation timed out. Please retry.")
                        )
                    )
                }
            } catch (e: CancellationException) {
                throw e
            } catch (e: Exception) {
                Log.e(TAG, "Failed to generate similar concept vignette", e)
                _uiState.update {
                    it.copy(
                        qBankSession = it.qBankSession.copy(
                            aiSimilarState = AiGenState.Error(e.localizedMessage ?: "Failed to generate vignette.")
                        )
                    )
                }
            }
        }
    }

    fun dismissSimilarState() {
        _uiState.update {
            it.copy(qBankSession = it.qBankSession.copy(aiSimilarState = AiGenState.Idle))
        }
    }

    // ===================== FLASHCARDS SRS =====================
    fun setFlashcardFilter(subject: Subject?, onlyDue: Boolean) {
        _uiState.update {
            it.copy(
                flashcardSession = FlashcardSessionState(
                    selectedSubject = subject,
                    onlyDue = onlyDue,
                    currentIndex = 0,
                    isFlipped = false
                )
            )
        }
    }

    fun flipFlashcard() {
        _uiState.update {
            it.copy(
                flashcardSession = it.flashcardSession.copy(
                    isFlipped = !it.flashcardSession.isFlipped
                )
            )
        }
    }

    fun getFilteredFlashcards(): List<FlashcardItem> {
        val state = _uiState.value
        val now = System.currentTimeMillis()
        return state.allFlashcards.filter { card ->
            val matchesSubject = state.flashcardSession.selectedSubject == null ||
                card.subject == state.flashcardSession.selectedSubject
            val isDue = !state.flashcardSession.onlyDue ||
                (state.flashcardReviews[card.id]?.nextReviewAtMillis ?: 0L) <= now
            matchesSubject && isDue
        }
    }

    fun rateFlashcard(card: FlashcardItem, rating: FlashcardRating) {
        val existing = _uiState.value.flashcardReviews[card.id]
        viewModelScope.launch {
            repository.reviewFlashcard(card.id, rating, existing)
        }
        val filtered = getFilteredFlashcards()
        _uiState.update { state ->
            val nextIdx = if (filtered.isEmpty()) 0 else (state.flashcardSession.currentIndex + 1) % filtered.size
            state.copy(
                flashcardSession = state.flashcardSession.copy(
                    currentIndex = nextIdx,
                    isFlipped = false
                )
            )
        }
    }

    fun stepFlashcard(delta: Int) {
        val filtered = getFilteredFlashcards()
        if (filtered.isEmpty()) return
        _uiState.update { state ->
            val next = (state.flashcardSession.currentIndex + delta + filtered.size) % filtered.size
            state.copy(
                flashcardSession = state.flashcardSession.copy(
                    currentIndex = next,
                    isFlipped = false
                )
            )
        }
    }

    // ===================== AI MED-EDUCATOR TUTOR =====================
    fun sendTutorMessage(promptText: String) {
        val trimmed = promptText.trim()
        if (trimmed.isEmpty()) return

        tutorJob?.cancel()
        val userMsg = ChatMessage(
            id = "u_${UUID.randomUUID()}",
            isUser = true,
            text = trimmed
        )

        val priorHistory: List<Content> = _uiState.value.tutorMessages
            .drop(1) // Skip static greeting
            .takeLast(12)
            .map { msg ->
                content(if (msg.isUser) "user" else "model") { text(msg.text) }
            }

        _uiState.update {
            it.copy(
                tutorMessages = it.tutorMessages + userMsg,
                tutorState = TutorUiState.Loading
            )
        }

        tutorJob = viewModelScope.launch {
            var latestReply = ""
            try {
                val snap = _uiState.value
                aiService.streamTutorReply(
                    history = priorHistory,
                    userPrompt = trimmed,
                    examTrack = snap.selectedTrack,
                    customApiKey = snap.customApiKey,
                    preferredModel = snap.validatedModel
                ).collect { partial ->
                    latestReply = partial
                    _uiState.update { it.copy(tutorState = TutorUiState.Streaming(partial)) }
                }
                if (latestReply.isNotBlank()) {
                    val modelMsg = ChatMessage(
                        id = "m_${UUID.randomUUID()}",
                        isUser = false,
                        text = latestReply
                    )
                    _uiState.update {
                        it.copy(
                            tutorMessages = it.tutorMessages + modelMsg,
                            tutorState = TutorUiState.Idle
                        )
                    }
                } else {
                    _uiState.update {
                        it.copy(tutorState = TutorUiState.Error("Med-Educator returned an empty response."))
                    }
                }
            } catch (e: TimeoutCancellationException) {
                Log.e(TAG, "Tutor stream timed out", e)
                _uiState.update {
                    it.copy(tutorState = TutorUiState.Error("Request timed out. Please retry."))
                }
            } catch (e: CancellationException) {
                throw e
            } catch (e: Exception) {
                Log.e(TAG, "Tutor stream failed", e)
                _uiState.update {
                    it.copy(tutorState = TutorUiState.Error(e.localizedMessage ?: "Tutor error occurred."))
                }
            }
        }
    }

    fun clearTutorChat() {
        tutorJob?.cancel()
        _uiState.update {
            it.copy(
                tutorMessages = listOf(
                    ChatMessage(
                        id = "welcome_tutor_${System.currentTimeMillis()}",
                        isUser = false,
                        text = "New clinical session started. Choose Socratic Drill, [LOCAL] Guideline Reconciliation, or paste a case."
                    )
                ),
                tutorState = TutorUiState.Idle
            )
        }
    }

    fun resetStudyProgress() {
        viewModelScope.launch {
            repository.resetAllProgress()
        }
    }
}

private data class Quadruple<A, B, C, D>(
    val first: A,
    val second: B,
    val third: C,
    val fourth: D
)
