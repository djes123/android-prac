package com.example.spisoksdetalyami.data.db

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "favorites")
data class RepoEntity(
    @PrimaryKey val id: Int,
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
    val topics: String
)