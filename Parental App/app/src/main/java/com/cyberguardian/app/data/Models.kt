package com.cyberguardian.app.data

import android.os.Parcelable
import androidx.compose.ui.graphics.vector.ImageVector
import kotlinx.parcelize.Parcelize

enum class UserRole {
    ADMIN, PARENT, CHILD
}

data class User(
    val id: String,
    val name: String,
    val email: String,
    val role: UserRole,
    val createdAt: Long = System.currentTimeMillis()
)

data class Child(
    val id: String,
    val name: String,
    val age: Int,
    val device: String,
    val parentId: String
)

data class AppUsage(
    val name: String,
    val time: String,
    val category: String,
    val iconName: String, // Reference to Lucide-inspired icons
    val colorHex: String
)

data class Threat(
    val id: String,
    val title: String,
    val description: String,
    val time: String,
    val riskLevel: RiskLevel
)

enum class RiskLevel {
    LOW, MEDIUM, HIGH
}

data class BlockedSite(
    val url: String,
    val type: String,
    val time: String,
    val reason: String
)

data class ActivityLog(
    val app: String,
    val time: String,
    val action: String,
    val type: String
)
