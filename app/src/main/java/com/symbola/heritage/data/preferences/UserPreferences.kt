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

    // Local user session & credential storage (salted SHA-256 hash)
    fun isSignedIn(): Boolean = prefs.getBoolean(KEY_SIGNED_IN, false)
    fun getUserEmail(): String = prefs.getString(KEY_USER_EMAIL, "") ?: ""
    fun getUserDisplayName(): String = prefs.getString(KEY_USER_NAME, "") ?: ""
    fun getUserMobile(): String = prefs.getString(KEY_USER_MOBILE, "") ?: ""
    fun getRememberMe(): Boolean = prefs.getBoolean(KEY_REMEMBER_ME, true)

    fun saveAccountCredentials(
        name: String,
        email: String,
        mobile: String,
        salt: String,
        passwordHash: String
    ) {
        prefs.edit()
            .putString(KEY_REG_NAME, name.trim())
            .putString(KEY_REG_EMAIL, email.trim().lowercase())
            .putString(KEY_REG_MOBILE, mobile.trim())
            .putString(KEY_REG_SALT, salt)
            .putString(KEY_REG_HASH, passwordHash)
            .apply()
    }

    fun getRegisteredEmail(): String = prefs.getString(KEY_REG_EMAIL, "") ?: ""
    fun getRegisteredName(): String = prefs.getString(KEY_REG_NAME, "") ?: ""
    fun getRegisteredMobile(): String = prefs.getString(KEY_REG_MOBILE, "") ?: ""
    fun getRegisteredSalt(): String = prefs.getString(KEY_REG_SALT, "") ?: ""
    fun getRegisteredHash(): String = prefs.getString(KEY_REG_HASH, "") ?: ""

    fun setSignedInSession(name: String, email: String, mobile: String, rememberMe: Boolean) {
        prefs.edit()
            .putBoolean(KEY_SIGNED_IN, true)
            .putString(KEY_USER_NAME, name.trim())
            .putString(KEY_USER_EMAIL, email.trim().lowercase())
            .putString(KEY_USER_MOBILE, mobile.trim())
            .putBoolean(KEY_REMEMBER_ME, rememberMe)
            .apply()
    }

    fun signOut() {
        prefs.edit()
            .putBoolean(KEY_SIGNED_IN, false)
            .apply()
    }

    fun clearProgress() {
        val keepOnboarding = isOnboardingDone()
        val keepTheme = getThemeMode()
        val keepSignedIn = isSignedIn()
        val keepEmail = getUserEmail()
        val keepName = getUserDisplayName()
        val keepMobile = getUserMobile()
        val keepRememberMe = getRememberMe()
        val keepRegEmail = getRegisteredEmail()
        val keepRegName = getRegisteredName()
        val keepRegMobile = getRegisteredMobile()
        val keepRegSalt = getRegisteredSalt()
        val keepRegHash = getRegisteredHash()
        prefs.edit().clear().apply()
        setOnboardingDone(keepOnboarding)
        setThemeMode(keepTheme)
        if (keepRegEmail.isNotEmpty()) {
            saveAccountCredentials(keepRegName, keepRegEmail, keepRegMobile, keepRegSalt, keepRegHash)
        }
        if (keepSignedIn) {
            setSignedInSession(keepName, keepEmail, keepMobile, keepRememberMe)
        }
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
        private const val KEY_SIGNED_IN = "auth_signed_in"
        private const val KEY_USER_EMAIL = "auth_user_email"
        private const val KEY_USER_NAME = "auth_user_name"
        private const val KEY_USER_MOBILE = "auth_user_mobile"
        private const val KEY_REMEMBER_ME = "auth_remember_me"
        private const val KEY_REG_NAME = "auth_reg_name"
        private const val KEY_REG_EMAIL = "auth_reg_email"
        private const val KEY_REG_MOBILE = "auth_reg_mobile"
        private const val KEY_REG_SALT = "auth_reg_salt"
        private const val KEY_REG_HASH = "auth_reg_hash"
    }
}
