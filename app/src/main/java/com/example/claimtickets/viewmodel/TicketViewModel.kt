package com.example.claimtickets.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.claimtickets.actions.TicketAction
import com.example.claimtickets.data.models.model.Ticket
import com.example.claimtickets.data.models.repository.TicketRepository
import com.example.claimtickets.domain.ClaimValidator
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

class TicketViewModel(
    private val repository: TicketRepository,
) : ViewModel() {

    private val _uiState = MutableStateFlow(TicketUiState())
    val uiState: StateFlow<TicketUiState> = _uiState.asStateFlow()

    init {
        viewModelScope.launch {
            repository.tickets.collect { list ->
                _uiState.update { it.copy(tickets = list) }
            }
        }
    }

    fun onAction(action: TicketAction) {
        when (action) {
            is TicketAction.SubmitClaim -> submitClaim(action)
            is TicketAction.UpdateStatus -> updateStatus(action)
        }
    }

    private fun submitClaim(action: TicketAction.SubmitClaim) {
        val result = ClaimValidator.validate(
            userId = action.userId,
            email = action.email,
            phoneNo = action.phoneNo,
            claimDetails = action.claimDetails,
            proofs = action.proofs,
        )

        if (!result.isValid) {
            _uiState.update { it.copy(errors = result.errors, submitted = false) }
            return
        }

        viewModelScope.launch {
            val ticket = Ticket(
                userId = action.userId,
                email = action.email,
                phoneNo = action.phoneNo,
                claimDetail = action.claimDetails,
                proofs = action.proofs,
            )
            repository.addTicket(ticket)
            _uiState.update { it.copy(errors = emptyList(), submitted = true) }
        }
    }


    private fun updateStatus(action: TicketAction.UpdateStatus) {
        viewModelScope.launch {

            // 3. call repository.updateStatus(...) with the ticket id and status from `action`

            repository.updateStatus(action.ticketId, action.status)
             }
    }
}