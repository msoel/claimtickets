package com.example.claimtickets.data.model

data class Ticket(
    val userId: String,
    val email: String,
    val phoneNo: String,
    val claimDetail: String,
    val proofs: List<String> = emptyList(),
    val status: TicketStatus = TicketStatus.PROCESSING,
)