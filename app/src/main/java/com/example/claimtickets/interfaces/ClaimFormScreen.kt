package com.example.claimtickets.interfaces

import android.content.Context
import android.net.Uri
import android.provider.OpenableColumns
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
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
    val context = LocalContext.current

    var userId by rememberSaveable { mutableStateOf("") }
    var email by rememberSaveable { mutableStateOf("") }
    var phoneNo by rememberSaveable { mutableStateOf("") }
    var claimDetails by rememberSaveable { mutableStateOf("") }
    var proofs by remember { mutableStateOf<List<String>>(emptyList()) }

    val picker = rememberLauncherForActivityResult(
        ActivityResultContracts.OpenMultipleDocuments()
    ) { uris ->
        proofs = uris.map { fileNameOf(context, it) }
    }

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
        OutlinedTextField(
            value = phoneNo,
            onValueChange = { phoneNo = it },
            label = { Text("Phone no") },
            singleLine = true,
            keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Phone),
            modifier = Modifier.fillMaxWidth(),
        )
        OutlinedTextField(
            value = claimDetails,
            onValueChange = { claimDetails = it },
            label = { Text("Claim details") },
            minLines = 4,
            modifier = Modifier.fillMaxWidth(),
        )

        // Proof (optional)
        OutlinedButton(
            onClick = {
                picker.launch(arrayOf("image/jpeg", "image/png", "application/pdf"))
            },
            modifier = Modifier.fillMaxWidth(),
        ) { Text("Attach proof (optional)") }

        proofs.forEach { name ->
            Row(
                modifier = Modifier.fillMaxWidth(),
                verticalAlignment = Alignment.CenterVertically,
            ) {
                Text(
                    text = name,
                    style = MaterialTheme.typography.bodyMedium,
                    modifier = Modifier.weight(1f),
                )
                TextButton(onClick = { proofs = proofs - name }) { Text("Remove") }
            }
        }

        // Validation errors in red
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
                        proofs = proofs,
                    )
                )
            },
            modifier = Modifier.fillMaxWidth(),
        ) { Text("Submit claim") }

        // Success message
        if (uiState.submitted) {
            Text(
                text = "Claim submitted",
                color = MaterialTheme.colorScheme.primary,
                style = MaterialTheme.typography.bodyMedium,
            )
        }
    }
}

/** Asks Android for the display name of a picked file, e.g. "receipt.png". */
private fun fileNameOf(context: Context, uri: Uri): String {
    context.contentResolver.query(uri, null, null, null, null)?.use { cursor ->
        val index = cursor.getColumnIndex(OpenableColumns.DISPLAY_NAME)
        if (index >= 0 && cursor.moveToFirst()) return cursor.getString(index)
    }
    return uri.lastPathSegment ?: "unknown"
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