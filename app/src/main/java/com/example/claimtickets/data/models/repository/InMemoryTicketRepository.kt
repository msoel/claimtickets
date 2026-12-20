package com.example.claimtickets.data.models.repository

import com.example.claimtickets.data.models.model.Ticket
import com.example.claimtickets.data.models.model.TicketStatus
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.MutableStateFlow

class InMemoryTicketRepository : TicketRepository {

    private val _tickets = MutableStateFlow<List<Ticket>>(emptyList())
    override val tickets: Flow<List<Ticket>> = _tickets

    override suspend fun addTicket(ticket: Ticket) {
        _tickets.value = _tickets.value + ticket
    }

    override suspend fun updateStatus(ticketId: String, status: TicketStatus) {
        _tickets.value = _tickets.value.map { ticket ->
            if (ticket.id == ticketId) {
                ticket.copy(status = status)
            } else {
                ticket
            }
        }
    }
}