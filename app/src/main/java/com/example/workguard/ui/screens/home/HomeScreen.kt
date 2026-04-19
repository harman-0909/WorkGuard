package com.example.workguard.ui.screens.home

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.AccountBalanceWallet
import androidx.compose.material.icons.filled.AccountCircle
import androidx.compose.material.icons.filled.ArrowForwardIos
import androidx.compose.material.icons.filled.AssignmentLate
import androidx.compose.material.icons.filled.Call
import androidx.compose.material.icons.filled.CheckCircle
import androidx.compose.material.icons.filled.Dashboard
import androidx.compose.material.icons.filled.Description
import androidx.compose.material.icons.filled.FactCheck
import androidx.compose.material.icons.filled.Gavel
import androidx.compose.material.icons.filled.History
import androidx.compose.material.icons.filled.Settings
import androidx.compose.material.icons.filled.Warning
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.workguard.ui.theme.TextPrimary
import com.example.workguard.ui.theme.TextSecondary
import com.example.workguard.ui.theme.WorkGuardBg
import com.example.workguard.ui.theme.WorkGuardBlue
import com.example.workguard.ui.theme.WorkGuardBlueLight
import com.example.workguard.ui.theme.WorkGuardBrown

@Composable
fun HomeScreen(
    userName: String,
    onProfileClick: () -> Unit,
    onScheduleClick: () -> Unit,
    onTimeOffClick: () -> Unit,
    onPayrollClick: () -> Unit,
    onStatusClick: () -> Unit,
    onDocumentsClick: () -> Unit,
    onRightsClick: () -> Unit,
    onAttendanceClick: () -> Unit,
    onContactsClick: () -> Unit,
    onSettingsClick: () -> Unit,
    onWhmisClick: () -> Unit
) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(WorkGuardBg)
    ) {
        Surface(
            color = WorkGuardBlue,
            modifier = Modifier.fillMaxWidth(),
            shadowElevation = 8.dp
        ) {
            Row(
                modifier = Modifier.padding(24.dp),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Column {
                    Text(
                        text = "WorkGuard",
                        color = Color.White,
                        fontSize = 28.sp,
                        fontWeight = FontWeight.ExtraBold
                    )
                    Text(
                        text = "Hello, $userName",
                        color = WorkGuardBlueLight,
                        fontSize = 14.sp,
                        fontWeight = FontWeight.Medium
                    )
                }

                IconButton(
                    onClick = onProfileClick,
                    modifier = Modifier.background(
                        Color.White.copy(alpha = 0.1f),
                        RoundedCornerShape(12.dp)
                    )
                ) {
                    Icon(
                        imageVector = Icons.Default.AccountCircle,
                        contentDescription = "Profile",
                        tint = Color.White
                    )
                }
            }
        }

        Column(
            modifier = Modifier
                .weight(1f)
                .verticalScroll(rememberScrollState())
                .padding(20.dp)
        ) {
            Text(
                text = "Operational Status",
                style = MaterialTheme.typography.titleMedium,
                fontWeight = FontWeight.Bold,
                color = WorkGuardBlue
            )

            Spacer(modifier = Modifier.height(12.dp))

            Card(
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(20.dp),
                elevation = CardDefaults.cardElevation(defaultElevation = 2.dp),
                colors = CardDefaults.cardColors(containerColor = Color.White)
            ) {
                Row(
                    modifier = Modifier.padding(20.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Surface(
                        color = WorkGuardBrown.copy(alpha = 0.1f),
                        shape = RoundedCornerShape(14.dp)
                    ) {
                        Icon(
                            imageVector = Icons.Default.History,
                            contentDescription = null,
                            tint = WorkGuardBrown,
                            modifier = Modifier
                                .padding(12.dp)
                        )
                    }

                    Spacer(modifier = Modifier.padding(horizontal = 8.dp))

                    Column {
                        Text(
                            text = "Next Shift: March 30",
                            fontWeight = FontWeight.Bold,
                            color = TextPrimary
                        )
                        Text(
                            text = "9:00 AM - 5:00 PM",
                            color = TextSecondary,
                            fontSize = 14.sp
                        )
                    }
                }
            }

            Spacer(modifier = Modifier.height(28.dp))

            Text(
                text = "Professional Services",
                style = MaterialTheme.typography.titleMedium,
                fontWeight = FontWeight.Bold,
                color = WorkGuardBlue
            )

            Spacer(modifier = Modifier.height(16.dp))

            Column(verticalArrangement = Arrangement.spacedBy(12.dp)) {
                ActionRow(Icons.Default.Dashboard, "Shift Schedule", onScheduleClick, WorkGuardBlue)
                ActionRow(Icons.Default.AssignmentLate, "Leave Management", onTimeOffClick, WorkGuardBlue)
                ActionRow(Icons.Default.FactCheck, "Request Status", onStatusClick, WorkGuardBlue)
                ActionRow(Icons.Default.AccountBalanceWallet, "Payroll & Tax", onPayrollClick, WorkGuardBlue)
                ActionRow(Icons.Default.Description, "Documents", onDocumentsClick, WorkGuardBlue)
                ActionRow(Icons.Default.Gavel, "Employee Rights", onRightsClick, WorkGuardBlue)
                ActionRow(Icons.Default.CheckCircle, "Attendance", onAttendanceClick, WorkGuardBlue)
                ActionRow(Icons.Default.Call, "Contacts", onContactsClick, WorkGuardBlue)
                ActionRow(Icons.Default.Settings, "Settings", onSettingsClick, WorkGuardBlue)
                ActionRow(Icons.Default.Warning, "WHMIS", onWhmisClick, WorkGuardBlue)
            }

            Spacer(modifier = Modifier.height(28.dp))

            Text(
                text = "Internal Briefings",
                style = MaterialTheme.typography.titleMedium,
                fontWeight = FontWeight.Bold,
                color = WorkGuardBlue
            )

            Spacer(modifier = Modifier.height(12.dp))

            AnnouncementCard(
                title = "Policy Update: Safety Training",
                content = "Mandatory review of corporate WHMIS guidelines required by EOD Friday.",
                accentColor = WorkGuardBrown
            )
        }
    }
}

@Composable
fun ActionRow(
    icon: ImageVector,
    label: String,
    onClick: () -> Unit,
    color: Color
) {
    Button(
        onClick = onClick,
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(16.dp),
        colors = ButtonDefaults.buttonColors(containerColor = Color.White),
        elevation = ButtonDefaults.buttonElevation(defaultElevation = 1.dp),
        contentPadding = androidx.compose.foundation.layout.PaddingValues(18.dp)
    ) {
        Row(
            modifier = Modifier.fillMaxWidth(),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Surface(
                color = color.copy(alpha = 0.1f),
                shape = RoundedCornerShape(8.dp)
            ) {
                Icon(
                    imageVector = icon,
                    contentDescription = null,
                    tint = color,
                    modifier = Modifier.padding(6.dp)
                )
            }

            Spacer(modifier = Modifier.padding(horizontal = 8.dp))

            Text(
                text = label,
                color = TextPrimary,
                fontWeight = FontWeight.SemiBold,
                fontSize = 15.sp
            )

            Spacer(modifier = Modifier.weight(1f))

            Icon(
                imageVector = Icons.Default.ArrowForwardIos,
                contentDescription = null,
                tint = Color.LightGray
            )
        }
    }
}

@Composable
fun AnnouncementCard(
    title: String,
    content: String,
    accentColor: Color
) {
    Card(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(20.dp),
        colors = CardDefaults.cardColors(containerColor = Color.White),
        elevation = CardDefaults.cardElevation(defaultElevation = 1.dp)
    ) {
        Column(modifier = Modifier.padding(20.dp)) {
            Text(
                text = title,
                fontWeight = FontWeight.Bold,
                color = accentColor,
                fontSize = 16.sp
            )

            Spacer(modifier = Modifier.height(8.dp))

            Text(
                text = content,
                color = TextSecondary,
                fontSize = 14.sp
            )
        }
    }
}