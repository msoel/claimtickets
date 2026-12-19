package com.example.claimtickets.domain

import org.junit.Assert.assertFalse
import org.junit.Assert.assertTrue
import org.junit.Test

class ClaimValidatorTest {

    @Test
    fun blankUserId_isInvalid() {
        val result = ClaimValidator.validate(
            userId = "",
            email = "a@b.com",
            phoneNo = "01234567890",
            claimDetails = "this is my claim details",
        )
        assertFalse(result.isValid)
    }

    @Test
    fun blankEmail_isInvalid() {
        val result = ClaimValidator.validate(
            userId = "user123",
            email = "",
            phoneNo = "01234567890",
            claimDetails = "this is my claim details",
        )
        assertFalse(result.isValid)
    }

    @Test
    fun validClaim_isValid() {
        val result = ClaimValidator.validate(
            userId = "user123",
            email = "a@b.com",
            phoneNo = "01234567890",
            claimDetails = "this is my claim details",
        )
        assertTrue(result.isValid)
    }
}