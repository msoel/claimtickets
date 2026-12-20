package com.example.claimtickets.viewmodel

import com.example.claimtickets.actions.TicketAction
import com.example.claimtickets.data.models.model.TicketStatus
import com.example.claimtickets.data.models.repository.InMemoryTicketRepository
import junit.framework.TestCase.assertEquals
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.ExperimentalCoroutinesApi
import kotlinx.coroutines.test.UnconfinedTestDispatcher
import kotlinx.coroutines.test.resetMain
import kotlinx.coroutines.test.setMain
import org.junit.After
import org.junit.Assert.assertTrue
import org.junit.Before
import org.junit.Test

@OptIn(ExperimentalCoroutinesApi::class)
class TicketViewModelTest {

    private lateinit var repository: InMemoryTicketRepository
    private lateinit var viewModel: TicketViewModel

    @Before
    fun setUp() {
        Dispatchers.setMain(UnconfinedTestDispatcher())
        repository = InMemoryTicketRepository()
        viewModel = TicketViewModel(repository)
    }

    @After
    fun tearDown() {
        Dispatchers.resetMain()
    }

    @Test
    fun submitValidClaim_addsTicket() {
        viewModel.onAction(
            TicketAction.SubmitClaim(
                userId = "user123",
                email = "a@b.com",
                phoneNo = "01234567890",
                claimDetails = "this is my claim details",
            )
        )
        assertEquals(emptyList<String>(), viewModel.uiState.value.errors)
        assertEquals(1, viewModel.uiState.value.tickets.size)
    }

    @Test
    fun submitInvalidClaim_showsErrorsAndAddsNoTicket() {
        viewModel.onAction(
            TicketAction.SubmitClaim(
                userId = "user123",
                email = "",                          // the invalid part
                phoneNo = "01234567890",
                claimDetails = "this is my claim details",
            )
        )

        assertTrue(viewModel.uiState.value.errors.isNotEmpty())
        assertTrue(viewModel.uiState.value.tickets.isEmpty())
    }

    @Test
    fun updateStatus_changesTheTicketStatus() {
        // arrange: create one valid ticket
        viewModel.onAction(
            TicketAction.SubmitClaim(
                userId = "user123",
                email = "a@b.com",
                phoneNo = "01234567890",
                claimDetails = "this is my claim details",
            )
        )
        val id = viewModel.uiState.value.tickets.first().id

        // act: change its status
        viewModel.onAction(TicketAction.UpdateStatus(id, TicketStatus.SOLVED))

        // assert: the first ticket should now be SOLVED
        assertEquals(
            TicketStatus.SOLVED,
            viewModel.uiState.value.tickets.first().status
        )
    }


}