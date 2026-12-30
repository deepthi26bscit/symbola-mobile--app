package com.symbola.heritage.data.auth

import java.security.MessageDigest
import java.security.SecureRandom

/**
 * Security utilities for the separate Administrator authentication flow.
 * Uses iterated salted SHA-256 key stretching and constant-time comparison,
 * compatible with Android API 24+ and JVM unit tests with no external dependencies.
 */
object AdminAuthManager {
    const val MAX_FAILED_ATTEMPTS = 5
    const val LOCKOUT_DURATION_MS = 30_000L
    const val HASH_ITERATIONS = 10_000

    fun validateAdminEmail(email: String): String? = AuthValidator.validateEmail(email)

    fun validateAdminPasswordFormat(password: String): String? {
        if (password.isEmpty()) return "Please enter the administrator password."
        if (password.length < 8) return "Admin password must be at least 8 characters."
        return null
    }

    fun validateStrongAdminPassword(password: String): String? = when {
        password.isEmpty() -> "Please enter an administrator password."
        password.length < 8 -> "Admin password must be at least 8 characters."
        password.none { it.isUpperCase() } -> "Include at least one uppercase letter."
        password.none { it.isLowerCase() } -> "Include at least one lowercase letter."
        password.none { it.isDigit() } -> "Include at least one number."
        else -> null
    }

    fun generateSalt(): String {
        val bytes = ByteArray(24)
        SecureRandom().nextBytes(bytes)
        return bytes.toHexString()
    }

    fun stretchHashPassword(
        password: String,
        salt: String,
        iterations: Int = HASH_ITERATIONS
    ): String {
        val digest = MessageDigest.getInstance("SHA-256")
        var current = "$salt:$password".toByteArray(Charsets.UTF_8)
        repeat(iterations.coerceAtLeast(1)) {
            digest.reset()
            digest.update(salt.toByteArray(Charsets.UTF_8))
            current = digest.digest(current)
        }
        return current.toHexString()
    }

    fun constantTimeEquals(expectedHex: String, candidateHex: String): Boolean {
        val a = expectedHex.toByteArray(Charsets.UTF_8)
        val b = candidateHex.toByteArray(Charsets.UTF_8)
        return MessageDigest.isEqual(a, b)
    }

    fun remainingLockoutSeconds(lockedUntilMs: Long, nowMs: Long): Int {
        val diff = lockedUntilMs - nowMs
        if (diff <= 0L) return 0
        return ((diff + 999L) / 1000L).toInt()
    }

    private fun ByteArray.toHexString(): String = joinToString("") { "%02x".format(it) }
}
