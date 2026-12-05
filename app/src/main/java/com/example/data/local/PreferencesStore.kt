package com.example.data.local

import android.content.Context
import android.util.Log
import androidx.datastore.core.DataStore
import androidx.datastore.preferences.core.Preferences
import androidx.datastore.preferences.core.edit
import androidx.datastore.preferences.core.emptyPreferences
import androidx.datastore.preferences.core.intPreferencesKey
import androidx.datastore.preferences.core.longPreferencesKey
import androidx.datastore.preferences.core.stringPreferencesKey
import androidx.datastore.preferences.preferencesDataStore
import com.example.model.ExamTrack
import java.io.IOException
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.catch
import kotlinx.coroutines.flow.map

private const val TAG = "PreferencesStore"
private val Context.medDataStore: DataStore<Preferences> by preferencesDataStore(name = "med_mastery_prefs")

data class UserSettings(
    val selectedTrack: ExamTrack = ExamTrack.USMLE_STEP_3,
    val streakDays: Int = 1,
    val lastStudyEpochDay: Long = 0L,
    val dailyGoalQuestions: Int = 20,
    val customApiKey: String = "",
    val validatedModel: String = "gemini-2.5-flash"
)

class PreferencesStore(private val context: Context) {

    private object Keys {
        val EXAM_TRACK = stringPreferencesKey("selected_exam_track")
        val STREAK_DAYS = intPreferencesKey("streak_days")
        val LAST_STUDY_EPOCH_DAY = longPreferencesKey("last_study_epoch_day")
        val DAILY_GOAL_QUESTIONS = intPreferencesKey("daily_goal_questions")
        val CUSTOM_API_KEY = stringPreferencesKey("custom_gemini_api_key")
        val VALIDATED_MODEL = stringPreferencesKey("validated_gemini_model")
    }

    val userSettings: Flow<UserSettings> = context.medDataStore.data
        .catch { exception ->
            if (exception is IOException) {
                Log.e(TAG, "Error reading DataStore preferences", exception)
                emit(emptyPreferences())
            } else {
                Log.e(TAG, "Unexpected error reading DataStore", exception)
                emit(emptyPreferences())
            }
        }
        .map { prefs ->
            val trackName = prefs[Keys.EXAM_TRACK] ?: ExamTrack.USMLE_STEP_3.name
            val track = runCatching { ExamTrack.valueOf(trackName) }.getOrDefault(ExamTrack.USMLE_STEP_3)
            UserSettings(
                selectedTrack = track,
                streakDays = prefs[Keys.STREAK_DAYS] ?: 1,
                lastStudyEpochDay = prefs[Keys.LAST_STUDY_EPOCH_DAY] ?: 0L,
                dailyGoalQuestions = prefs[Keys.DAILY_GOAL_QUESTIONS] ?: 20,
                customApiKey = prefs[Keys.CUSTOM_API_KEY] ?: "",
                validatedModel = prefs[Keys.VALIDATED_MODEL] ?: "gemini-2.5-flash"
            )
        }

    suspend fun setExamTrack(track: ExamTrack) {
        try {
            context.medDataStore.edit { prefs ->
                prefs[Keys.EXAM_TRACK] = track.name
            }
        } catch (e: Exception) {
            Log.e(TAG, "Failed to save exam track preference", e)
        }
    }

    suspend fun setCustomApiKey(apiKey: String, modelName: String) {
        try {
            context.medDataStore.edit { prefs ->
                prefs[Keys.CUSTOM_API_KEY] = apiKey.trim()
                prefs[Keys.VALIDATED_MODEL] = modelName
            }
        } catch (e: Exception) {
            Log.e(TAG, "Failed to save custom API key", e)
        }
    }

    suspend fun clearCustomApiKey() {
        try {
            context.medDataStore.edit { prefs ->
                prefs.remove(Keys.CUSTOM_API_KEY)
                prefs.remove(Keys.VALIDATED_MODEL)
            }
        } catch (e: Exception) {
            Log.e(TAG, "Failed to clear custom API key", e)
        }
    }

    suspend fun recordStudyActivityToday(epochDay: Long) {
        try {
            context.medDataStore.edit { prefs ->
                val prevDay = prefs[Keys.LAST_STUDY_EPOCH_DAY] ?: 0L
                val currentStreak = prefs[Keys.STREAK_DAYS] ?: 0
                val nextStreak = when {
                    prevDay == 0L -> 1
                    epochDay == prevDay -> maxOf(1, currentStreak)
                    epochDay == prevDay + 1L -> currentStreak + 1
                    else -> 1
                }
                prefs[Keys.LAST_STUDY_EPOCH_DAY] = epochDay
                prefs[Keys.STREAK_DAYS] = nextStreak
            }
        } catch (e: Exception) {
            Log.e(TAG, "Failed to update study streak", e)
        }
    }
}
