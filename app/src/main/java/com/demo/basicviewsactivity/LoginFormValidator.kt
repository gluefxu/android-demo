package com.demo.basicviewsactivity

/**
 * Validates the demo login form.
 *
 * This app has no backend, so any well-formed email address and a password with at least
 * [MIN_PASSWORD_LENGTH] characters are accepted.
 */
object LoginFormValidator {

    const val MIN_PASSWORD_LENGTH = 6

    private val emailPattern = Regex("^[^@\\s]+@[^@\\s]+\\.[^@\\s]+$")

    fun validate(email: String, password: String): LoginFormError? = when {
        !emailPattern.matches(email.trim()) -> LoginFormError.INVALID_EMAIL
        password.length < MIN_PASSWORD_LENGTH -> LoginFormError.PASSWORD_TOO_SHORT
        else -> null
    }
}

enum class LoginFormError {
    INVALID_EMAIL,
    PASSWORD_TOO_SHORT
}
