package com.example.workguard.ui.screens.schedule

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.workguard.ui.theme.*

@Composable
fun ScheduleScreen(
    onBackClick: () -> Unit,
    onAvailabilityClick: () -> Unit,
    onOpenShiftsClick: () -> Unit
) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(WorkGuardBg)
    ) {
        // Executive Header
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(16.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            IconButton(onClick = onBackClick) {
                Icon(Icons.Default.ArrowBack, contentDescription = "Back", tint = WorkGuardBlue)
            }
            Text(
                text = "Operational Schedule",
                style = MaterialTheme.typography.titleLarge,
                fontWeight = FontWeight.Bold,
                color = WorkGuardBlue
            )
        }

        Column(
            modifier = Modifier
                .padding(horizontal = 20.dp)
                .fillMaxSize()
        ) {
            Text(
                text = "Assigned Rotations",
                style = MaterialTheme.typography.titleMedium,
                fontWeight = FontWeight.Bold,
                color = TextPrimary
            )

            Spacer(modifier = Modifier.height(16.dp))

            ShiftItem("Monday, March 30", "9:00 AM - 5:00 PM", "Operations", WorkGuardBlue)
            Spacer(modifier = Modifier.height(12.dp))
            ShiftItem("Wednesday, April 1", "2:00 PM - 10:00 PM", "Sales", WorkGuardBlue)
            Spacer(modifier = Modifier.height(12.dp))
            ShiftItem("Friday, April 3", "8:00 AM - 4:00 PM", "HR", WorkGuardBlue)

            Spacer(modifier = Modifier.height(32.dp))

            // Professional Actions
            Text(
                text = "Management Actions",
                style = MaterialTheme.typography.titleMedium,
                fontWeight = FontWeight.Bold,
                color = TextPrimary
            )
            Spacer(modifier = Modifier.height(16.dp))

            OutlinedButton(
                onClick = onAvailabilityClick,
                modifier = Modifier.fillMaxWidth().height(56.dp),
                shape = RoundedCornerShape(16.dp),
                border = ButtonDefaults.outlinedButtonBorder.copy(width = 1.dp),
                colors = ButtonDefaults.outlinedButtonColors(contentColor = WorkGuardBlue)
            ) {
                Icon(Icons.Default.EventAvailable, contentDescription = null, modifier = Modifier.size(20.dp))
                Spacer(modifier = Modifier.width(12.dp))
                Text("Update Availability", fontWeight = FontWeight.SemiBold)
            }

            Spacer(modifier = Modifier.height(12.dp))

            Button(
                onClick = onOpenShiftsClick,
                modifier = Modifier.fillMaxWidth().height(56.dp),
                shape = RoundedCornerShape(16.dp),
                colors = ButtonDefaults.buttonColors(containerColor = WorkGuardBrown)
            ) {
                Icon(Icons.Default.Search, contentDescription = null, modifier = Modifier.size(20.dp))
                Spacer(modifier = Modifier.width(12.dp))
                Text("Browse Open Shifts", fontWeight = FontWeight.SemiBold)
            }
        }
    }
}

@Composable
private fun ShiftItem(
    date: String,
    time: String,
    dept: String,
    accentColor: Color
) {
    Card(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(20.dp),
        colors = CardDefaults.cardColors(containerColor = Color.White),
        elevation = CardDefaults.cardElevation(defaultElevation = 1.dp)
    ) {
        Row(
            modifier = Modifier.padding(20.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Surface(
                color = accentColor.copy(alpha = 0.1f),
                shape = RoundedCornerShape(12.dp)
            ) {
                Icon(
                    imageVector = Icons.Default.BusinessCenter,
                    contentDescription = null,
                    tint = accentColor,
                    modifier = Modifier.padding(12.dp).size(24.dp)
                )
            }
            Spacer(modifier = Modifier.width(16.dp))
            Column {
                Text(date, fontWeight = FontWeight.Bold, color = TextPrimary)
                Text(time, color = TextSecondary, fontSize = 14.sp)
                Text(dept, color = WorkGuardBrown, fontSize = 12.sp, fontWeight = FontWeight.Bold)
            }
        }
    }
}
