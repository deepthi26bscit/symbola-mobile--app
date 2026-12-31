package com.symbola.heritage.viewmodel

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import com.symbola.heritage.data.auth.AdminAuthManager
import com.symbola.heritage.data.auth.AuthValidator
import com.symbola.heritage.data.auth.OtpRecoveryManager
import com.symbola.heritage.data.db.SymbolaDatabaseHelper
import com.symbola.heritage.data.model.AdminReport
import com.symbola.heritage.data.model.Category
import com.symbola.heritage.data.model.HeritageItem
import com.symbola.heritage.data.model.QuizMode
import com.symbola.heritage.data.model.QuizQuestion
import com.symbola.heritage.data.model.Region
import com.symbola.heritage.data.model.SortOrder
import com.symbola.heritage.data.model.ThemeMode
import com.symbola.heritage.data.preferences.UserPreferences
import com.symbola.heritage.data.repository.AdminAnalytics
import com.symbola.heritage.data.repository.HeritageRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update

data class QuizSessionState(
    val mode: QuizMode = QuizMode.ALL,
    val questions: List<QuizQuestion> = emptyList(),
    val currentIndex: Int = 0,
    val selectedOption: Int? = null,
    val score: Int = 0,
    val currentStreak: Int = 0,
    val maxStreakInSession: Int = 0,
    val isFinished: Boolean = false
) {
    val active: Boolean get() = questions.isNotEmpty()
    val currentQuestion: QuizQuestion? get() = questions.getOrNull(currentIndex)
    val percentScore: Int
        get() = if (questions.isEmpty()) 0 else ((score * 100f) / questions.size).toInt()
}

data class SymbolaUiState(
    val onboardingDone: Boolean = false,
    val isSignedIn: Boolean = false,
    val userEmail: String = "",
    val userDisplayName: String = "",
    val userMobile: String = "",
    val isAdminConfigured: Boolean = false,
    val isAdminSignedIn: Boolean = false,
    val adminEmail: String = "",
    val adminName: String = "",
    val adminPhone: String = "",
    val adminRoleTitle: String = "Lead Heritage Administrator",
    val adminBio: String = "",
    val adminFailedAttempts: Int = 0,
    val adminLockedUntilMs: Long = 0L,
    val registeredUserCount: Int = 0,
    val adminReports: List<AdminReport> = AdminAnalytics.defaultReports,
    val reviewedReportIds: Set<String> = emptySet(),
    val resolvedReportIds: Set<String> = emptySet(),
    val themeMode: ThemeMode = ThemeMode.SYSTEM,
    val symbolOfTheDay: HeritageItem = HeritageRepository.getSymbolOfTheDay(),
    val searchQuery: String = "",
    val selectedCategory: Category? = null,
    val selectedRegion: Region? = null,
    val sortOrder: SortOrder = SortOrder.ALPHABETICAL,
    val filteredItems: List<HeritageItem> = HeritageRepository.allItems.sortedBy { it.title },
    val bookmarkedIds: Set<String> = emptySet(),
    val bookmarkOrder: List<String> = emptyList(),
    val favoriteIds: Set<String> = emptySet(),
    val personalNotes: Map<String, String> = emptyMap(),
    val recentlyViewedIds: List<String> = emptyList(),
    val recentSearches: List<String> = emptyList(),
    val exploredIds: Set<String> = emptySet(),
    val bestQuizScorePercent: Int = 0,
    val quizzesCompleted: Int = 0,
    val bestStreak: Int = 0,
    val unlockedBadgeIds: Set<String> = emptySet(),
    val readNotificationIds: Set<String> = emptySet(),
    val quizState: QuizSessionState = QuizSessionState()
) {
    val unreadNotificationCount: Int
        get() = HeritageRepository.culturalNotifications.count { it.id !in readNotificationIds }
    val bookmarkedItems: List<HeritageItem>
        get() = bookmarkedIds.mapNotNull { HeritageRepository.getItemById(it) }.sortedBy { it.title }

    val favoriteItems: List<HeritageItem>
        get() = favoriteIds.mapNotNull { HeritageRepository.getItemById(it) }.sortedBy { it.title }

    val allSavedIds: Set<String>
        get() = bookmarkedIds + favoriteIds

    val recentlyViewedItems: List<HeritageItem>
        get() = recentlyViewedIds.mapNotNull { HeritageRepository.getItemById(it) }
}

class SymbolaViewModel(application: Application) : AndroidViewModel(application) {
    private val prefs = UserPreferences(application.applicationContext)
    private val db = SymbolaDatabaseHelper(application.applicationContext).apply {
        seedCulturalItemsIfEmpty(HeritageRepository.allItems)
    }
    private val otpRecoveryManager = OtpRecoveryManager()

    private val _uiState = MutableStateFlow(loadInitialState())
    val uiState: StateFlow<SymbolaUiState> = _uiState.asStateFlow()

    private fun loadInitialState(): SymbolaUiState {
        val bookmarks = prefs.getBookmarkedIds()
        val bookmarkOrder = prefs.getBookmarkOrder().filter { it in bookmarks } +
            bookmarks.filterNot { it in prefs.getBookmarkOrder() }
        val favorites = prefs.getFavoriteIds()
        val notes = prefs.getPersonalNotes()
        val recent = prefs.getRecentlyViewedIds()
        val explored = prefs.getExploredIds()
        val bestScore = prefs.getBestQuizScore()
        val quizCount = prefs.getQuizzesCompleted()
        val bestStreak = prefs.getBestStreak()
        return SymbolaUiState(
            onboardingDone = prefs.isOnboardingDone(),
            isSignedIn = prefs.isSignedIn(),
            userEmail = prefs.getUserEmail(),
            userDisplayName = prefs.getUserDisplayName(),
            userMobile = prefs.getUserMobile(),
            isAdminConfigured = prefs.isAdminConfigured(),
            isAdminSignedIn = prefs.isAdminSignedIn(),
            adminEmail = prefs.getAdminEmail(),
            adminName = prefs.getAdminName(),
            adminPhone = prefs.getAdminPhone(),
            adminRoleTitle = prefs.getAdminRoleTitle(),
            adminBio = prefs.getAdminBio(),
            adminFailedAttempts = prefs.getAdminFailedAttempts(),
            adminLockedUntilMs = prefs.getAdminLockedUntilMs(),
            registeredUserCount = prefs.getRegisteredUserCount(),
            adminReports = AdminAnalytics.defaultReports,
            reviewedReportIds = prefs.getReviewedReportIds(),
            resolvedReportIds = prefs.getResolvedReportIds(),
            themeMode = prefs.getThemeMode(),
            symbolOfTheDay = HeritageRepository.getSymbolOfTheDay(),
            bookmarkedIds = bookmarks,
            bookmarkOrder = bookmarkOrder,
            favoriteIds = favorites,
            personalNotes = notes,
            recentlyViewedIds = recent,
            recentSearches = prefs.getRecentSearches(),
            exploredIds = explored,
            bestQuizScorePercent = bestScore,
            quizzesCompleted = quizCount,
            bestStreak = bestStreak,
            readNotificationIds = prefs.getReadNotificationIds(),
            unlockedBadgeIds = HeritageRepository.computeUnlockedBadges(
                exploredIds = explored,
                bookmarkedIds = bookmarks + favorites,
                quizzesCompleted = quizCount,
                bestQuizPercent = bestScore
            )
        )
    }

    fun markNotificationRead(notificationId: String) {
        _uiState.update { state ->
            val updated = state.readNotificationIds + notificationId
            prefs.setReadNotificationIds(updated)
            state.copy(readNotificationIds = updated)
        }
    }

    fun markAllNotificationsRead() {
        val allIds = HeritageRepository.culturalNotifications.map { it.id }.toSet()
        prefs.setReadNotificationIds(allIds)
        _uiState.update { it.copy(readNotificationIds = allIds) }
    }

    fun completeOnboarding() {
        prefs.setOnboardingDone(true)
        _uiState.update { it.copy(onboardingDone = true) }
    }

    fun createAccount(
        name: String,
        email: String,
        mobileNumber: String,
        password: String,
        confirmPassword: String,
        rememberMe: Boolean
    ): String? {
        AuthValidator.validateDisplayName(name)?.let { return it }
        AuthValidator.validateEmail(email)?.let { return it }
        AuthValidator.validateMobileNumber(mobileNumber)?.let { return it }
        AuthValidator.validatePassword(password)?.let { return it }
        AuthValidator.validateConfirmPassword(password, confirmPassword)?.let { return it }

        val normalizedEmail = email.trim().lowercase()
        val normalizedMobile = AuthValidator.normalizeMobileNumber(mobileNumber)
        val previousEmail = prefs.getRegisteredEmail()
        val updatedCount = if (previousEmail != normalizedEmail) {
            prefs.getRegisteredUserCount() + 1
        } else {
            prefs.getRegisteredUserCount().coerceAtLeast(1)
        }
        val salt = AuthValidator.generateSalt()
        val hash = AuthValidator.hashPassword(password, salt)
        prefs.saveAccountCredentials(name, normalizedEmail, normalizedMobile, salt, hash)
        db.upsertUser(normalizedEmail, name, normalizedMobile, salt, hash)
        prefs.setRegisteredUserCount(updatedCount)
        prefs.setSignedInSession(name, normalizedEmail, normalizedMobile, rememberMe)
        _uiState.update {
            it.copy(
                isSignedIn = true,
                userDisplayName = name.trim(),
                userEmail = normalizedEmail,
                userMobile = normalizedMobile,
                registeredUserCount = updatedCount
            )
        }
        return null
    }

    fun signIn(
        email: String,
        password: String,
        rememberMe: Boolean
    ): String? {
        AuthValidator.validateEmail(email)?.let { return it }
        AuthValidator.validatePassword(password)?.let { return it }

        val normalizedEmail = email.trim().lowercase()
        val regEmail = prefs.getRegisteredEmail()
        if (regEmail.isEmpty()) {
            return "No account found yet on this device. Tap Sign Up to create an account or continue as Guest."
        }
        if (normalizedEmail != regEmail) {
            return "Email does not match the registered account on this device."
        }
        val salt = prefs.getRegisteredSalt()
        val expectedHash = prefs.getRegisteredHash()
        val actualHash = AuthValidator.hashPassword(password, salt)
        if (actualHash != expectedHash) {
            return "Incorrect password. Try again or tap Forgot Password?"
        }

        val name = prefs.getRegisteredName().ifBlank { normalizedEmail.substringBefore("@") }
        val mobile = prefs.getRegisteredMobile()
        prefs.setSignedInSession(name, normalizedEmail, mobile, rememberMe)
        _uiState.update {
            it.copy(
                isSignedIn = true,
                userDisplayName = name,
                userEmail = normalizedEmail,
                userMobile = mobile
            )
        }
        return null
    }

    fun requestRecoveryOtp(email: String): Pair<String?, String?> {
        val result = otpRecoveryManager.requestOtp(
            registeredEmail = prefs.getRegisteredEmail(),
            inputEmail = email
        )
        return result.otpCode to result.error
    }

    fun verifyRecoveryOtp(email: String, otp: String): String? =
        otpRecoveryManager.verifyOtp(inputEmail = email, inputOtp = otp)

    fun resetPassword(email: String, newPassword: String): String? {
        AuthValidator.validateEmail(email)?.let { return it }
        AuthValidator.validatePassword(newPassword)?.let { return it }

        val normalizedEmail = email.trim().lowercase()
        val regEmail = prefs.getRegisteredEmail()
        if (regEmail.isEmpty() || normalizedEmail != regEmail) {
            return "No registered account matches that email on this device."
        }
        val newSalt = AuthValidator.generateSalt()
        val newHash = AuthValidator.hashPassword(newPassword, newSalt)
        prefs.saveAccountCredentials(
            prefs.getRegisteredName(),
            normalizedEmail,
            prefs.getRegisteredMobile(),
            newSalt,
            newHash
        )
        db.upsertUser(
            normalizedEmail,
            prefs.getRegisteredName(),
            prefs.getRegisteredMobile(),
            newSalt,
            newHash
        )
        return null
    }

    fun signOut() {
        prefs.signOut()
        _uiState.update { it.copy(isSignedIn = false) }
    }

    fun setupAdminAccount(
        email: String,
        password: String,
        confirmPassword: String
    ): String? {
        AdminAuthManager.validateAdminEmail(email)?.let { return it }
        AdminAuthManager.validateStrongAdminPassword(password)?.let { return it }
        AuthValidator.validateConfirmPassword(password, confirmPassword)?.let { return it }

        val normalizedEmail = email.trim().lowercase()
        val salt = AdminAuthManager.generateSalt()
        val hash = AdminAuthManager.stretchHashPassword(password, salt)
        prefs.saveAdminCredentials(normalizedEmail, salt, hash)
        prefs.setAdminSignedIn(true)
        _uiState.update {
            it.copy(
                isAdminConfigured = true,
                isAdminSignedIn = true,
                adminEmail = normalizedEmail,
                adminFailedAttempts = 0,
                adminLockedUntilMs = 0L
            )
        }
        return null
    }

    fun authenticateAdmin(email: String, password: String): String? {
        val now = System.currentTimeMillis()
        val lockedUntil = prefs.getAdminLockedUntilMs()
        val remaining = AdminAuthManager.remainingLockoutSeconds(lockedUntil, now)
        if (remaining > 0) {
            return "Portal temporarily locked. Please wait ${remaining}s."
        }

        AdminAuthManager.validateAdminEmail(email)?.let { return it }
        AdminAuthManager.validateAdminPasswordFormat(password)?.let { return it }

        val normalizedEmail = email.trim().lowercase()
        val storedEmail = prefs.getAdminEmail()
        val storedSalt = prefs.getAdminSalt()
        val storedHash = prefs.getAdminHash()
        val candidateHash = if (storedSalt.isNotEmpty()) {
            AdminAuthManager.stretchHashPassword(password, storedSalt)
        } else {
            ""
        }

        val emailMatches = AdminAuthManager.constantTimeEquals(storedEmail, normalizedEmail)
        val hashMatches = storedHash.isNotEmpty() &&
            AdminAuthManager.constantTimeEquals(storedHash, candidateHash)

        if (emailMatches && hashMatches) {
            prefs.setAdminLockoutState(0, 0L)
            prefs.setAdminSignedIn(true)
            _uiState.update {
                it.copy(
                    isAdminSignedIn = true,
                    adminFailedAttempts = 0,
                    adminLockedUntilMs = 0L
                )
            }
            return null
        }

        val newFailed = prefs.getAdminFailedAttempts() + 1
        val newLockedUntil = if (newFailed >= AdminAuthManager.MAX_FAILED_ATTEMPTS) {
            now + AdminAuthManager.LOCKOUT_DURATION_MS
        } else {
            0L
        }
        val persistedFailed = if (newLockedUntil > 0L) 0 else newFailed
        prefs.setAdminLockoutState(persistedFailed, newLockedUntil)
        _uiState.update {
            it.copy(
                adminFailedAttempts = persistedFailed,
                adminLockedUntilMs = newLockedUntil
            )
        }

        return if (newLockedUntil > 0L) {
            "Too many failed attempts. Portal locked for 30 seconds."
        } else {
            "Invalid administrator email or password."
        }
    }

    fun updateAdminProfile(
        name: String,
        email: String,
        phone: String,
        roleTitle: String,
        bio: String
    ): String? {
        AuthValidator.validateDisplayName(name)?.let { return it }
        AuthValidator.validateEmail(email)?.let { return it }
        if (phone.isNotBlank()) {
            AuthValidator.validateMobileNumber(phone)?.let { return it }
        }
        val cleanName = name.trim()
        val cleanEmail = email.trim().lowercase()
        val cleanPhone = if (phone.isBlank()) "" else AuthValidator.normalizeMobileNumber(phone)
        val cleanRole = roleTitle.trim().ifBlank { "Lead Heritage Administrator" }
        val cleanBio = bio.trim()

        prefs.setAdminName(cleanName)
        prefs.setAdminEmail(cleanEmail)
        prefs.setAdminPhone(cleanPhone)
        prefs.setAdminRoleTitle(cleanRole)
        prefs.setAdminBio(cleanBio)
        db.upsertAdmin(
            email = cleanEmail,
            displayName = cleanName,
            phone = cleanPhone,
            roleTitle = cleanRole,
            bio = cleanBio,
            passwordSalt = prefs.getAdminSalt(),
            passwordHash = prefs.getAdminHash(),
            failedAttempts = prefs.getAdminFailedAttempts(),
            lockedUntilMs = prefs.getAdminLockedUntilMs()
        )

        _uiState.update {
            it.copy(
                adminName = cleanName,
                adminEmail = cleanEmail,
                adminPhone = cleanPhone,
                adminRoleTitle = cleanRole,
                adminBio = cleanBio
            )
        }
        return null
    }

    fun changeAdminPassword(
        currentPassword: String,
        newPassword: String,
        confirmPassword: String
    ): String? {
        if (!prefs.isAdminSignedIn()) return "Administrator session required."
        AdminAuthManager.validateStrongAdminPassword(newPassword)?.let { return it }
        AuthValidator.validateConfirmPassword(newPassword, confirmPassword)?.let { return it }

        val storedSalt = prefs.getAdminSalt()
        val storedHash = prefs.getAdminHash()
        val currentHash = AdminAuthManager.stretchHashPassword(currentPassword, storedSalt)
        if (!AdminAuthManager.constantTimeEquals(storedHash, currentHash)) {
            return "Current administrator password is incorrect."
        }

        val newSalt = AdminAuthManager.generateSalt()
        val newHash = AdminAuthManager.stretchHashPassword(newPassword, newSalt)
        prefs.saveAdminCredentials(prefs.getAdminEmail(), newSalt, newHash)
        _uiState.update { it.copy(adminFailedAttempts = 0, adminLockedUntilMs = 0L) }
        return null
    }

    fun signOutAdmin() {
        prefs.setAdminSignedIn(false)
        _uiState.update { it.copy(isAdminSignedIn = false) }
    }

    fun markReportReviewed(reportId: String) {
        _uiState.update { state ->
            val updatedReviewed = state.reviewedReportIds + reportId
            val updatedResolved = state.resolvedReportIds - reportId
            prefs.setReviewedReportIds(updatedReviewed)
            prefs.setResolvedReportIds(updatedResolved)
            state.copy(
                reviewedReportIds = updatedReviewed,
                resolvedReportIds = updatedResolved
            )
        }
    }

    fun resolveReport(reportId: String) {
        _uiState.update { state ->
            val updatedResolved = state.resolvedReportIds + reportId
            val updatedReviewed = state.reviewedReportIds - reportId
            prefs.setResolvedReportIds(updatedResolved)
            prefs.setReviewedReportIds(updatedReviewed)
            state.copy(
                reviewedReportIds = updatedReviewed,
                resolvedReportIds = updatedResolved
            )
        }
    }

    fun reopenReport(reportId: String) {
        _uiState.update { state ->
            val updatedResolved = state.resolvedReportIds - reportId
            val updatedReviewed = state.reviewedReportIds - reportId
            prefs.setResolvedReportIds(updatedResolved)
            prefs.setReviewedReportIds(updatedReviewed)
            state.copy(
                reviewedReportIds = updatedReviewed,
                resolvedReportIds = updatedResolved
            )
        }
    }

    fun addAdminReport(title: String, category: String, details: String, severity: String) {
        val newReport = AdminReport(
            id = "rep_custom_${System.currentTimeMillis()}",
            title = title.trim(),
            category = category.trim(),
            details = details.trim(),
            createdLabel = "Admin Report",
            severity = severity
        )
        _uiState.update { state ->
            state.copy(adminReports = listOf(newReport) + state.adminReports)
        }
    }

    fun setThemeMode(mode: ThemeMode) {
        prefs.setThemeMode(mode)
        _uiState.update { it.copy(themeMode = mode) }
    }

    fun cycleThemeMode() {
        val next = when (_uiState.value.themeMode) {
            ThemeMode.SYSTEM -> ThemeMode.DARK
            ThemeMode.DARK -> ThemeMode.LIGHT
            ThemeMode.LIGHT -> ThemeMode.DARK
        }
        setThemeMode(next)
    }

    fun updateSearchQuery(query: String) {
        _uiState.update { state ->
            state.copy(
                searchQuery = query,
                filteredItems = HeritageRepository.filterItems(
                    query = query,
                    category = state.selectedCategory,
                    region = state.selectedRegion,
                    sortOrder = state.sortOrder
                )
            )
        }
    }

    fun selectCategory(category: Category?) {
        _uiState.update { state ->
            state.copy(
                selectedCategory = category,
                filteredItems = HeritageRepository.filterItems(
                    query = state.searchQuery,
                    category = category,
                    region = state.selectedRegion,
                    sortOrder = state.sortOrder
                )
            )
        }
    }

    fun selectRegion(region: Region?) {
        _uiState.update { state ->
            state.copy(
                selectedRegion = region,
                filteredItems = HeritageRepository.filterItems(
                    query = state.searchQuery,
                    category = state.selectedCategory,
                    region = region,
                    sortOrder = state.sortOrder
                )
            )
        }
    }

    fun setSortOrder(order: SortOrder) {
        _uiState.update { state ->
            state.copy(
                sortOrder = order,
                filteredItems = HeritageRepository.filterItems(
                    query = state.searchQuery,
                    category = state.selectedCategory,
                    region = state.selectedRegion,
                    sortOrder = order
                )
            )
        }
    }

    fun resetFilters() {
        _uiState.update { state ->
            state.copy(
                searchQuery = "",
                selectedCategory = null,
                selectedRegion = null,
                sortOrder = SortOrder.ALPHABETICAL,
                filteredItems = HeritageRepository.filterItems("", null, null, SortOrder.ALPHABETICAL)
            )
        }
    }

    fun toggleBookmark(itemId: String) {
        _uiState.update { state ->
            val adding = itemId !in state.bookmarkedIds
            val updated = if (adding) state.bookmarkedIds + itemId else state.bookmarkedIds - itemId
            val updatedOrder = if (adding) {
                listOf(itemId) + state.bookmarkOrder.filterNot { it == itemId }
            } else {
                state.bookmarkOrder.filterNot { it == itemId }
            }
            prefs.setBookmarkedIds(updated)
            prefs.setBookmarkOrder(updatedOrder)
            state.copy(
                bookmarkedIds = updated,
                bookmarkOrder = updatedOrder,
                unlockedBadgeIds = HeritageRepository.computeUnlockedBadges(
                    exploredIds = state.exploredIds,
                    bookmarkedIds = updated + state.favoriteIds,
                    quizzesCompleted = state.quizzesCompleted,
                    bestQuizPercent = state.bestQuizScorePercent
                )
            )
        }
    }

    fun toggleFavorite(itemId: String) {
        _uiState.update { state ->
            val updatedFavorites = if (itemId in state.favoriteIds) {
                state.favoriteIds - itemId
            } else {
                state.favoriteIds + itemId
            }
            prefs.setFavoriteIds(updatedFavorites)
            state.copy(
                favoriteIds = updatedFavorites,
                unlockedBadgeIds = HeritageRepository.computeUnlockedBadges(
                    exploredIds = state.exploredIds,
                    bookmarkedIds = state.bookmarkedIds + updatedFavorites,
                    quizzesCompleted = state.quizzesCompleted,
                    bestQuizPercent = state.bestQuizScorePercent
                )
            )
        }
    }

    fun savePersonalNote(itemId: String, note: String) {
        val trimmed = note.trim()
        prefs.setPersonalNote(itemId, trimmed)
        _uiState.update { state ->
            val updatedNotes = state.personalNotes.toMutableMap().apply {
                if (trimmed.isEmpty()) remove(itemId) else put(itemId, trimmed)
            }.toMap()
            state.copy(personalNotes = updatedNotes)
        }
    }

    fun clearAllBookmarks() {
        prefs.setBookmarkedIds(emptySet())
        prefs.setBookmarkOrder(emptyList())
        _uiState.update { state ->
            state.copy(
                bookmarkedIds = emptySet(),
                bookmarkOrder = emptyList(),
                unlockedBadgeIds = HeritageRepository.computeUnlockedBadges(
                    exploredIds = state.exploredIds,
                    bookmarkedIds = state.favoriteIds,
                    quizzesCompleted = state.quizzesCompleted,
                    bestQuizPercent = state.bestQuizScorePercent
                )
            )
        }
    }

    fun clearAllFavorites() {
        prefs.setFavoriteIds(emptySet())
        _uiState.update { state ->
            state.copy(
                favoriteIds = emptySet(),
                unlockedBadgeIds = HeritageRepository.computeUnlockedBadges(
                    exploredIds = state.exploredIds,
                    bookmarkedIds = state.bookmarkedIds,
                    quizzesCompleted = state.quizzesCompleted,
                    bestQuizPercent = state.bestQuizScorePercent
                )
            )
        }
    }

    fun markExplored(itemId: String) {
        _uiState.update { state ->
            val updatedExplored = state.exploredIds + itemId
            val updatedRecent = (listOf(itemId) + state.recentlyViewedIds.filterNot { it == itemId }).take(14)
            prefs.setExploredIds(updatedExplored)
            prefs.setRecentlyViewedIds(updatedRecent)
            state.copy(
                exploredIds = updatedExplored,
                recentlyViewedIds = updatedRecent,
                unlockedBadgeIds = HeritageRepository.computeUnlockedBadges(
                    exploredIds = updatedExplored,
                    bookmarkedIds = state.bookmarkedIds,
                    quizzesCompleted = state.quizzesCompleted,
                    bestQuizPercent = state.bestQuizScorePercent
                )
            )
        }
    }

    fun clearRecentlyViewed() {
        prefs.setRecentlyViewedIds(emptyList())
        _uiState.update { it.copy(recentlyViewedIds = emptyList()) }
    }

    fun recordRecentSearch(query: String) {
        val cleaned = query.trim()
        if (cleaned.length < 2) return
        _uiState.update { state ->
            val updated = (listOf(cleaned) + state.recentSearches.filterNot {
                it.equals(cleaned, ignoreCase = true)
            }).take(10)
            prefs.setRecentSearches(updated)
            state.copy(recentSearches = updated)
        }
    }

    fun removeRecentSearch(query: String) {
        _uiState.update { state ->
            val updated = state.recentSearches.filterNot { it == query }
            prefs.setRecentSearches(updated)
            state.copy(recentSearches = updated)
        }
    }

    fun clearRecentSearches() {
        prefs.setRecentSearches(emptyList())
        _uiState.update { it.copy(recentSearches = emptyList()) }
    }

    fun startQuiz(mode: QuizMode) {
        val sessionQuestions = HeritageRepository.buildQuizSession(mode = mode, size = 8)
        _uiState.update {
            it.copy(
                quizState = QuizSessionState(
                    mode = mode,
                    questions = sessionQuestions,
                    currentIndex = 0,
                    selectedOption = null,
                    score = 0,
                    currentStreak = 0,
                    maxStreakInSession = 0,
                    isFinished = false
                )
            )
        }
    }

    fun submitQuizAnswer(optionIndex: Int) {
        _uiState.update { state ->
            val quiz = state.quizState
            val question = quiz.currentQuestion ?: return@update state
            if (quiz.selectedOption != null || quiz.isFinished) return@update state

            val isCorrect = optionIndex == question.correctIndex
            val newStreak = if (isCorrect) quiz.currentStreak + 1 else 0
            val maxStreak = maxOf(quiz.maxStreakInSession, newStreak)
            val newScore = if (isCorrect) quiz.score + 1 else quiz.score

            state.copy(
                quizState = quiz.copy(
                    selectedOption = optionIndex,
                    score = newScore,
                    currentStreak = newStreak,
                    maxStreakInSession = maxStreak
                )
            )
        }
    }

    fun advanceQuiz() {
        _uiState.update { state ->
            val quiz = state.quizState
            if (quiz.selectedOption == null) return@update state

            val nextIndex = quiz.currentIndex + 1
            if (nextIndex < quiz.questions.size) {
                state.copy(
                    quizState = quiz.copy(
                        currentIndex = nextIndex,
                        selectedOption = null
                    )
                )
            } else {
                val finishedQuiz = quiz.copy(isFinished = true)
                val percent = finishedQuiz.percentScore
                val newBestScore = maxOf(state.bestQuizScorePercent, percent)
                val newQuizzesCount = state.quizzesCompleted + 1
                val newBestStreak = maxOf(state.bestStreak, finishedQuiz.maxStreakInSession)
                prefs.setBestQuizScore(newBestScore)
                prefs.setQuizzesCompleted(newQuizzesCount)
                prefs.setBestStreak(newBestStreak)

                state.copy(
                    quizState = finishedQuiz,
                    bestQuizScorePercent = newBestScore,
                    quizzesCompleted = newQuizzesCount,
                    bestStreak = newBestStreak,
                    unlockedBadgeIds = HeritageRepository.computeUnlockedBadges(
                        exploredIds = state.exploredIds,
                        bookmarkedIds = state.bookmarkedIds,
                        quizzesCompleted = newQuizzesCount,
                        bestQuizPercent = newBestScore
                    )
                )
            }
        }
    }

    fun exitQuiz() {
        _uiState.update { it.copy(quizState = QuizSessionState()) }
    }

    fun resetAllProgress() {
        prefs.clearProgress()
        _uiState.update { state ->
            state.copy(
                bookmarkedIds = emptySet(),
                bookmarkOrder = emptyList(),
                favoriteIds = emptySet(),
                personalNotes = emptyMap(),
                recentlyViewedIds = emptyList(),
                recentSearches = emptyList(),
                exploredIds = emptySet(),
                bestQuizScorePercent = 0,
                quizzesCompleted = 0,
                bestStreak = 0,
                unlockedBadgeIds = emptySet(),
                quizState = QuizSessionState()
            )
        }
    }
}
