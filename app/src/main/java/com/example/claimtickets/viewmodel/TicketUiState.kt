package com.example.claimtickets.viewmodel

import com.example.claimtickets.data.models.model.Ticket

data class TicketUiState(
    val tickets: List<Ticket> = emptyList(),
    val errors: List<String> = emptyList(),
    val submitted: Boolean = false,
)