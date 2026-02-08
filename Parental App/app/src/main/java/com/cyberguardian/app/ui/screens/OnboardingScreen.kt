package com.cyberguardian.app.ui.screens

import androidx.compose.animation.animateColorAsState
import androidx.compose.animation.core.animateDpAsState
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

data class OnboardingPage(
    val title: String,
    val subtitle: String,
    val icon: ImageVector,
    val color: Color
)

@Composable
fun OnboardingScreen(onComplete: () -> Unit) {
    val pages = listOf(
        OnboardingPage("CyberGuardian", "Secure Parental Control", Icons.Default.Shield, Color(0xFF2563EB)),
        OnboardingPage("Monitor Activity", "Track app usage and screen time", Icons.Default.Assessment, Color(0xFF3B82F6)),
        OnboardingPage("Detect Threats", "Identify unsafe apps and phishing", Icons.Default.Warning, Color(0xFFEF4444)),
        OnboardingPage("Control & Protect", "Block harmful content and set limits", Icons.Default.Lock, Color(0xFF9333EA))
    )

    var currentPage by remember { mutableStateOf(0) }
    val current = pages[currentPage]

    Column(
        modifier = Modifier.fillMaxSize().background(Color.White).padding(24.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.SpaceBetween
    ) {
        // Visual
        Box(modifier = Modifier.weight(1f), contentAlignment = Alignment.Center) {
            Box(
                modifier = Modifier
                    .size(260.dp)
                    .clip(RoundedCornerShape(32.dp))
                    .background(current.color.copy(alpha = 0.05f))
                    .border(1.dp, Color(0xFFF3F4F6), RoundedCornerShape(32.dp)),
                contentAlignment = Alignment.Center
            ) {
                Icon(current.icon, contentDescription = null, tint = current.color, modifier = Modifier.size(120.dp))
            }
        }

        // Text Content
        Column(horizontalAlignment = Alignment.CenterHorizontally) {
            Text(
                text = current.title,
                fontSize = 32.sp,
                fontWeight = FontWeight.Bold,
                color = Color(0xFF111827),
                textAlign = TextAlign.Center
            )
            Spacer(modifier = Modifier.height(12.dp))
            Text(
                text = current.subtitle,
                fontSize = 18.sp,
                color = Color(0xFF6B7280),
                textAlign = TextAlign.Center,
                modifier = Modifier.padding(horizontal = 16.dp)
            )
        }

        Spacer(modifier = Modifier.height(48.dp))

        // Actions
        Column(horizontalAlignment = Alignment.CenterHorizontally) {
            Button(
                onClick = {
                    if (currentPage < pages.size - 1) currentPage++ else onComplete()
                },
                modifier = Modifier.fillMaxWidth().height(64.dp),
                shape = RoundedCornerShape(16.dp),
                colors = ButtonDefaults.buttonColors(containerColor = Color(0xFF2563EB))
            ) {
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Text(text = if (currentPage == pages.size - 1) "Get Started" else "Next", fontSize = 18.sp, fontWeight = FontWeight.Bold)
                    if (currentPage < pages.size - 1) {
                        Spacer(modifier = Modifier.width(8.dp))
                        Icon(Icons.Default.ArrowForward, contentDescription = null)
                    }
                }
            }

            Spacer(modifier = Modifier.height(24.dp))

            // Indicators
            Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                pages.forEachIndexed { index, _ ->
                    val width by animateDpAsState(targetValue = if (index == currentPage) 32.dp else 8.dp)
                    val color by animateColorAsState(targetValue = if (index == currentPage) Color(0xFF2563EB) else Color(0xFFD1D5DB))
                    Box(modifier = Modifier.size(width, 8.dp).clip(CircleShape).background(color))
                }
            }
        }
    }
}
