package com.example.data.local

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import kotlinx.coroutines.flow.Flow

@Dao
interface MedDao {
    @Query("SELECT * FROM question_attempts ORDER BY timestampMillis DESC")
    fun getAllAttempts(): Flow<List<QuestionAttemptEntity>>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertAttempt(attempt: QuestionAttemptEntity)

    @Query("DELETE FROM question_attempts")
    suspend fun clearAttempts()

    @Query("SELECT * FROM flashcard_reviews")
    fun getAllFlashcardReviews(): Flow<List<FlashcardReviewEntity>>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun upsertFlashcardReview(review: FlashcardReviewEntity)

    @Query("DELETE FROM flashcard_reviews")
    suspend fun clearFlashcardReviews()

    @Query("SELECT * FROM custom_ai_questions ORDER BY createdAtMillis DESC")
    fun getCustomAiQuestions(): Flow<List<CustomQuestionEntity>>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertCustomAiQuestion(question: CustomQuestionEntity)
}
