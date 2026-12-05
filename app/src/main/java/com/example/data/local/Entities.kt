package com.example.data.local

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "question_attempts")
data class QuestionAttemptEntity(
    @PrimaryKey(autoGenerate = true) val id: Long = 0,
    val questionId: String,
    val subjectName: String,
    val topic: String,
    val examTrackName: String,
    val selectedIndex: Int,
    val isCorrect: Boolean,
    val errorTypeName: String,
    val timestampMillis: Long = System.currentTimeMillis()
)

@Entity(tableName = "flashcard_reviews")
data class FlashcardReviewEntity(
    @PrimaryKey val cardId: String,
    val repetitions: Int,
    val intervalDays: Int,
    val easeFactor: Float,
    val lastRatingName: String,
    val nextReviewAtMillis: Long,
    val lastReviewedAtMillis: Long
)

@Entity(tableName = "custom_ai_questions")
data class CustomQuestionEntity(
    @PrimaryKey val id: String,
    val subjectName: String,
    val topic: String,
    val stem: String,
    val vitalsSerialized: String,
    val leadInQuestion: String,
    val optionsSerialized: String,
    val correctIndex: Int,
    val phase1Probe: String,
    val phase2Solve: String,
    val phase3AuditSerialized: String,
    val phase4Pearl: String,
    val phase5Synapses: String,
    val initialStep: String,
    val nextBestStep: String,
    val confirmatoryTest: String,
    val internationalStandard: String,
    val localEthiopianApproach: String,
    val whyTheyDiffer: String,
    val sourceCitation: String,
    val createdAtMillis: Long = System.currentTimeMillis()
)
