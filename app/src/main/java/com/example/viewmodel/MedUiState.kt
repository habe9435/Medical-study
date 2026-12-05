package com.example.viewmodel

import com.example.data.local.FlashcardReviewEntity
import com.example.data.local.QuestionAttemptEntity
import com.example.model.ChatMessage
import com.example.model.ErrorType
import com.example.model.ExamTrack
import com.example.model.FlashcardItem
import com.example.model.McqQuestion
import com.example.model.Subject

enum class QBankMode {
    TUTOR,
    TIMED_EXAM
}

sealed interface AiGenState {
    data object Idle : AiGenState
    data object Loading : AiGenState
    data class Success(val question: McqQuestion) : AiGenState
    data class Error(val message: String) : AiGenState
}

sealed interface TutorUiState {
    data object Idle : TutorUiState
    data object Loading : TutorUiState
    data class Streaming(val partialText: String) : TutorUiState
    data class Error(val message: String) : TutorUiState
}

data class SubjectProgress(
    val subject: Subject,
    val totalQuestions: Int,
    val attemptedUnique: Int,
    val totalAttempts: Int,
    val correctAttempts: Int
) {
    val accuracyPercent: Int
        get() = if (totalAttempts == 0) 0 else ((correctAttempts * 100f) / totalAttempts).toInt()
}

data class TimedExamSummary(
    val totalQuestions: Int,
    val answeredCount: Int,
    val correctCount: Int,
    val weakSubjects: List<Subject>,
    val durationSecondsUsed: Int
)

data class QBankSessionState(
    val isActive: Boolean = false,
    val mode: QBankMode = QBankMode.TUTOR,
    val selectedSubjectFilter: Subject? = null,
    val queue: List<McqQuestion> = emptyList(),
    val currentIndex: Int = 0,
    val selectedAnswers: Map<String, Int> = emptyMap(),
    val flaggedErrorTypes: Map<String, ErrorType> = emptyMap(),
    val remainingSeconds: Int = 0,
    val totalSecondsAllocated: Int = 0,
    val isExamFinished: Boolean = false,
    val showProbeHint: Boolean = false,
    val aiSimilarState: AiGenState = AiGenState.Idle
) {
    val currentQuestion: McqQuestion?
        get() = queue.getOrNull(currentIndex)
}

data class FlashcardSessionState(
    val selectedSubject: Subject? = null,
    val onlyDue: Boolean = false,
    val currentIndex: Int = 0,
    val isFlipped: Boolean = false
)

data class MedDashboardStats(
    val totalAttempted: Int = 0,
    val overallAccuracyPercent: Int = 0,
    val streakDays: Int = 1,
    val dueFlashcardsCount: Int = 0,
    val masteredFlashcardsCount: Int = 0,
    val subjectProgress: List<SubjectProgress> = emptyList(),
    val topErrorPatterns: List<Pair<ErrorType, Int>> = emptyList()
)

sealed interface ApiKeyValidationState {
    data object Idle : ApiKeyValidationState
    data object Validating : ApiKeyValidationState
    data class Valid(val modelName: String) : ApiKeyValidationState
    data class Invalid(val message: String) : ApiKeyValidationState
}

data class MedAppState(
    val selectedTrack: ExamTrack = ExamTrack.USMLE_STEP_3,
    val allQuestions: List<McqQuestion> = emptyList(),
    val allFlashcards: List<FlashcardItem> = emptyList(),
    val flashcardReviews: Map<String, FlashcardReviewEntity> = emptyMap(),
    val recentAttempts: List<QuestionAttemptEntity> = emptyList(),
    val dashboardStats: MedDashboardStats = MedDashboardStats(),
    val qBankSession: QBankSessionState = QBankSessionState(),
    val flashcardSession: FlashcardSessionState = FlashcardSessionState(),
    val tutorMessages: List<ChatMessage> = emptyList(),
    val tutorState: TutorUiState = TutorUiState.Idle,
    val customApiKey: String = "",
    val validatedModel: String = "gemini-2.5-flash",
    val apiKeyValidationState: ApiKeyValidationState = ApiKeyValidationState.Idle,
    val statusBanner: String? = null
)
