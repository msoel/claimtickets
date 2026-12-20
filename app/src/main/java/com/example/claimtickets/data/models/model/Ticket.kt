package com.example.claimtickets.data.models.model

import java.util.UUID

data class Ticket(
    val userId: String,
    val email: String,
    val phoneNo: String,
    val claimDetail: String,
    val proofs: List<String> = emptyList(),
    val status: TicketStatus = TicketStatus.PROCESSING,
    val id: String = UUID.randomUUID().toString(),
)