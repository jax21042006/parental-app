package com.cyberguardian.app.ui.screens

import androidx.compose.animation.*
import androidx.compose.animation.core.*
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
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.cyberguardian.app.ui.components.CompactStatCard
import com.cyberguardian.app.ui.components.DashboardMenuItem
import kotlinx.coroutines.delay

@Composable
fun ThreatCenterView() {
    var subView by remember { mutableStateOf("main") } // main, unsafe, blocked
    var scanStatus by remember { mutableStateOf("idle") } // idle, scanning, complete
    var progress by remember { mutableStateOf(0f) }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .verticalScroll(rememberScrollState())
            .padding(20.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        if (subView == "main") {
            Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(16.dp)) {
                CompactStatCard("Threats", "13", Icons.Default.Shield, Color(0xFFEF4444), Modifier.weight(1f))
                CompactStatCard("High Risk", "7", Icons.Default.Report, Color(0xFFF97316), Modifier.weight(1f))
            }

            Spacer(modifier = Modifier.height(24.dp))

            // Scanning UI
            Card(
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(24.dp),
                colors = CardDefaults.cardColors(containerColor = Color.White)
            ) {
                Column(
                    modifier = Modifier.padding(24.dp).fillMaxWidth(),
                    horizontalAlignment = Alignment.CenterHorizontally
                ) {
                    if (scanStatus == "idle") {
                        Icon(Icons.Default.Shield, contentDescription = null, tint = Color(0xFFE5E7EB), modifier = Modifier.size(80.dp))
                        Spacer(modifier = Modifier.height(16.dp))
                        Text("System Status Unknown", fontWeight = FontWeight.Bold, fontSize = 18.sp)
                        Text("Run a scan to check security", color = Color.Gray, fontSize = 14.sp)
                        Spacer(modifier = Modifier.height(24.dp))
                        Button(onClick = { scanStatus = "scanning" }, shape = RoundedCornerShape(12.dp)) {
                            Text("Start Scan")
                        }
                    } else if (scanStatus == "scanning") {
                        LaunchedEffect(Unit) {
                            while (progress < 1.0f) {
                                delay(50)
                                progress += 0.02f
                            }
                            scanStatus = "complete"
                        }
                        Box(contentAlignment = Alignment.Center, modifier = Modifier.size(100.dp)) {
                            CircularProgressIndicator(progress = progress, modifier = Modifier.fillMaxSize(), strokeWidth = 8.dp)
                            Text("${(progress * 100).toInt()}%", fontWeight = FontWeight.Bold)
                        }
                        Spacer(modifier = Modifier.height(16.dp))
                        Text("Scanning...", fontWeight = FontWeight.Bold)
                    } else {
                        Icon(Icons.Default.CheckCircle, contentDescription = null, tint = Color(0xFF10B981), modifier = Modifier.size(64.dp))
                        Spacer(modifier = Modifier.height(16.dp))
                        Text("Scan Complete", fontWeight = FontWeight.Bold, fontSize = 18.sp)
                        Text("5 unsafe apps found", color = Color.Red, fontWeight = FontWeight.Medium)
                    }
                }
            }

            Spacer(modifier = Modifier.height(24.dp))

            DashboardMenuItem(Icons.Default.Warning, "Unsafe Apps", "5 flagged", { subView = "unsafe" }, Color(0xFFDC2626), Color(0xFFFEF2F2))
            DashboardMenuItem(Icons.Default.Language, "Blocked Sites", "8 today", { subView = "blocked" }, Color(0xFFEA580C), Color(0xFFFFF7ED))
        } else if (subView == "blocked") {
            Row(verticalAlignment = Alignment.CenterVertically, modifier = Modifier.fillMaxWidth()) {
                IconButton(onClick = { subView = "main" }) { Icon(Icons.Default.ArrowBack, null) }
                Text("Blocked Sites", fontSize = 20.sp, fontWeight = FontWeight.Bold)
            }
            Spacer(modifier = Modifier.height(24.dp))
            MockDataService.blockedSites.forEach { site ->
                BlockedSiteItem(site)
            }
        } else if (subView == "unsafe") {
            Row(verticalAlignment = Alignment.CenterVertically, modifier = Modifier.fillMaxWidth()) {
                IconButton(onClick = { subView = "main" }) { Icon(Icons.Default.ArrowBack, null) }
                Text("Unsafe Apps", fontSize = 20.sp, fontWeight = FontWeight.Bold)
            }
            Spacer(modifier = Modifier.height(16.dp))
            Text("5 apps have been flagged as potentially unsafe.", color = Color.Gray, fontSize = 14.sp)
            Spacer(modifier = Modifier.height(16.dp))
            // Reuse AppUsageListItem with risk indicator
            MockDataService.appsUsage.forEach { app ->
                UnsafeAppItem(app)
            }
        }
        
        Spacer(modifier = Modifier.height(80.dp))
    }
}

@Composable
fun BlockedSiteItem(site: com.cyberguardian.app.data.BlockedSite) {
    Card(
        modifier = Modifier.fillMaxWidth().padding(bottom = 12.dp),
        shape = RoundedCornerShape(16.dp),
        colors = CardDefaults.cardColors(containerColor = Color.White)
    ) {
        Column(modifier = Modifier.padding(16.dp)) {
            Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
                Text(site.url, fontWeight = FontWeight.Bold, color = Color(0xFF111827))
                Surface(color = Color(0xFFFEF2F2), shape = RoundedCornerShape(4.dp)) {
                    Text(site.type, color = Color(0xFFDC2626), fontSize = 10.sp, fontWeight = FontWeight.Bold, modifier = Modifier.padding(horizontal = 6.dp, vertical = 2.dp))
                }
            }
            Text("Reason: ${site.reason}", fontSize = 12.sp, color = Color.Gray, modifier = Modifier.padding(top = 4.dp))
            Text(site.time, fontSize = 10.sp, color = Color.LightGray, modifier = Modifier.padding(top = 4.dp))
        }
    }
}

@Composable
fun UnsafeAppItem(app: com.cyberguardian.app.data.AppUsage) {
    Card(
        modifier = Modifier.fillMaxWidth().padding(bottom = 12.dp),
        shape = RoundedCornerShape(16.dp),
        colors = CardDefaults.cardColors(containerColor = Color.White)
    ) {
        Row(modifier = Modifier.padding(16.dp), verticalAlignment = Alignment.CenterVertically) {
            Icon(Icons.Default.Apps, null, tint = Color.Gray, modifier = Modifier.size(24.dp))
            Spacer(modifier = Modifier.width(16.dp))
            Column(modifier = Modifier.weight(1f)) {
                Text(app.name, fontWeight = FontWeight.Bold)
                Text("Content Warning", fontSize = 12.sp, color = Color.Gray)
            }
            Surface(color = Color(0xFFFFF7ED), shape = RoundedCornerShape(4.dp)) {
                Text("HIGH RISK", color = Color(0xFFEA580C), fontSize = 10.sp, fontWeight = FontWeight.Bold, modifier = Modifier.padding(horizontal = 6.dp, vertical = 2.dp))
            }
        }
    }
}
