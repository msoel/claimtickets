package com.example.claimtickets.data.models.repository

import com.example.claimtickets.data.models.model.Ticket
import com.example.claimtickets.data.models.model.TicketStatus
import kotlinx.coroutines.flow.Flow

interface TicketRepository {
    val tickets: Flow<List<Ticket>>
    suspend fun addTicket(ticket: Ticket)
    suspend fun updateStatus(ticketId: String, status: TicketStatus)
}