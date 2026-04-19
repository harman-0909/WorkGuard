package com.example.workguard

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import com.example.workguard.ui.screens.attendance.AttendanceScreen
import com.example.workguard.ui.screens.availability.AvailabilityScreen
import com.example.workguard.ui.screens.contacts.ContactsScreen
import com.example.workguard.ui.screens.documents.DocumentsScreen
import com.example.workguard.ui.screens.home.HomeScreen
import com.example.workguard.ui.screens.login.LoginScreen
import com.example.workguard.ui.screens.openshifts.OpenShiftsScreen
import com.example.workguard.ui.screens.payroll.PayrollScreen
import com.example.workguard.ui.screens.profile.EditProfileScreen
import com.example.workguard.ui.screens.profile.ProfileScreen
import com.example.workguard.ui.screens.rights.RightsScreen
import com.example.workguard.ui.screens.schedule.ScheduleScreen
import com.example.workguard.ui.screens.settings.SettingsScreen
import com.example.workguard.ui.screens.timeoff.RequestTimeOffScreen
import com.example.workguard.ui.screens.timeoff.TimeOffStatusScreen
import com.example.workguard.ui.screens.whmis.WHMISScreen
import com.example.workguard.ui.theme.WorkGuardTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        setContent {
            WorkGuardTheme {
                var currentScreen by remember { mutableStateOf(AppScreen.LOGIN) }

                var loggedUserName by remember { mutableStateOf("Employee") }
                var loggedUserEmail by remember { mutableStateOf("employee@workguard.com") }
                var loggedUserDepartment by remember { mutableStateOf("Operations") }
                var loggedUserRole by remember { mutableStateOf("Employee") }

                when (currentScreen) {
                    AppScreen.LOGIN -> {
                        LoginScreen(
                            onLoginClick = { email, password ->
                                val validEmail = email.contains("@") && email.isNotBlank()
                                val validPassword = password.length >= 4

                                if (validEmail && validPassword) {
                                    loggedUserName = email.substringBefore("@").ifBlank { "Employee" }
                                    loggedUserEmail = email
                                    currentScreen = AppScreen.HOME
                                }
                            },
                            onForgotPasswordClick = {
                                println("Forgot password clicked")
                            }
                        )
                    }

                    AppScreen.HOME -> {
                        HomeScreen(
                            userName = loggedUserName,
                            onProfileClick = {
                                currentScreen = AppScreen.PROFILE
                            },
                            onScheduleClick = {
                                currentScreen = AppScreen.SCHEDULE
                            },
                            onTimeOffClick = {
                                currentScreen = AppScreen.TIME_OFF
                            },
                            onPayrollClick = {
                                currentScreen = AppScreen.PAYROLL
                            },
                            onStatusClick = {
                                currentScreen = AppScreen.TIME_OFF_STATUS
                            },
                            onDocumentsClick = {
                                currentScreen = AppScreen.DOCUMENTS
                            },
                            onRightsClick = {
                                currentScreen = AppScreen.RIGHTS
                            },
                            onAttendanceClick = {
                                currentScreen = AppScreen.ATTENDANCE
                            },
                            onContactsClick = {
                                currentScreen = AppScreen.CONTACTS
                            },
                            onSettingsClick = {
                                currentScreen = AppScreen.SETTINGS
                            },
                            onWhmisClick = {
                                currentScreen = AppScreen.WHMIS
                            }
                        )
                    }

                    AppScreen.SCHEDULE -> {
                        ScheduleScreen(
                            onBackClick = {
                                currentScreen = AppScreen.HOME
                            },
                            onAvailabilityClick = {
                                currentScreen = AppScreen.AVAILABILITY
                            },
                            onOpenShiftsClick = {
                                currentScreen = AppScreen.OPEN_SHIFTS
                            }
                        )
                    }

                    AppScreen.AVAILABILITY -> {
                        AvailabilityScreen(
                            onBackClick = {
                                currentScreen = AppScreen.SCHEDULE
                            },
                            onSaveClick = {
                                println("Availability saved")
                                currentScreen = AppScreen.SCHEDULE
                            }
                        )
                    }

                    AppScreen.OPEN_SHIFTS -> {
                        OpenShiftsScreen(
                            onBackClick = {
                                currentScreen = AppScreen.SCHEDULE
                            },
                            onApplyClick = { shiftName ->
                                println("Applied for: $shiftName")
                            }
                        )
                    }

                    AppScreen.TIME_OFF -> {
                        RequestTimeOffScreen(
                            onBackClick = {
                                currentScreen = AppScreen.HOME
                            },
                            onSubmitClick = { leaveType, startDate, endDate, reason ->
                                println("Time off submitted: $leaveType, $startDate, $endDate, $reason")
                                currentScreen = AppScreen.HOME
                            }
                        )
                    }

                    AppScreen.TIME_OFF_STATUS -> {
                        TimeOffStatusScreen(
                            onBackClick = {
                                currentScreen = AppScreen.HOME
                            }
                        )
                    }

                    AppScreen.PAYROLL -> {
                        PayrollScreen(
                            onBackClick = {
                                currentScreen = AppScreen.HOME
                            },
                            onViewPayslipClick = {
                                println("View Payslip clicked")
                            },
                            onViewT4Click = {
                                println("View T4 clicked")
                            }
                        )
                    }

                    AppScreen.DOCUMENTS -> {
                        DocumentsScreen(
                            onBackClick = {
                                currentScreen = AppScreen.HOME
                            },
                            onOpenDocumentClick = { title ->
                                println("Open document: $title")
                            }
                        )
                    }

                    AppScreen.RIGHTS -> {
                        RightsScreen(
                            onBackClick = {
                                currentScreen = AppScreen.HOME
                            }
                        )
                    }

                    AppScreen.PROFILE -> {
                        ProfileScreen(
                            userName = loggedUserName,
                            userEmail = loggedUserEmail,
                            department = loggedUserDepartment,
                            role = loggedUserRole,
                            onBackClick = {
                                currentScreen = AppScreen.HOME
                            },
                            onEditProfileClick = {
                                currentScreen = AppScreen.EDIT_PROFILE
                            },
                            onLogoutClick = {
                                currentScreen = AppScreen.LOGIN
                            }
                        )
                    }

                    AppScreen.EDIT_PROFILE -> {
                        EditProfileScreen(
                            initialName = loggedUserName,
                            initialEmail = loggedUserEmail,
                            initialDepartment = loggedUserDepartment,
                            initialRole = loggedUserRole,
                            onBackClick = {
                                currentScreen = AppScreen.PROFILE
                            },
                            onSaveClick = { name, email, department, role ->
                                loggedUserName = name
                                loggedUserEmail = email
                                loggedUserDepartment = department
                                loggedUserRole = role
                                currentScreen = AppScreen.PROFILE
                            }
                        )
                    }

                    AppScreen.ATTENDANCE -> {
                        AttendanceScreen(
                            onBackClick = {
                                currentScreen = AppScreen.HOME
                            }
                        )
                    }

                    AppScreen.CONTACTS -> {
                        ContactsScreen(
                            onBackClick = {
                                currentScreen = AppScreen.HOME
                            }
                        )
                    }

                    AppScreen.SETTINGS -> {
                        SettingsScreen(
                            onBackClick = {
                                currentScreen = AppScreen.HOME
                            }
                        )
                    }

                    AppScreen.WHMIS -> {
                        WHMISScreen(
                            onBackClick = {
                                currentScreen = AppScreen.HOME
                            }
                        )
                    }
                }
            }
        }
    }
}