package com.example.spisoksdetalyami.domain.model

data class Repo(
    val id: Int,
    val name: String,
    val fullName: String,
    val description: String,
    val language: String?,
    val stars: Int,
    val forks: Int,
    val watchers: Int,
    val isPrivate: Boolean,
    val ownerName: String,
    val htmlUrl: String,
    val updatedAt: String,
    val topics: List<String>
)