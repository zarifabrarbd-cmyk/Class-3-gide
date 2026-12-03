package com.example.data

import android.content.Context
import androidx.datastore.preferences.core.booleanPreferencesKey
import androidx.datastore.preferences.core.edit
import androidx.datastore.preferences.core.intPreferencesKey
import androidx.datastore.preferences.core.stringPreferencesKey
import androidx.datastore.preferences.core.stringSetPreferencesKey
import androidx.datastore.preferences.preferencesDataStore
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map

private val Context.studyDataStore by preferencesDataStore(name = "class3_guide_prefs")

data class StudyUserState(
    val completedChapterIds: Set<String> = emptySet(),
    val bookmarkedChapterIds: Set<String> = emptySet(),
    val quizBestScores: Map<String, Int> = emptyMap(),
    val lastReadChapterId: String? = null,
    val darkModeOverride: Boolean? = null,
    val largeReadingText: Boolean = false,
    val hideAnswersByDefault: Boolean = false
)

class StudyPreferencesRepository(private val context: Context) {

    private object Keys {
        val COMPLETED_CHAPTERS = stringSetPreferencesKey("completed_chapters")
        val BOOKMARKED_CHAPTERS = stringSetPreferencesKey("bookmarked_chapters")
        val LAST_CHAPTER_ID = stringPreferencesKey("last_chapter_id")
        val DARK_MODE_ENABLED = booleanPreferencesKey("dark_mode_enabled")
        val DARK_MODE_SET = booleanPreferencesKey("dark_mode_set")
        val LARGE_TEXT = booleanPreferencesKey("large_text")
        val HIDE_ANSWERS_DEFAULT = booleanPreferencesKey("hide_answers_default")
        fun quizScoreKey(chapterId: String) = intPreferencesKey("quiz_score_$chapterId")
    }

    val userState: Flow<StudyUserState> = context.studyDataStore.data.map { prefs ->
        val scores = mutableMapOf<String, Int>()
        prefs.asMap().forEach { (key, value) ->
            if (key.name.startsWith("quiz_score_") && value is Int) {
                scores[key.name.removePrefix("quiz_score_")] = value
            }
        }
        val darkOverride = if (prefs[Keys.DARK_MODE_SET] == true) {
            prefs[Keys.DARK_MODE_ENABLED] ?: false
        } else {
            null
        }
        StudyUserState(
            completedChapterIds = prefs[Keys.COMPLETED_CHAPTERS] ?: emptySet(),
            bookmarkedChapterIds = prefs[Keys.BOOKMARKED_CHAPTERS] ?: emptySet(),
            quizBestScores = scores,
            lastReadChapterId = prefs[Keys.LAST_CHAPTER_ID],
            darkModeOverride = darkOverride,
            largeReadingText = prefs[Keys.LARGE_TEXT] ?: false,
            hideAnswersByDefault = prefs[Keys.HIDE_ANSWERS_DEFAULT] ?: false
        )
    }

    suspend fun setLastReadChapter(chapterId: String) {
        context.studyDataStore.edit { prefs ->
            prefs[Keys.LAST_CHAPTER_ID] = chapterId
        }
    }

    suspend fun toggleBookmark(chapterId: String) {
        context.studyDataStore.edit { prefs ->
            val current = prefs[Keys.BOOKMARKED_CHAPTERS]?.toMutableSet() ?: mutableSetOf()
            if (!current.add(chapterId)) {
                current.remove(chapterId)
            }
            prefs[Keys.BOOKMARKED_CHAPTERS] = current
        }
    }

    suspend fun toggleChapterComplete(chapterId: String) {
        context.studyDataStore.edit { prefs ->
            val current = prefs[Keys.COMPLETED_CHAPTERS]?.toMutableSet() ?: mutableSetOf()
            if (!current.add(chapterId)) {
                current.remove(chapterId)
            }
            prefs[Keys.COMPLETED_CHAPTERS] = current
        }
    }

    suspend fun recordQuizScore(chapterId: String, score: Int, totalQuestions: Int) {
        context.studyDataStore.edit { prefs ->
            val key = Keys.quizScoreKey(chapterId)
            val prev = prefs[key] ?: 0
            if (score > prev) {
                prefs[key] = score
            }
            if (totalQuestions > 0 && score * 2 >= totalQuestions) {
                val completed = prefs[Keys.COMPLETED_CHAPTERS]?.toMutableSet() ?: mutableSetOf()
                completed.add(chapterId)
                prefs[Keys.COMPLETED_CHAPTERS] = completed
            }
        }
    }

    suspend fun setDarkMode(enabled: Boolean) {
        context.studyDataStore.edit { prefs ->
            prefs[Keys.DARK_MODE_SET] = true
            prefs[Keys.DARK_MODE_ENABLED] = enabled
        }
    }

    suspend fun setLargeReadingText(enabled: Boolean) {
        context.studyDataStore.edit { prefs ->
            prefs[Keys.LARGE_TEXT] = enabled
        }
    }

    suspend fun setHideAnswersByDefault(enabled: Boolean) {
        context.studyDataStore.edit { prefs ->
            prefs[Keys.HIDE_ANSWERS_DEFAULT] = enabled
        }
    }

    suspend fun resetProgress() {
        context.studyDataStore.edit { prefs ->
            prefs.remove(Keys.COMPLETED_CHAPTERS)
            prefs.remove(Keys.BOOKMARKED_CHAPTERS)
            prefs.remove(Keys.LAST_CHAPTER_ID)
            val scoreKeys = prefs.asMap().keys.filter { it.name.startsWith("quiz_score_") }
            scoreKeys.forEach { key ->
                @Suppress("UNCHECKED_CAST")
                prefs.remove(key as androidx.datastore.preferences.core.Preferences.Key<Int>)
            }
        }
    }
}
