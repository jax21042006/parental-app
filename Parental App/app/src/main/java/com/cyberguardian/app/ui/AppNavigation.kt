package com.cyberguardian.app.ui

import androidx.compose.runtime.*
import com.cyberguardian.app.data.MockDataService
import com.cyberguardian.app.data.UserRole
import com.cyberguardian.app.ui.screens.*

@Composable
fun AppNavigation() {
    var onboardingComplete by remember { mutableStateOf(false) }
    val user by MockDataService.currentUser.collectAsState()
    
    // Simple state-based navigation for demo purposes
    // In a real app, use Jetpack Navigation Component
    
    if (!onboardingComplete) {
        OnboardingScreen(onComplete = { onboardingComplete = true })
    } else if (user == null) {
        AuthScreen(onLoginSuccess = { /* user update is handled by StateFlow */ })
    } else {
        when (user?.role) {
            UserRole.ADMIN -> AdminDashboard(onLogout = { MockDataService.logout() })
            UserRole.CHILD -> ChildProtectedView(onLogout = { MockDataService.logout() })
            else -> MainAppShell()
        }
    }
}
