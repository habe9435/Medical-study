package com.example.data.local

import android.content.Context
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase

@Database(
    entities = [
        QuestionAttemptEntity::class,
        FlashcardReviewEntity::class,
        CustomQuestionEntity::class
    ],
    version = 1,
    exportSchema = false
)
abstract class MedDatabase : RoomDatabase() {
    abstract fun medDao(): MedDao

    companion object {
        @Volatile
        private var INSTANCE: MedDatabase? = null

        fun getInstance(context: Context): MedDatabase {
            return INSTANCE ?: synchronized(this) {
                INSTANCE ?: Room.databaseBuilder(
                    context.applicationContext,
                    MedDatabase::class.java,
                    "med_mastery_pro.db"
                )
                    .fallbackToDestructiveMigration()
                    .build()
                    .also { INSTANCE = it }
            }
        }
    }
}
