package com.symbola.heritage

import com.symbola.heritage.data.auth.OtpRecoveryManager
import org.junit.Assert.assertEquals
import org.junit.Assert.assertNotNull
import org.junit.Assert.assertNull
import org.junit.Assert.assertTrue
import org.junit.Test

class OtpRecoveryTest {

    @Test
    fun requestOtpGeneratesSixDigitCodeForRegisteredEmail() {
        val manager = OtpRecoveryManager()
        val result = manager.requestOtp(
            registeredEmail = "explorer@symbola.app",
            inputEmail = "  Explorer@Symbola.App ",
            nowMs = 1_000L
        )
        assertNull(result.error)
        val code = result.otpCode
        assertNotNull(code)
        assertEquals(6, code!!.length)
        assertTrue(code.all { it.isDigit() })
    }

    @Test
    fun requestOtpRejectsUnregisteredEmail() {
        val manager = OtpRecoveryManager()
        val result = manager.requestOtp(
            registeredEmail = "explorer@symbola.app",
            inputEmail = "other@symbola.app",
            nowMs = 1_000L
        )
        assertNull(result.otpCode)
        assertNotNull(result.error)
    }

    @Test
    fun verifyOtpSucceedsWithinWindowAndClearsAfterUse() {
        val manager = OtpRecoveryManager()
        val code = manager.requestOtp(
            registeredEmail = "explorer@symbola.app",
            inputEmail = "explorer@symbola.app",
            nowMs = 1_000L
        ).otpCode!!

        assertNull(manager.verifyOtp("explorer@symbola.app", code, nowMs = 60_000L))
        // Cannot reuse the same OTP twice
        assertNotNull(manager.verifyOtp("explorer@symbola.app", code, nowMs = 61_000L))
    }

    @Test
    fun verifyOtpRejectsExpiredCode() {
        val manager = OtpRecoveryManager()
        val code = manager.requestOtp(
            registeredEmail = "explorer@symbola.app",
            inputEmail = "explorer@symbola.app",
            nowMs = 1_000L
        ).otpCode!!

        val err = manager.verifyOtp(
            inputEmail = "explorer@symbola.app",
            inputOtp = code,
            nowMs = 1_000L + OtpRecoveryManager.OTP_TTL_MS + 1L
        )
        assertNotNull(err)
        assertTrue(err!!.contains("expired", ignoreCase = true))
    }

    @Test
    fun verifyOtpLocksOutAfterMaxFailedAttempts() {
        val manager = OtpRecoveryManager()
        val code = manager.requestOtp(
            registeredEmail = "explorer@symbola.app",
            inputEmail = "explorer@symbola.app",
            nowMs = 1_000L
        ).otpCode!!
        val wrongCode = if (code == "000000") "111111" else "000000"

        repeat(OtpRecoveryManager.MAX_ATTEMPTS) {
            assertNotNull(manager.verifyOtp("explorer@symbola.app", wrongCode, nowMs = 2_000L))
        }
        val lockedErr = manager.verifyOtp("explorer@symbola.app", code, nowMs = 3_000L)
        assertNotNull(lockedErr)
        assertTrue(lockedErr!!.contains("Resend OTP", ignoreCase = true))
    }
}
