package com.cyberguardian.app.ui.screens

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.cyberguardian.app.ui.components.CompactStatCard
import com.cyberguardian.app.ui.components.DashboardMenuItem

@Composable
fun DashboardView(
    onNavigate: (String) -> Unit
) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .verticalScroll(rememberScrollState())
            .padding(20.dp)
    ) {
        Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(16.dp)) {
            CompactStatCard(
                title = "Screen Time",
                value = "4h 32m",
                icon = Icons.Default.Schedule,
                color = Color(0xFF3B82F6),
                modifier = Modifier.weight(1f)
            )
            CompactStatCard(
                title = "Threats Blocked",
                value = "13",
                icon = Icons.Default.Shield,
                color = Color(0xFFEF4444),
                modifier = Modifier.weight(1f)
            )
        }

        Spacer(modifier = Modifier.height(24.dp))

        DashboardMenuItem(
            icon = Icons.Default.Description,
            title = "Daily Report",
            subtitle = "Today's activity summary",
            onClick = { onNavigate("daily_report") },
            iconColor = Color(0xFFEA580C),
            iconBgColor = Color(0xFFFFF7ED)
        )
        
        DashboardMenuItem(
            icon = Icons.Default.Zap,
            title = "Live Activity",
            subtitle = "Real-time monitoring",
            onClick = { onNavigate("activity") },
            iconColor = Color(0xFF2563EB),
            iconBgColor = Color(0xFFEFF6FF)
        )

        DashboardMenuItem(
            icon = Icons.Default.Shield,
            title = "Threat Center",
            subtitle = "Security alerts",
            onClick = { onNavigate("threats") },
            iconColor = Color(0xFFDC2626),
            iconBgColor = Color(0xFFFEF2F2)
        )

        DashboardMenuItem(
            icon = Icons.Default.TrendingUp,
            title = "Weekly Insights",
            subtitle = "Trends & patterns",
            onClick = { onNavigate("weekly_insights") },
            iconColor = Color(0xFF9333EA),
            iconBgColor = Color(0xFFFAF5FF)
        )
        
        Spacer(modifier = Modifier.height(80.dp)) // Bottom nav padding
    }
}
