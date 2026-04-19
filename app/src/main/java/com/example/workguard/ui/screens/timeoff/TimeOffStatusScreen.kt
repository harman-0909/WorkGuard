package com.example.workguard.ui.screens.timeoff

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.example.workguard.ui.theme.*

// Data class to represent a request
data class TimeOffRequest(
    val dates: String,
    val type: String,
    val status: String
)

@Composable
fun TimeOffStatusScreen(
    onBackClick: () -> Unit
) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(WorkGuardBg)
    ) {
        // Styled Top Bar
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .background(WorkGuardBlue)
                .padding(16.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            IconButton(onClick = onBackClick) {
                Icon(Icons.Default.ArrowBack, contentDescription = "Back", tint = Color.White)
            }
            Text(
                text = "Request Status",
                color = Color.White,
                style = MaterialTheme.typography.titleMedium,
                fontWeight = FontWeight.Bold
            )
        }

        // List of Requests
        LazyColumn(
            modifier = Modifier
                .fillMaxSize()
                .padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            items(requestsList) { request ->
                StatusCard(request)
            }
        }
    }
}

private val requestsList = listOf(
    TimeOffRequest("Mar 01 - Mar 03", "Vacation", "Approved"),
    TimeOffRequest("Mar 10 - Mar 10", "Medical", "Pending"),
    TimeOffRequest("Mar 15 - Mar 15", "Personal", "Rejected"),
    TimeOffRequest("Apr 05 - Apr 10", "Vacation", "Approved")
)

@Composable
fun StatusCard(request: TimeOffRequest) {
    Card(
        modifier = Modifier.fillMaxWidth(),
        elevation = CardDefaults.cardElevation(defaultElevation = 2.dp),
        colors = CardDefaults.cardColors(containerColor = Color.White),
        shape = RoundedCornerShape(16.dp)
    ) {
        Row(
            modifier = Modifier
                .padding(20.dp)
                .fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Column {
                Text(
                    text = request.dates,
                    style = MaterialTheme.typography.bodyLarge,
                    fontWeight = FontWeight.Bold,
                    color = TextPrimary
                )
                Text(
                    text = request.type,
                    style = MaterialTheme.typography.bodyMedium,
                    color = TextSecondary
                )
            }

            StatusBadge(status = request.status)
        }
    }
}

@Composable
fun StatusBadge(status: String) {
    val (bgColor, textColor) = when (status) {
        "Approved" -> StatusSuccessBg to StatusSuccess
        "Pending" -> StatusWarningBg to StatusWarning
        "Rejected" -> StatusErrorBg to StatusError
        else -> Color.LightGray to Color.DarkGray
    }

    Surface(
        color = bgColor,
        shape = RoundedCornerShape(12.dp)
    ) {
        Text(
            text = status,
            modifier = Modifier.padding(horizontal = 12.dp, vertical = 6.dp),
            style = MaterialTheme.typography.labelMedium,
            color = textColor,
            fontWeight = FontWeight.Bold
        )
    }
}
