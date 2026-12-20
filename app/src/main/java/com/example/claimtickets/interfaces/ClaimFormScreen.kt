package com.example.claimtickets.interfaces

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.claimtickets.actions.TicketAction
import com.example.claimtickets.ui.theme.ClaimTicketsTheme
import com.example.claimtickets.viewmodel.TicketUiState

@Composable
fun ClaimFormScreen(
    uiState: TicketUiState,
    onAction: (TicketAction) -> Unit,
    modifier: Modifier = Modifier,
) {
    var userId by rememberSaveable { mutableStateOf("") }
    var email by rememberSaveable { mutableStateOf("") }
    var phoneNo by rememberSaveable { mutableStateOf("") }
    var claimDetails by rememberSaveable { mutableStateOf("") }

    Column(
        modifier = modifier
            .fillMaxSize()
            .padding(16.dp)
            .verticalScroll(rememberScrollState()),
        verticalArrangement = Arrangement.spacedBy(12.dp),
    ) {
        Text("New claim", style = MaterialTheme.typography.headlineSmall)

        OutlinedTextField(
            value = userId,
            onValueChange = { userId = it },
            label = { Text("User ID") },
            singleLine = true,
            modifier = Modifier.fillMaxWidth(),
        )
        OutlinedTextField(
            value = email,
            onValueChange = { email = it },
            label = { Text("Email address") },
            singleLine = true,
            keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Email),
            modifier = Modifier.fillMaxWidth(),
        )
        // TODO 1: phone field
        OutlinedTextField(
            value = phoneNo,
            onValueChange = { phoneNo = it },
            label = { Text("Phone no") },
            singleLine = true,
            keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Phone),
            modifier = Modifier.fillMaxWidth(),
        )
        // TODO 2: claim details field
        OutlinedTextField(
            value = claimDetails,
            onValueChange = { claimDetails = it },
            label = { Text("Claim details") },
            minLines = 4,
            modifier = Modifier.fillMaxWidth(),
        )

        // TODO 3: validation errors in red
        uiState.errors.forEach { message ->
            Text(
                text = message,
                color = MaterialTheme.colorScheme.error,
                style = MaterialTheme.typography.bodyMedium,
            )
        }

        Button(
            onClick = {
                onAction(
                    TicketAction.SubmitClaim(
                        userId = userId.trim(),
                        email = email.trim(),
                        phoneNo = phoneNo.trim(),
                        claimDetails = claimDetails.trim(),
                    )
                )
            },
            modifier = Modifier.fillMaxWidth(),
        ) { Text("Submit claim") }

        // TODO 4: success message
        if (uiState.submitted) {
            Text(
                text = "Claim submitted",
                color = MaterialTheme.colorScheme.primary,
                style = MaterialTheme.typography.bodyMedium,
            )
        }
    }
}

@Preview(showBackground = true)
@Composable
fun ClaimFormScreenPreview() {
    ClaimTicketsTheme {
        ClaimFormScreen(uiState = TicketUiState(), onAction = {})
    }
}

@Preview(showBackground = true)
@Composable
fun ClaimFormScreenWithErrorsPreview() {
    ClaimTicketsTheme {
        ClaimFormScreen(
            uiState = TicketUiState(errors = listOf("Email is not valid", "Phone no is too short")),
            onAction = {},
        )
    }
}