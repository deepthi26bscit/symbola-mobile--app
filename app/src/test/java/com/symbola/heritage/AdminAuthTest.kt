package com.symbola.heritage

import com.symbola.heritage.data.auth.AdminAuthManager
import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertNotEquals
import org.junit.Assert.assertNotNull
import org.junit.Assert.assertNull
import org.junit.Assert.assertTrue
import org.junit.Test

class AdminAuthTest {

    @Test
    fun strongAdminPasswordPolicyEnforcesComplexity() {
        assertNull(AdminAuthManager.validateStrongAdminPassword("Heritage2026"))
        assertNotNull(AdminAuthManager.validateStrongAdminPassword("short1A"))
        assertNotNull(AdminAuthManager.validateStrongAdminPassword("alllowercase1"))
        assertNotNull(AdminAuthManager.validateStrongAdminPassword("ALLUPPERCASE1"))
        assertNotNull(AdminAuthManager.validateStrongAdminPassword("NoDigitsHere"))
        assertNotNull(AdminAuthManager.validateStrongAdminPassword(""))
    }

    @Test
    fun stretchedSaltedHashingAndConstantTimeComparisonWork() {
        val salt1 = AdminAuthManager.generateSalt()
        val salt2 = AdminAuthManager.generateSalt()
        assertNotEquals(salt1, salt2)

        val hash1 = AdminAuthManager.stretchHashPassword("AdminPass123", salt1, iterations = 250)
        val hash2 = AdminAuthManager.stretchHashPassword("AdminPass123", salt1, iterations = 250)
        val hashOtherPwd = AdminAuthManager.stretchHashPassword("WrongPass123", salt1, iterations = 250)
        val hashOtherSalt = AdminAuthManager.stretchHashPassword("AdminPass123", salt2, iterations = 250)

        assertTrue(AdminAuthManager.constantTimeEquals(hash1, hash2))
        assertFalse(AdminAuthManager.constantTimeEquals(hash1, hashOtherPwd))
        assertFalse(AdminAuthManager.constantTimeEquals(hash1, hashOtherSalt))
    }

    @Test
    fun remainingLockoutSecondsCalculatesProperly() {
        val now = 1_000_000L
        assertEquals(0, AdminAuthManager.remainingLockoutSeconds(0L, now))
        assertEquals(0, AdminAuthManager.remainingLockoutSeconds(now - 500L, now))
        assertEquals(1, AdminAuthManager.remainingLockoutSeconds(now + 100L, now))
        assertEquals(30, AdminAuthManager.remainingLockoutSeconds(now + 30_000L, now))
    }
}
