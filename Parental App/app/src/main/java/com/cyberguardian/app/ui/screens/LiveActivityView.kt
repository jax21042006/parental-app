package com.cyberguardian.app.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.cyberguardian.app.ui.components.DashboardMenuItem

@Composable
fun LiveActivityView() {
    var subView by remember { mutableStateOf("main") } // main, app_usage, logs

    Column(
        modifier = Modifier
            .fillMaxSize()
            .verticalScroll(rememberScrollState())
            .padding(20.dp)
    ) {
        if (subView == "main") {
            // Live Header
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .clip(RoundedCornerShape(24.dp))
                    .background(Brush.linearGradient(listOf(Color(0xFF4F46E5), Color(0xFF1D4ED8))))
                    .padding(24.dp)
            ) {
                Column {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween
                    ) {
                        Icon(Icons.Default.Waves, contentDescription = null, tint = Color.White.copy(alpha = 0.5f))
                        Surface(
                            color = Color.White.copy(alpha = 0.2f),
                            shape = RoundedCornerShape(4.dp)
                        ) {
                            Text(
                                "LIVE NOW",
                                color = Color.White,
                                fontSize = 10.sp,
                                fontWeight = FontWeight.Bold,
                                modifier = Modifier.padding(horizontal = 8.dp, vertical = 4.dp)
                            )
                        }
                    }
                    Spacer(modifier = Modifier.height(16.dp))
                    Text("Using Instagram", color = Color.White, fontSize = 20.sp, fontWeight = FontWeight.Bold)
                    Text("Active for 23m", color = Color.White.copy(alpha = 0.7f), fontSize = 14.sp)
                }
            }

            Spacer(modifier = Modifier.height(24.dp))

            Text("Activity Options", fontWeight = FontWeight.Bold, fontSize = 16.sp, color = Color(0xFF111827))
            Spacer(modifier = Modifier.height(16.dp))

            DashboardMenuItem(
                icon = Icons.Default.Schedule,
                title = "App Usage",
                subtitle = "View detailed breakdown",
                onClick = { subView = "app_usage" },
                iconColor = Color(0xFF2563EB),
                iconBgColor = Color(0xFFEFF6FF)
            )

            DashboardMenuItem(
                icon = Icons.Default.List,
                title = "Activity Logs",
                subtitle = "Recent history & alerts",
                onClick = { subView = "logs" },
                iconColor = Color(0xFF9333EA),
                iconBgColor = Color(0xFFFAF5FF)
            )
        } else if (subView == "app_usage") {
            Row(verticalAlignment = Alignment.CenterVertically) {
                IconButton(onClick = { subView = "main" }) { Icon(Icons.Default.ArrowBack, null) }
                Text("App Usage", fontSize = 20.sp, fontWeight = FontWeight.Bold)
            }
            Spacer(modifier = Modifier.height(24.dp))
            MockDataService.appsUsage.forEach { app ->
                AppUsageListItem(app)
            }
        } else if (subView == "logs") {
            Row(verticalAlignment = Alignment.CenterVertically) {
                IconButton(onClick = { subView = "main" }) { Icon(Icons.Default.ArrowBack, null) }
                Text("Activity Logs", fontSize = 20.sp, fontWeight = FontWeight.Bold)
            }
            Spacer(modifier = Modifier.height(24.dp))
            ActivityLogsList()
        }
        
        Spacer(modifier = Modifier.height(80.dp))
    }
}

@Composable
fun AppUsageListItem(app: com.cyberguardian.app.data.AppUsage) {
    Card(
        modifier = Modifier.fillMaxWidth().padding(bottom = 8.dp),
        shape = RoundedCornerShape(16.dp),
        colors = CardDefaults.cardColors(containerColor = Color.White),
        border = androidx.compose.foundation.BorderStroke(1.dp, Color(0xFFF3F4F6))
    ) {
        Row(modifier = Modifier.padding(16.dp), verticalAlignment = Alignment.CenterVertically) {
            Box(
                modifier = Modifier.size(40.dp).background(Color(android.graphics.Color.parseColor(app.colorHex)).copy(alpha = 0.1f), RoundedCornerShape(8.dp)),
                contentAlignment = Alignment.Center
            ) {
                Icon(Icons.Default.Apps, null, tint = Color(android.graphics.Color.parseColor(app.colorHex)))
            }
            Spacer(modifier = Modifier.width(16.dp))
            Column(modifier = Modifier.weight(1f)) {
                Text(app.name, fontWeight = FontWeight.Bold)
                Text(app.category, fontSize = 12.sp, color = Color.Gray)
            }
            Text(app.time, fontWeight = FontWeight.Medium)
        }
    }
}

@Composable
fun ActivityLogsList() {
    val logs = listOf(
        Pair("Instagram", "2:45 PM"),
        Pair("YouTube", "1:30 PM"),
        Pair("Chrome", "1:15 PM"),
        Pair("TikTok", "12:45 PM")
    )
    
    logs.forEach { (app, time) ->
        Row(modifier = Modifier.fillMaxWidth().padding(bottom = 16.dp), verticalAlignment = Alignment.Top) {
            Box(modifier = Modifier.size(8.dp).offset(y = 6.dp).background(Color(0xFF2563EB), CircleShape))
            Spacer(modifier = Modifier.width(16.dp))
            Column {
                Text(app, fontWeight = FontWeight.Bold, fontSize = 14.sp)
                Text(time, color = Color.Gray, fontSize = 12.sp)
            }
        }
    }
}
