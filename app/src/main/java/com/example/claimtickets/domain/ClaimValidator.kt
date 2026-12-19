package com.example.claimtickets.domain

data class ValidationResult(val errors: List<String>) {
    val isValid: Boolean get() = errors.isEmpty()
}

object ClaimValidator {
    fun validate(
        userId: String,
        email: String,
        phoneNo: String,
        claimDetails: String,
        proofs: List<String> = emptyList(),
    ): ValidationResult {
        val errors = mutableListOf<String>()
        // your rules go here, one `if` per rule: errors.add("message")

        if (userId.isBlank()) {
            errors.add("User ID is required")
        }

        if (email.isBlank()) {
            errors.add("Email Address required")
        }

        return ValidationResult(errors)
    }
}