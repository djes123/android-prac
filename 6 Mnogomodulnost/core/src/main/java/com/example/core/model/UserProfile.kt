package com.example.core.model

data class UserProfile(
    val fullName: String = "",
    val photoUri: String = "",
    val resumeUrl: String = "",
    val position: String = "",
    val pairTime: String = "",
    val notificationDestination: String = "list"
)