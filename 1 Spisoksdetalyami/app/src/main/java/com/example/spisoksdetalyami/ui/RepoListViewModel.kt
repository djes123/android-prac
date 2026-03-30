package com.example.spisoksdetalyami.ui

import androidx.lifecycle.ViewModel
import com.example.spisoksdetalyami.model.Repo
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow

class RepoListViewModel : ViewModel() {

    private val _repos = MutableStateFlow(getMockRepos())
    val repos: StateFlow<List<Repo>> = _repos

    private fun getMockRepos(): List<Repo> = listOf(
        Repo(1, "kotlin", "JetBrains/kotlin", "The Kotlin Programming Language.", "Kotlin", 48000, 5600, 48000, false, "JetBrains", "https://github.com/JetBrains/kotlin", "2024-04-01", listOf("kotlin", "compiler", "jvm")),
        Repo(2, "retrofit", "square/retrofit", "A type-safe HTTP client for Android.", "Java", 42000, 7100, 42000, false, "square", "https://github.com/square/retrofit", "2024-03-28", listOf("android", "http", "rest")),
        Repo(3, "okhttp", "square/okhttp", "Square's meticulous HTTP client.", "Kotlin", 44000, 9100, 44000, false, "square", "https://github.com/square/okhttp", "2024-03-25", listOf("android", "http", "networking")),
        Repo(4, "glide", "bumptech/glide", "An image loading and caching library.", "Java", 33000, 6100, 33000, false, "bumptech", "https://github.com/bumptech/glide", "2024-03-20", listOf("android", "image", "cache")),
        Repo(5, "compose-samples", "android/compose-samples", "Official Jetpack Compose samples.", "Kotlin", 19000, 4500, 19000, false, "android", "https://github.com/android/compose-samples", "2024-04-02", listOf("compose", "android", "ui")),
        Repo(6, "leakcanary", "square/leakcanary", "A memory leak detection library.", "Kotlin", 28000, 3900, 28000, false, "square", "https://github.com/square/leakcanary", "2024-02-15", listOf("android", "memory", "debug")),
        Repo(7, "dagger", "google/dagger", "A fast dependency injector.", "Java", 17000, 2000, 17000, false, "google", "https://github.com/google/dagger", "2024-03-10", listOf("di", "android", "java")),
        Repo(8, "room", "android/architecture-components-samples", "Android architecture components samples.", "Kotlin", 22000, 7800, 22000, false, "android", "https://github.com/android/architecture-components-samples", "2024-01-30", listOf("room", "database", "android")),
    )
}