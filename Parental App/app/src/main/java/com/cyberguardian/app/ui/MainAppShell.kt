package com.cyberguardian.app.ui.screens

import androidx.compose.foundation.layout.*
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Dashboard
import androidx.compose.material.icons.filled.Notifications
import androidx.compose.material.icons.filled.Person
import androidx.compose.material.icons.filled.Shield
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.cyberguardian.app.data.MockDataService

@Composable
fun MainAppShell() {
    var activeTab by remember { mutableStateOf("dashboard") }
    var currentSubView by remember { mutableStateOf("main") } // main, daily_report, weekly_insights
    val user by MockDataService.currentUser.collectAsState()

    Scaffold(
        containerColor = Color(0xFFF9FAFB),
        topBar = {
            if (activeTab == "dashboard" && currentSubView != "main") {
                // Nested headers are handled within the report views
            } else {
                TopAppBar(
                    title = {
                        Column {
                            Text(
                                text = activeTab.replaceFirstChar { it.uppercase() },
                                fontSize = 20.sp,
                                fontWeight = FontWeight.Bold
                            )
                            Text(
                                text = user?.name ?: "",
                                fontSize = 12.sp,
                                color = Color.Gray
                            )
                        }
                    },
                    actions = {
                        IconButton(onClick = {}) {
                            Icon(Icons.Default.Notifications, contentDescription = null, tint = Color.Gray)
                        }
                    },
                    colors = TopAppBarDefaults.topAppBarColors(containerColor = Color.Transparent)
                )
            }
        },
        bottomBar = {
            NavigationBar(containerColor = Color.White, tonalElevation = 8.dp) {
                NavigationBarItem(
                    selected = activeTab == "dashboard",
                    onClick = { activeTab = "dashboard"; currentSubView = "main" },
                    icon = { Icon(Icons.Default.Dashboard, null) },
                    label = { Text("Dashboard") }
                )
                NavigationBarItem(
                    selected = activeTab == "activity",
                    onClick = { activeTab = "activity" },
                    icon = { Icon(Icons.Default.Waves, null) },
                    label = { Text("Activity") }
                )
                NavigationBarItem(
                    selected = activeTab == "threats",
                    onClick = { activeTab = "threats" },
                    icon = { Icon(Icons.Default.Shield, null) },
                    label = { Text("Threats") }
                )
                NavigationBarItem(
                    selected = activeTab == "settings",
                    onClick = { activeTab = "settings" },
                    icon = { Icon(Icons.Default.Person, null) },
                    label = { Text("Settings") }
                )
            }
        }
    ) { padding ->
        Box(modifier = Modifier.padding(padding)) {
            when (activeTab) {
                "dashboard" -> {
                    when (currentSubView) {
                        "daily_report" -> DailyReportView(onBack = { currentSubView = "main" })
                        "weekly_insights" -> WeeklyInsightsView(onBack = { currentSubView = "main" })
                        else -> DashboardView(onNavigate = { view -> currentSubView = view })
                    }
                }
                "activity" -> LiveActivityView()
                "threats" -> ThreatCenterView()
                "settings" -> SettingsView(onLogout = { MockDataService.logout() })
            }
        }
    }
}
