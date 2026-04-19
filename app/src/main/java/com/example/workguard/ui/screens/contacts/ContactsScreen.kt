package com.example.workguard.ui.screens.contacts

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp

@Composable
fun ContactsScreen(
    onBackClick: () -> Unit
) {
    Column(modifier = Modifier.padding(16.dp)) {

        TextButton(onClick = onBackClick) {
            Text("Back")
        }

        Text("Management Contacts", style = MaterialTheme.typography.titleLarge)

        Spacer(modifier = Modifier.height(16.dp))

        Text("Manager: John Doe 📞 📧")
        Text("HR: Jane Smith 📞 📧")
        Text("Payroll: Alex Brown 📞 📧")
    }
}