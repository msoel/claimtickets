package com.example.claimtickets.actions

import com.example.claimtickets.data.models.model.TicketStatus

sealed interface TicketAction {
    data class SubmitClaim(
        val userId: String,
        val email: String,
        val phoneNo: String,
        val claimDetails: String,
        val proofs: List<String> = emptyList(),
    ) : TicketAction

    data class UpdateStatus(
        val ticketId: String,
        val status: TicketStatus,
    ) : TicketAction
}