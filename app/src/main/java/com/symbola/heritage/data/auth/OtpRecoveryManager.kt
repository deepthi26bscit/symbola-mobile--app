package com.symbola.heritage.data.auth

import java.security.SecureRandom

/**
 * Offline 6-digit OTP generator and verifier for secure account recovery.
 * Enforces a 5-minute expiration window and a 5-attempt limit per code.
 */
class OtpRecoveryManager {
    private val random = SecureRandom()

    private var pendingEmail: String = ""
    private var pendingOtp: String = ""
    private var expiresAtMs: Long = 0L
    private var attemptsRemaining: Int = MAX_ATTEMPTS

    data class OtpRequestResult(
        val otpCode: String? = null,
        val error: String? = null
    )

    fun requestOtp(
        registeredEmail: String,
        inputEmail: String,
        nowMs: Long = System.currentTimeMillis()
    ): OtpRequestResult {
        AuthValidator.validateEmail(inputEmail)?.let { return OtpRequestResult(error = it) }

        val normalizedInput = inputEmail.trim().lowercase()
        val normalizedRegistered = registeredEmail.trim().lowercase()
        if (normalizedRegistered.isEmpty() || normalizedInput != normalizedRegistered) {
            return OtpRequestResult(
                error = "No registered account matches that email on this device."
            )
        }

        val code = (100000 + random.nextInt(900000)).toString()
        pendingEmail = normalizedInput
        pendingOtp = code
        expiresAtMs = nowMs + OTP_TTL_MS
        attemptsRemaining = MAX_ATTEMPTS
        return OtpRequestResult(otpCode = code)
    }

    fun verifyOtp(
        inputEmail: String,
        inputOtp: String,
        nowMs: Long = System.currentTimeMillis()
    ): String? {
        val normalizedInput = inputEmail.trim().lowercase()
        val trimmedOtp = inputOtp.trim()

        if (pendingOtp.isEmpty() || pendingEmail != normalizedInput) {
            return "Please request a verification OTP first."
        }
        if (nowMs > expiresAtMs) {
            clear()
            return "Verification OTP has expired. Tap Resend OTP to get a new code."
        }
        if (attemptsRemaining <= 0) {
            return "Too many incorrect OTP attempts. Tap Resend OTP to generate a new code."
        }
        if (trimmedOtp.length != 6 || !trimmedOtp.all { it.isDigit() }) {
            return "Enter the 6-digit numeric verification code."
        }

        if (!constantTimeEquals(pendingOtp, trimmedOtp)) {
            attemptsRemaining -= 1
            return if (attemptsRemaining <= 0) {
                "Too many incorrect OTP attempts. Tap Resend OTP to generate a new code."
            } else {
                "Incorrect OTP. $attemptsRemaining attempt(s) remaining."
            }
        }

        clear()
        return null
    }

    fun clear() {
        pendingEmail = ""
        pendingOtp = ""
        expiresAtMs = 0L
        attemptsRemaining = MAX_ATTEMPTS
    }

    private fun constantTimeEquals(a: String, b: String): Boolean {
        if (a.length != b.length) return false
        var diff = 0
        for (i in a.indices) {
            diff = diff or (a[i].code xor b[i].code)
        }
        return diff == 0
    }

    companion object {
        const val OTP_TTL_MS = 5 * 60 * 1000L
        const val MAX_ATTEMPTS = 5
    }
}
