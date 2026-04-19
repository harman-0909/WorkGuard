package com.example.workguard.ui.screens.timeoff

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.workguard.ui.theme.*

@Composable
fun RequestTimeOffScreen(
    onBackClick: () -> Unit,
    onSubmitClick: (String, String, String, String) -> Unit
) {
    var leaveType by rememberSaveable { mutableStateOf("") }
    var startDate by rememberSaveable { mutableStateOf("") }
    var endDate by rememberSaveable { mutableStateOf("") }
    var reason by rememberSaveable { mutableStateOf("") }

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
                text = "Request Leave",
                style = MaterialTheme.typography.titleLarge,
                fontWeight = FontWeight.Bold,
                color = WorkGuardBlue
            )
        }

        Column(
            modifier = Modifier
                .padding(horizontal = 20.dp)
                .weight(1f)
                .verticalScroll(rememberScrollState())
        ) {
            Text(
                text = "Enter the details for your formal absence request below.",
                color = TextSecondary,
                fontSize = 14.sp
            )
            
            Spacer(modifier = Modifier.height(24.dp))

            StyledTextField(
                value = leaveType,
                onValueChange = { leaveType = it },
                label = "Absence Type (e.g. Vacation, Medical)",
                icon = Icons.Default.Category,
                primaryColor = WorkGuardBlue
            )

            Spacer(modifier = Modifier.height(16.dp))

            Row(modifier = Modifier.fillMaxWidth()) {
                Box(modifier = Modifier.weight(1f)) {
                    StyledTextField(
                        value = startDate,
                        onValueChange = { startDate = it },
                        label = "Commencement",
                        icon = Icons.Default.CalendarToday,
                        primaryColor = WorkGuardBlue
                    )
                }
                Spacer(modifier = Modifier.width(12.dp))
                Box(modifier = Modifier.weight(1f)) {
                    StyledTextField(
                        value = endDate,
                        onValueChange = { endDate = it },
                        label = "Conclusion",
                        icon = Icons.Default.CalendarMonth,
                        primaryColor = WorkGuardBlue
                    )
                }
            }

            Spacer(modifier = Modifier.height(16.dp))

            StyledTextField(
                value = reason,
                onValueChange = { reason = it },
                label = "Justification / Additional Notes",
                icon = Icons.Default.Notes,
                primaryColor = WorkGuardBlue,
                singleLine = false,
                minLines = 3
            )

            Spacer(modifier = Modifier.height(32.dp))

            Button(
                onClick = {
                    if (leaveType.isNotBlank() && startDate.isNotBlank()) {
                        onSubmitClick(leaveType, startDate, endDate, reason)
                    }
                },
                modifier = Modifier
                    .fillMaxWidth()
                    .height(56.dp),
                shape = RoundedCornerShape(16.dp),
                colors = ButtonDefaults.buttonColors(containerColor = WorkGuardBlue)
            ) {
                Icon(Icons.Default.Send, contentDescription = null, modifier = Modifier.size(20.dp))
                Spacer(modifier = Modifier.width(12.dp))
                Text("Submit Formal Request", fontWeight = FontWeight.SemiBold, fontSize = 16.sp)
            }
            
            Spacer(modifier = Modifier.height(24.dp))
        }
    }
}

@Composable
fun StyledTextField(
    value: String,
    onValueChange: (String) -> Unit,
    label: String,
    icon: androidx.compose.ui.graphics.vector.ImageVector,
    primaryColor: Color,
    singleLine: Boolean = true,
    minLines: Int = 1
) {
    OutlinedTextField(
        value = value,
        onValueChange = onValueChange,
        label = { Text(label) },
        leadingIcon = { 
            Surface(
                color = primaryColor.copy(alpha = 0.1f),
                shape = RoundedCornerShape(8.dp),
                modifier = Modifier.padding(8.dp)
            ) {
                Icon(icon, contentDescription = null, tint = primaryColor, modifier = Modifier.padding(6.dp).size(20.dp)) 
            }
        },
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(16.dp),
        singleLine = singleLine,
        minLines = minLines,
        colors = OutlinedTextFieldDefaults.colors(
            focusedBorderColor = primaryColor,
            unfocusedBorderColor = Color.LightGray,
            focusedLabelColor = primaryColor
        )
    )
}
