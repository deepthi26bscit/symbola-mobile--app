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

    fun getBookmarkOrder(): List<String> {
        val raw = prefs.getString(KEY_BOOKMARK_ORDER, "") ?: ""
        return if (raw.isBlank()) emptyList() else raw.split(",").filter { it.isNotBlank() }
    }

    fun setBookmarkOrder(ids: List<String>) =
        prefs.edit().putString(KEY_BOOKMARK_ORDER, ids.joinToString(",")).apply()

    fun getFavoriteIds(): Set<String> =
        prefs.getStringSet(KEY_FAVORITES, emptySet())?.toSet() ?: emptySet()

    fun setFavoriteIds(ids: Set<String>) =
        prefs.edit().putStringSet(KEY_FAVORITES, ids).apply()

    fun getPersonalNotes(): Map<String, String> {
        val result = mutableMapOf<String, String>()
        prefs.all.forEach { (key, value) ->
            if (key.startsWith(KEY_NOTE_PREFIX) && value is String && value.isNotBlank()) {
                result[key.removePrefix(KEY_NOTE_PREFIX)] = value
            }
        }
        return result
    }

    fun setPersonalNote(itemId: String, note: String) {
        val trimmed = note.trim()
        val editor = prefs.edit()
        if (trimmed.isEmpty()) {
            editor.remove("$KEY_NOTE_PREFIX$itemId")
        } else {
            editor.putString("$KEY_NOTE_PREFIX$itemId", trimmed)
        }
        editor.apply()
    }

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

    // Isolated administrator credentials & security state (never cleared by user progress reset)
    fun isAdminConfigured(): Boolean = getAdminEmail().isNotEmpty() && getAdminHash().isNotEmpty()
    fun getAdminEmail(): String = prefs.getString(KEY_ADMIN_EMAIL, "") ?: ""
    fun getAdminSalt(): String = prefs.getString(KEY_ADMIN_SALT, "") ?: ""
    fun getAdminHash(): String = prefs.getString(KEY_ADMIN_HASH, "") ?: ""
    fun isAdminSignedIn(): Boolean = prefs.getBoolean(KEY_ADMIN_SIGNED_IN, false)
    fun getAdminFailedAttempts(): Int = prefs.getInt(KEY_ADMIN_FAILED_ATTEMPTS, 0)
    fun getAdminLockedUntilMs(): Long = prefs.getLong(KEY_ADMIN_LOCKED_UNTIL, 0L)

    fun saveAdminCredentials(email: String, salt: String, passwordHash: String) {
        prefs.edit()
            .putString(KEY_ADMIN_EMAIL, email.trim().lowercase())
            .putString(KEY_ADMIN_SALT, salt)
            .putString(KEY_ADMIN_HASH, passwordHash)
            .putInt(KEY_ADMIN_FAILED_ATTEMPTS, 0)
            .putLong(KEY_ADMIN_LOCKED_UNTIL, 0L)
            .apply()
    }

    fun setAdminSignedIn(signedIn: Boolean) {
        prefs.edit()
            .putBoolean(KEY_ADMIN_SIGNED_IN, signedIn)
            .apply()
    }

    fun setAdminLockoutState(failedAttempts: Int, lockedUntilMs: Long) {
        prefs.edit()
            .putInt(KEY_ADMIN_FAILED_ATTEMPTS, failedAttempts)
            .putLong(KEY_ADMIN_LOCKED_UNTIL, lockedUntilMs)
            .apply()
    }

    fun getRegisteredUserCount(): Int {
        val stored = prefs.getInt(KEY_REG_USER_COUNT, 0)
        return if (stored == 0 && getRegisteredEmail().isNotEmpty()) 1 else stored
    }

    fun setRegisteredUserCount(count: Int) {
        prefs.edit().putInt(KEY_REG_USER_COUNT, count.coerceAtLeast(0)).apply()
    }

    fun getAdminName(): String = prefs.getString(KEY_ADMIN_NAME, "") ?: ""
    fun setAdminName(name: String) = prefs.edit().putString(KEY_ADMIN_NAME, name.trim()).apply()

    fun getAdminPhone(): String = prefs.getString(KEY_ADMIN_PHONE, "") ?: ""
    fun setAdminPhone(phone: String) = prefs.edit().putString(KEY_ADMIN_PHONE, phone.trim()).apply()

    fun getAdminRoleTitle(): String =
        prefs.getString(KEY_ADMIN_ROLE, "Lead Heritage Administrator") ?: "Lead Heritage Administrator"
    fun setAdminRoleTitle(role: String) = prefs.edit().putString(KEY_ADMIN_ROLE, role.trim()).apply()

    fun getAdminBio(): String = prefs.getString(KEY_ADMIN_BIO, "") ?: ""
    fun setAdminBio(bio: String) = prefs.edit().putString(KEY_ADMIN_BIO, bio.trim()).apply()

    fun setAdminEmail(email: String) =
        prefs.edit().putString(KEY_ADMIN_EMAIL, email.trim().lowercase()).apply()

    fun getReviewedReportIds(): Set<String> =
        prefs.getStringSet(KEY_ADMIN_REVIEWED_REPORTS, emptySet())?.toSet() ?: emptySet()

    fun setReviewedReportIds(ids: Set<String>) {
        prefs.edit().putStringSet(KEY_ADMIN_REVIEWED_REPORTS, ids).apply()
    }

    fun getResolvedReportIds(): Set<String> =
        prefs.getStringSet(KEY_ADMIN_RESOLVED_REPORTS, emptySet())?.toSet() ?: emptySet()

    fun setResolvedReportIds(ids: Set<String>) {
        prefs.edit().putStringSet(KEY_ADMIN_RESOLVED_REPORTS, ids).apply()
    }

    fun getReadNotificationIds(): Set<String> =
        prefs.getStringSet(KEY_READ_NOTIFICATIONS, emptySet())?.toSet() ?: emptySet()

    fun setReadNotificationIds(ids: Set<String>) {
        prefs.edit().putStringSet(KEY_READ_NOTIFICATIONS, ids).apply()
    }

    fun getRecentSearches(): List<String> {
        val raw = prefs.getString(KEY_RECENT_SEARCHES, "") ?: ""
        return if (raw.isBlank()) emptyList()
        else raw.split("|||").map { it.trim() }.filter { it.isNotEmpty() }
    }

    fun setRecentSearches(queries: List<String>) {
        prefs.edit()
            .putString(KEY_RECENT_SEARCHES, queries.take(10).joinToString("|||"))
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
        val keepRegCount = getRegisteredUserCount()
        val keepAdminEmail = getAdminEmail()
        val keepAdminSalt = getAdminSalt()
        val keepAdminHash = getAdminHash()
        val keepAdminSignedIn = isAdminSignedIn()
        val keepAdminFailed = getAdminFailedAttempts()
        val keepAdminLockedUntil = getAdminLockedUntilMs()
        val keepReviewedReports = getReviewedReportIds()
        val keepResolvedReports = getResolvedReportIds()
        prefs.edit().clear().apply()
        setOnboardingDone(keepOnboarding)
        setThemeMode(keepTheme)
        if (keepRegEmail.isNotEmpty()) {
            saveAccountCredentials(keepRegName, keepRegEmail, keepRegMobile, keepRegSalt, keepRegHash)
        }
        setRegisteredUserCount(keepRegCount)
        if (keepSignedIn) {
            setSignedInSession(keepName, keepEmail, keepMobile, keepRememberMe)
        }
        if (keepAdminEmail.isNotEmpty() && keepAdminHash.isNotEmpty()) {
            saveAdminCredentials(keepAdminEmail, keepAdminSalt, keepAdminHash)
            setAdminSignedIn(keepAdminSignedIn)
            setAdminLockoutState(keepAdminFailed, keepAdminLockedUntil)
        }
        setReviewedReportIds(keepReviewedReports)
        setResolvedReportIds(keepResolvedReports)
    }

    companion object {
        private const val PREFS_NAME = "symbola_heritage_prefs"
        private const val KEY_ONBOARDING_DONE = "onboarding_done"
        private const val KEY_THEME_MODE = "theme_mode"
        private const val KEY_BOOKMARKS = "bookmarks"
        private const val KEY_BOOKMARK_ORDER = "bookmark_order"
        private const val KEY_FAVORITES = "favorites"
        private const val KEY_NOTE_PREFIX = "personal_note_"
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
        private const val KEY_REG_USER_COUNT = "auth_reg_user_count"
        private const val KEY_ADMIN_EMAIL = "admin_auth_email"
        private const val KEY_ADMIN_NAME = "admin_profile_name"
        private const val KEY_ADMIN_PHONE = "admin_profile_phone"
        private const val KEY_ADMIN_ROLE = "admin_profile_role"
        private const val KEY_ADMIN_BIO = "admin_profile_bio"
        private const val KEY_ADMIN_SALT = "admin_auth_salt"
        private const val KEY_ADMIN_HASH = "admin_auth_hash"
        private const val KEY_ADMIN_SIGNED_IN = "admin_auth_signed_in"
        private const val KEY_ADMIN_FAILED_ATTEMPTS = "admin_auth_failed_attempts"
        private const val KEY_ADMIN_LOCKED_UNTIL = "admin_auth_locked_until"
        private const val KEY_ADMIN_REVIEWED_REPORTS = "admin_reviewed_reports"
        private const val KEY_ADMIN_RESOLVED_REPORTS = "admin_resolved_reports"
        private const val KEY_READ_NOTIFICATIONS = "read_notifications"
        private const val KEY_RECENT_SEARCHES = "recent_searches"
    }
}
