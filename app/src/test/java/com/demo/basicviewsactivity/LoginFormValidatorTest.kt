package com.demo.basicviewsactivity

import org.junit.Assert.assertEquals
import org.junit.Assert.assertNull
import org.junit.Test

class LoginFormValidatorTest {

    @Test
    fun validCredentials_pass() {
        assertNull(LoginFormValidator.validate("demo@example.com", "secret1"))
    }

    @Test
    fun emailWithSurroundingSpaces_isTrimmed() {
        assertNull(LoginFormValidator.validate(" demo@example.com ", "secret1"))
    }

    @Test
    fun malformedEmail_fails() {
        assertEquals(
            LoginFormError.INVALID_EMAIL,
            LoginFormValidator.validate("demo.example.com", "secret1")
        )
    }

    @Test
    fun emptyEmail_fails() {
        assertEquals(
            LoginFormError.INVALID_EMAIL,
            LoginFormValidator.validate("", "secret1")
        )
    }

    @Test
    fun shortPassword_fails() {
        assertEquals(
            LoginFormError.PASSWORD_TOO_SHORT,
            LoginFormValidator.validate("demo@example.com", "12345")
        )
    }

    @Test
    fun passwordOfMinimumLength_passes() {
        assertNull(LoginFormValidator.validate("demo@example.com", "123456"))
    }
}
