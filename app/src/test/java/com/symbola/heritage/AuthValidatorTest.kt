package com.symbola.heritage

import com.symbola.heritage.data.auth.AuthValidator
import org.junit.Assert.assertEquals
import org.junit.Assert.assertNotEquals
import org.junit.Assert.assertNotNull
import org.junit.Assert.assertNull
import org.junit.Assert.assertTrue
import org.junit.Test

class AuthValidatorTest {

    @Test
    fun emailValidationWorks() {
        assertNull(AuthValidator.validateEmail("explorer@symbola.app"))
        assertNull(AuthValidator.validateEmail("  user.name+1@domain.co  "))
        assertNotNull(AuthValidator.validateEmail(""))
        assertNotNull(AuthValidator.validateEmail("not-an-email"))
        assertNotNull(AuthValidator.validateEmail("missing@domain"))
    }

    @Test
    fun passwordValidationWorks() {
        assertNull(AuthValidator.validatePassword("heritage123"))
        assertNull(AuthValidator.validatePassword("123456"))
        assertNotNull(AuthValidator.validatePassword(""))
        assertNotNull(AuthValidator.validatePassword("12345"))
    }

    @Test
    fun displayNameValidationWorks() {
        assertNull(AuthValidator.validateDisplayName("Deepthi"))
        assertNotNull(AuthValidator.validateDisplayName(""))
        assertNotNull(AuthValidator.validateDisplayName("A"))
    }

    @Test
    fun saltedPasswordHashingIsDeterministicAndUniquePerSalt() {
        val saltA = AuthValidator.generateSalt()
        val saltB = AuthValidator.generateSalt()
        assertNotEquals(saltA, saltB)

        val hash1 = AuthValidator.hashPassword("Secret123", saltA)
        val hash2 = AuthValidator.hashPassword("Secret123", saltA)
        val hashDifferentSalt = AuthValidator.hashPassword("Secret123", saltB)

        assertEquals(hash1, hash2)
        assertNotEquals(hash1, hashDifferentSalt)
        assertTrue(hash1.isNotBlank())
    }
}
