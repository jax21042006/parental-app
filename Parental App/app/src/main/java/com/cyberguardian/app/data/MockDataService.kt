package com.cyberguardian.app.data

import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow

object MockDataService {
    
    private val _currentUser = MutableStateFlow<User?>(null)
    val currentUser: StateFlow<User?> = _currentUser

    private val _children = MutableStateFlow<List<Child>>(emptyList())
    val children: StateFlow<List<Child>> = _children

    fun login(email: String, role: UserRole, name: String) {
        _currentUser.value = User(
            id = "mock-uid",
            name = name,
            email = email,
            role = role
        )
        
        if (role == UserRole.PARENT) {
            _children.value = listOf(
                Child("1", "Alex Johnson", 12, "iPhone", "mock-uid"),
                Child("2", "Emma Wilson", 10, "Android", "mock-uid")
            )
        }
    }

    fun logout() {
        _currentUser.value = null
        _children.value = emptyList()
    }

    val appsUsage = listOf(
        AppUsage("Instagram", "2h 15m", "Social", "Camera", "#FF69B4"),
        AppUsage("YouTube", "1h 45m", "Entertainment", "Video", "#FF0000"),
        AppUsage("TikTok", "1h 20m", "Social", "Music", "#000000")
    )

    val blockedSites = listOf(
        BlockedSite("bet365.com", "Gambling", "2:30 PM", "Gambling content"),
        BlockedSite("adult-proxy.net", "Adult", "1:15 PM", "Adult filter")
    )
}
