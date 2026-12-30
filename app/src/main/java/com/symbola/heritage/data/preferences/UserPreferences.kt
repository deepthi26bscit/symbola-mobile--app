package com.symbola.heritage.data.preferences

import android.content.Context
import com.symbola.heritage.data.model.ThemeMode

class UserPreferences(context: Context) {
    private val prefs = context.getSharedPreferences(PREFS_NAME, Context.MODE_PRIVATE)

    fun isOnboardingDone(): Boolean = prefs.getBoolean(KEY_ONBOARDING_DONE, false)
    fun setOnboardingDone(done: Boolean) = prefs.edit().putBoolean(KEY_ONBOARDING_DONE, done).apply()

    fun getThemeMode(): ThemeMode {
        val raw = prefs.getString(KEY_THEME_MODE, ThemeMode.SYSTEM.name)
        return ThemeMode.entries.find { it.name == raw } ?: ThemeMode.SYSTEM
    }

    fun setThemeMode(mode: ThemeMode) = prefs.edit().putString(KEY_THEME_MODE, mode.name).apply()

    fun getBookmarkedIds(): Set<String> =
        prefs.getStringSet(KEY_BOOKMARKS, emptySet())?.toSet() ?: emptySet()

    fun setBookmarkedIds(ids: Set<String>) =
        prefs.edit().putStringSet(KEY_BOOKMARKS, ids).apply()

    fun getRecentlyViewedIds(): List<String> {
        val raw = prefs.getString(KEY_RECENT, "") ?: ""
        return if (raw.isBlank()) emptyList() else raw.split(",").filter { it.isNotBlank() }
    }

    fun setRecentlyViewedIds(ids: List<String>) =
        prefs.edit().putString(KEY_RECENT, ids.take(16).joinToString(",")).apply()

    fun getExploredIds(): Set<String> =
        prefs.getStringSet(KEY_EXPLORED, emptySet())?.toSet() ?: emptySet()

    fun setExploredIds(ids: Set<String>) =
        prefs.edit().putStringSet(KEY_EXPLORED, ids).apply()

    fun getBestQuizScore(): Int = prefs.getInt(KEY_QUIZ_BEST, 0)
    fun setBestQuizScore(score: Int) = prefs.edit().putInt(KEY_QUIZ_BEST, score).apply()

    fun getQuizzesCompleted(): Int = prefs.getInt(KEY_QUIZ_COUNT, 0)
    fun setQuizzesCompleted(count: Int) = prefs.edit().putInt(KEY_QUIZ_COUNT, count).apply()

    fun getBestStreak(): Int = prefs.getInt(KEY_BEST_STREAK, 0)
    fun setBestStreak(streak: Int) = prefs.edit().putInt(KEY_BEST_STREAK, streak).apply()

    fun clearProgress() {
        val keepOnboarding = isOnboardingDone()
        val keepTheme = getThemeMode()
        prefs.edit().clear().apply()
        setOnboardingDone(keepOnboarding)
        setThemeMode(keepTheme)
    }

    companion object {
        private const val PREFS_NAME = "symbola_heritage_prefs"
        private const val KEY_ONBOARDING_DONE = "onboarding_done"
        private const val KEY_THEME_MODE = "theme_mode"
        private const val KEY_BOOKMARKS = "bookmarks"
        private const val KEY_RECENT = "recently_viewed"
        private const val KEY_EXPLORED = "explored_ids"
        private const val KEY_QUIZ_BEST = "quiz_best_score"
        private const val KEY_QUIZ_COUNT = "quiz_completed_count"
        private const val KEY_BEST_STREAK = "best_streak"
    }
}
