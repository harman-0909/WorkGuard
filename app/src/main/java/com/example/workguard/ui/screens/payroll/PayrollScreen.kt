package com.example.workguard.ui.screens.payroll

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
fun PayrollScreen(
    onBackClick: () -> Unit,
    onViewPayslipClick: () -> Unit,
    onViewT4Click: () -> Unit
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
                text = "Financial Dashboard",
                style = MaterialTheme.typography.titleLarge,
                fontWeight = FontWeight.Bold,
                color = WorkGuardBlue
            )
        }

        Column(modifier = Modifier.padding(horizontal = 16.dp)) {
            // Latest Pay Summary Card
            Card(
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(20.dp),
                colors = CardDefaults.cardColors(containerColor = Color.White),
                elevation = CardDefaults.cardElevation(defaultElevation = 2.dp)
            ) {
                Column(modifier = Modifier.padding(24.dp)) {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Text("Statement Period", color = TextSecondary, fontSize = 14.sp, fontWeight = FontWeight.Medium)
                        Surface(
                            color = WorkGuardBlue.copy(alpha = 0.1f),
                            shape = RoundedCornerShape(8.dp)
                        ) {
                            Text(
                                "May 01 - May 15",
                                modifier = Modifier.padding(horizontal = 10.dp, vertical = 6.dp),
                                color = WorkGuardBlue,
                                fontWeight = FontWeight.Bold,
                                fontSize = 12.sp
                            )
                        }
                    }
                    
                    Spacer(modifier = Modifier.height(24.dp))
                    
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween
                    ) {
                        Column {
                            Text("Total Earnings", color = TextSecondary, fontSize = 14.sp)
                            Text("$1,850.00", style = MaterialTheme.typography.headlineSmall, fontWeight = FontWeight.Bold, color = TextPrimary)
                        }
                        Column(horizontalAlignment = Alignment.End) {
                            Text("Net Remittance", color = TextSecondary, fontSize = 14.sp)
                            Text("$1,500.00", style = MaterialTheme.typography.headlineSmall, fontWeight = FontWeight.Bold, color = WorkGuardBrown)
                        }
                    }
                }
            }

            Spacer(modifier = Modifier.height(32.dp))

            Text(
                text = "Official Documents",
                style = MaterialTheme.typography.titleMedium,
                fontWeight = FontWeight.Bold,
                color = TextPrimary
            )
            Spacer(modifier = Modifier.height(16.dp))

            PayrollActionCard(Icons.Default.ReceiptLong, "Download Pay Statement", onViewPayslipClick, WorkGuardBlue)
            Spacer(modifier = Modifier.height(12.dp))
            PayrollActionCard(Icons.Default.FolderZip, "Annual Tax Documentation (T4)", onViewT4Click, WorkGuardBlue)
            
            Spacer(modifier = Modifier.height(32.dp))
            
            // Helpful note
            Surface(
                color = StatusInfoBg,
                shape = RoundedCornerShape(16.dp),
                modifier = Modifier.fillMaxWidth()
            ) {
                Row(modifier = Modifier.padding(20.dp), verticalAlignment = Alignment.CenterVertically) {
                    Icon(Icons.Default.Info, contentDescription = null, tint = StatusInfo)
                    Spacer(modifier = Modifier.width(16.dp))
                    Text(
                        "Disbursement scheduled for May 30th. For payroll inquiries, contact Corporate Finance.",
                        color = TextPrimary,
                        fontSize = 12.sp,
                        lineHeight = 18.sp
                    )
                }
            }
        }
    }
}

@Composable
fun PayrollActionCard(icon: ImageVector, label: String, onClick: () -> Unit, color: Color) {
    Button(
        onClick = onClick,
        modifier = Modifier.fillMaxWidth().height(60.dp),
        shape = RoundedCornerShape(16.dp),
        colors = ButtonDefaults.buttonColors(containerColor = Color.White),
        elevation = ButtonDefaults.buttonElevation(defaultElevation = 1.dp),
        contentPadding = PaddingValues(16.dp)
    ) {
        Row(
            modifier = Modifier.fillMaxWidth(),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Surface(
                color = color.copy(alpha = 0.1f),
                shape = RoundedCornerShape(8.dp)
            ) {
                Icon(imageVector = icon, contentDescription = null, tint = color, modifier = Modifier.padding(6.dp))
            }
            Spacer(modifier = Modifier.width(16.dp))
            Text(text = label, color = TextPrimary, fontWeight = FontWeight.SemiBold)
            Spacer(modifier = Modifier.weight(1f))
            Icon(Icons.Default.ChevronRight, contentDescription = null, tint = Color.LightGray, modifier = Modifier.size(18.dp))
        }
    }
}
