package com.cyberguardian.app.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.cyberguardian.app.data.MockDataService
import com.cyberguardian.app.ui.components.DashboardMenuItem

@Composable
fun SettingsView(onLogout: () -> Unit) {
    val user by MockDataService.currentUser.collectAsState()

    Column(
        modifier = Modifier
            .fillMaxSize()
            .verticalScroll(rememberScrollState())
            .padding(20.dp)
    ) {
        // Profile Header
        Card(
            modifier = Modifier.fillMaxWidth().padding(bottom = 24.dp),
            shape = RoundedCornerShape(24.dp),
            colors = CardDefaults.cardColors(containerColor = Color.White)
        ) {
            Row(modifier = Modifier.padding(20.dp), verticalAlignment = Alignment.CenterVertically) {
                Box(
                    modifier = Modifier.size(64.dp).clip(CircleShape).background(Brush.linearGradient(listOf(Color(0xFF3B82F6), Color(0xFF2563EB)))),
                    contentAlignment = Alignment.Center
                ) {
                    Text(user?.name?.firstOrNull()?.toString() ?: "U", color = Color.White, fontSize = 24.sp, fontWeight = FontWeight.Bold)
                }
                Spacer(modifier = Modifier.width(16.dp))
                Column {
                    Text(user?.name ?: "User", fontSize = 18.sp, fontWeight = FontWeight.Bold)
                    Text(user?.email ?: "", color = Color.Gray, fontSize = 14.sp)
                }
            }
        }

        Text("Account Settings", fontWeight = FontWeight.Bold, fontSize = 16.sp, modifier = Modifier.padding(bottom = 12.dp))
        
        DashboardMenuItem(Icons.Default.Person, "Edit Profile", "Update details", {}, Color(0xFF2563EB), Color(0xFFEFF6FF))
        DashboardMenuItem(Icons.Default.Add, "Add Child", "Pair new device", {}, Color(0xFF059669), Color(0xFFECFDF5))
        DashboardMenuItem(Icons.Default.Notifications, "Notifications", "Manage alerts", {}, Color(0xFFEA580C), Color(0xFFFFF7ED))
        DashboardMenuItem(Icons.Default.Security, "Permissions", "App access", {}, Color(0xFF7C3AED), Color(0xFFF5F3FF))

        Spacer(modifier = Modifier.height(24.dp))

        Button(
            onClick = { 
                MockDataService.logout()
                onLogout()
            },
            modifier = Modifier.fillMaxWidth().height(56.dp),
            shape = RoundedCornerShape(12.dp),
            colors = ButtonDefaults.buttonColors(containerColor = Color(0xFFFEF2F2), contentColor = Color(0xFFDC2626))
        ) {
            Icon(Icons.Default.Logout, contentDescription = null)
            Spacer(modifier = Modifier.width(8.dp))
            Text("Sign Out", fontWeight = FontWeight.Bold)
        }
        
        Spacer(modifier = Modifier.height(80.dp))
    }
}
