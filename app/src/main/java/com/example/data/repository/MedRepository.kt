package com.example.data.repository

import android.content.Context
import android.util.Log
import com.example.data.ClinicalReferenceData
import com.example.data.FlashcardBankData
import com.example.data.local.CustomQuestionEntity
import com.example.data.local.FlashcardReviewEntity
import com.example.data.local.MedDatabase
import com.example.data.local.PreferencesStore
import com.example.data.local.QuestionAttemptEntity
import com.example.data.local.UserSettings
import com.example.model.ErrorType
import com.example.model.ExamTrack
import com.example.model.FlashcardItem
import com.example.model.FlashcardRating
import com.example.model.GuidelineDiscrepancy
import com.example.model.McqQuestion
import com.example.model.OnCourseExplanation
import com.example.model.OptionAudit
import com.example.model.Subject
import com.example.model.ThreeWayDiscrimination
import java.util.concurrent.TimeUnit
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.catch
import kotlinx.coroutines.flow.map

private const val TAG = "MedRepository"

class MedRepository(context: Context) {

    private val db = MedDatabase.getInstance(context)
    private val dao = db.medDao()
    private val prefs = PreferencesStore(context)

    val userSettings: Flow<UserSettings> = prefs.userSettings

    val attempts: Flow<List<QuestionAttemptEntity>> = dao.getAllAttempts()
        .catch { e ->
            Log.e(TAG, "Error loading question attempts", e)
            emit(emptyList())
        }

    val flashcardReviews: Flow<Map<String, FlashcardReviewEntity>> = dao.getAllFlashcardReviews()
        .map { list -> list.associateBy { it.cardId } }
        .catch { e ->
            Log.e(TAG, "Error loading flashcard reviews", e)
            emit(emptyMap())
        }

    val customAiQuestions: Flow<List<McqQuestion>> = dao.getCustomAiQuestions()
        .map { entities -> entities.mapNotNull { entityToQuestion(it) } }
        .catch { e ->
            Log.e(TAG, "Error loading custom AI questions", e)
            emit(emptyList())
        }

    fun getAllStaticQuestions(): List<McqQuestion> = ClinicalReferenceData.allQuestions

    fun getAllFlashcards(): List<FlashcardItem> = FlashcardBankData.cards

    suspend fun setSelectedTrack(track: ExamTrack) {
        prefs.setExamTrack(track)
    }

    suspend fun saveCustomApiKey(apiKey: String, modelName: String) {
        prefs.setCustomApiKey(apiKey, modelName)
    }

    suspend fun clearCustomApiKey() {
        prefs.clearCustomApiKey()
    }

    suspend fun recordQuestionAttempt(
        question: McqQuestion,
        examTrack: ExamTrack,
        selectedIndex: Int,
        errorType: ErrorType
    ) {
        try {
            val isCorrect = selectedIndex == question.correctIndex
            dao.insertAttempt(
                QuestionAttemptEntity(
                    questionId = question.id,
                    subjectName = question.subject.name,
                    topic = question.topic,
                    examTrackName = examTrack.name,
                    selectedIndex = selectedIndex,
                    isCorrect = isCorrect,
                    errorTypeName = if (isCorrect) ErrorType.NONE.name else errorType.name
                )
            )
            val todayEpochDay = TimeUnit.MILLISECONDS.toDays(System.currentTimeMillis())
            prefs.recordStudyActivityToday(todayEpochDay)
        } catch (e: Exception) {
            Log.e(TAG, "Failed to record question attempt", e)
        }
    }

    suspend fun updateAttemptErrorType(attempt: QuestionAttemptEntity, errorType: ErrorType) {
        try {
            dao.insertAttempt(attempt.copy(errorTypeName = errorType.name))
        } catch (e: Exception) {
            Log.e(TAG, "Failed to update attempt error type", e)
        }
    }

    suspend fun reviewFlashcard(
        cardId: String,
        rating: FlashcardRating,
        existing: FlashcardReviewEntity?
    ) {
        try {
            val now = System.currentTimeMillis()
            val prevEase = existing?.easeFactor ?: 2.5f
            val prevReps = existing?.repetitions ?: 0
            val prevInterval = existing?.intervalDays ?: 0

            val (newReps, newInterval, newEase) = when (rating) {
                FlashcardRating.AGAIN -> Triple(0, 0, maxOf(1.3f, prevEase - 0.2f))
                FlashcardRating.HARD -> Triple(
                    prevReps + 1,
                    maxOf(1, if (prevInterval == 0) 1 else (prevInterval * 1.2f).toInt()),
                    maxOf(1.3f, prevEase - 0.1f)
                )
                FlashcardRating.GOOD -> Triple(
                    prevReps + 1,
                    when (prevReps) {
                        0 -> 1
                        1 -> 3
                        else -> maxOf(3, (prevInterval * prevEase).toInt())
                    },
                    prevEase
                )
                FlashcardRating.EASY -> Triple(
                    prevReps + 1,
                    maxOf(4, if (prevInterval == 0) 4 else (prevInterval * prevEase * 1.3f).toInt()),
                    minOf(3.0f, prevEase + 0.15f)
                )
            }

            val nextReviewMillis = if (rating == FlashcardRating.AGAIN) {
                now + TimeUnit.MINUTES.toMillis(5)
            } else {
                now + TimeUnit.DAYS.toMillis(newInterval.toLong())
            }

            dao.upsertFlashcardReview(
                FlashcardReviewEntity(
                    cardId = cardId,
                    repetitions = newReps,
                    intervalDays = newInterval,
                    easeFactor = newEase,
                    lastRatingName = rating.name,
                    nextReviewAtMillis = nextReviewMillis,
                    lastReviewedAtMillis = now
                )
            )
            val todayEpochDay = TimeUnit.MILLISECONDS.toDays(now)
            prefs.recordStudyActivityToday(todayEpochDay)
        } catch (e: Exception) {
            Log.e(TAG, "Failed to save flashcard review", e)
        }
    }

    suspend fun saveCustomAiQuestion(question: McqQuestion) {
        try {
            val sep = "|||"
            val auditSep = ";;;"
            val vitalsStr = question.vitalsAndLabs.joinToString(sep)
            val optionsStr = question.options.joinToString(sep)
            val auditStr = question.explanation.phase3Audit.joinToString(sep) { audit ->
                "${audit.letter}$auditSep${audit.optionText}$auditSep${audit.isCorrect}$auditSep${audit.analysis}"
            }
            dao.insertCustomAiQuestion(
                CustomQuestionEntity(
                    id = question.id,
                    subjectName = question.subject.name,
                    topic = question.topic,
                    stem = question.stem,
                    vitalsSerialized = vitalsStr,
                    leadInQuestion = question.leadInQuestion,
                    optionsSerialized = optionsStr,
                    correctIndex = question.correctIndex,
                    phase1Probe = question.explanation.phase1Probe,
                    phase2Solve = question.explanation.phase2Solve,
                    phase3AuditSerialized = auditStr,
                    phase4Pearl = question.explanation.phase4Pearl,
                    phase5Synapses = question.explanation.phase5Synapses,
                    initialStep = question.explanation.threeWay.initialStep,
                    nextBestStep = question.explanation.threeWay.nextBestStep,
                    confirmatoryTest = question.explanation.threeWay.confirmatoryTest,
                    internationalStandard = question.guidelineDiscrepancy?.internationalStandard.orEmpty(),
                    localEthiopianApproach = question.guidelineDiscrepancy?.localEthiopianApproach.orEmpty(),
                    whyTheyDiffer = question.guidelineDiscrepancy?.whyTheyDiffer.orEmpty(),
                    sourceCitation = question.sourceCitation
                )
            )
        } catch (e: Exception) {
            Log.e(TAG, "Failed to save AI-generated question", e)
        }
    }

    suspend fun resetAllProgress() {
        try {
            dao.clearAttempts()
            dao.clearFlashcardReviews()
        } catch (e: Exception) {
            Log.e(TAG, "Failed to reset progress", e)
        }
    }

    private fun entityToQuestion(entity: CustomQuestionEntity): McqQuestion? {
        return try {
            val sep = "|||"
            val auditSep = ";;;"
            val subject = Subject.valueOf(entity.subjectName)
            val vitals = entity.vitalsSerialized.split(sep).filter { it.isNotBlank() }
            val options = entity.optionsSerialized.split(sep).filter { it.isNotBlank() }
            val audits = entity.phase3AuditSerialized.split(sep).mapNotNull { row ->
                val parts = row.split(auditSep)
                if (parts.size >= 4) {
                    OptionAudit(
                        letter = parts[0],
                        optionText = parts[1],
                        isCorrect = parts[2].toBooleanStrictOrNull() ?: false,
                        analysis = parts[3]
                    )
                } else null
            }
            val discrepancy = if (entity.internationalStandard.isNotBlank() && entity.localEthiopianApproach.isNotBlank()) {
                GuidelineDiscrepancy(
                    internationalStandard = entity.internationalStandard,
                    localEthiopianApproach = entity.localEthiopianApproach,
                    whyTheyDiffer = entity.whyTheyDiffer
                )
            } else null

            McqQuestion(
                id = entity.id,
                subject = subject,
                topic = entity.topic,
                priorityTracks = ExamTrack.entries,
                stem = entity.stem,
                vitalsAndLabs = vitals,
                leadInQuestion = entity.leadInQuestion,
                options = options,
                correctIndex = entity.correctIndex,
                explanation = OnCourseExplanation(
                    phase1Probe = entity.phase1Probe,
                    phase2Solve = entity.phase2Solve,
                    phase3Audit = audits,
                    phase4Pearl = entity.phase4Pearl,
                    phase4TableTitle = "AI Clinical Pearl Summary",
                    phase4Headers = listOf("Decision Anchor", "Action / Rule"),
                    phase4Rows = listOf(
                        listOf("Initial Step", entity.initialStep),
                        listOf("Next Best Step", entity.nextBestStep),
                        listOf("Confirmatory Test", entity.confirmatoryTest)
                    ),
                    phase5Synapses = entity.phase5Synapses,
                    threeWay = ThreeWayDiscrimination(
                        initialStep = entity.initialStep,
                        nextBestStep = entity.nextBestStep,
                        confirmatoryTest = entity.confirmatoryTest
                    )
                ),
                guidelineDiscrepancy = discrepancy,
                sourceCitation = entity.sourceCitation,
                isAiGenerated = true
            )
        } catch (e: Exception) {
            Log.e(TAG, "Failed to deserialize AI question ${entity.id}", e)
            null
        }
    }
}
