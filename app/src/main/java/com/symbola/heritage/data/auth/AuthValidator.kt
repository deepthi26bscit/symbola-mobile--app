package com.symbola.heritage.data.auth

import java.security.MessageDigest
import java.security.SecureRandom

object AuthValidator {
    private val EMAIL_REGEX = Regex("^[A-Za-z0-9+_.-]+@[A-Za-z0-9.-]+\\.[A-Za-z]{2,}$")
    private val MOBILE_ALLOWED_REGEX = Regex("^\\+?[0-9\\s\\-()]{7,20}$")

    fun validateEmail(email: String): String? {
        val trimmed = email.trim()
        return when {
            trimmed.isEmpty() -> "Please enter your email address."
            !EMAIL_REGEX.matches(trimmed) -> "Please enter a valid email address."
            else -> null
        }
    }

    fun validatePassword(password: String): String? = when {
        password.isEmpty() -> "Please enter your password."
        password.length < 6 -> "Password must be at least 6 characters."
        else -> null
    }

    fun validateConfirmPassword(password: String, confirmPassword: String): String? = when {
        confirmPassword.isEmpty() -> "Please confirm your password."
        confirmPassword != password -> "Passwords do not match."
        else -> null
    }

    fun validateMobileNumber(mobile: String): String? {
        val trimmed = mobile.trim()
        if (trimmed.isEmpty()) return "Please enter your mobile number."
        if (!MOBILE_ALLOWED_REGEX.matches(trimmed)) {
            return "Mobile number can contain only digits, +, spaces, or dashes."
        }
        val digitsOnly = trimmed.filter { it.isDigit() }
        return when {
            digitsOnly.length < 10 -> "Mobile number must have at least 10 digits."
            digitsOnly.length > 15 -> "Mobile number must not exceed 15 digits."
            else -> null
        }
    }

    fun normalizeMobileNumber(mobile: String): String {
        val trimmed = mobile.trim()
        val hasPlus = trimmed.startsWith("+")
        val digits = trimmed.filter { it.isDigit() }
        return if (hasPlus) "+$digits" else digits
    }

    fun validateDisplayName(name: String): String? = when {
        name.trim().isEmpty() -> "Please enter your full name."
        name.trim().length < 2 -> "Name must be at least 2 characters."
        else -> null
    }

    fun generateSalt(): String {
        val bytes = ByteArray(16)
        SecureRandom().nextBytes(bytes)
        return bytes.toHexString()
    }

    fun hashPassword(password: String, salt: String): String {
        val digest = MessageDigest.getInstance("SHA-256")
        val input = "$salt:$password".toByteArray(Charsets.UTF_8)
        return digest.digest(input).toHexString()
    }

    private fun ByteArray.toHexString(): String = joinToString("") { "%02x".format(it) }
}
