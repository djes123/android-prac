package com.example.core.repository

import com.example.core.model.Repo
import kotlinx.coroutines.flow.Flow

interface FavoritesRepository {
    fun getFavorites(): Flow<List<Repo>>
    suspend fun addFavorite(repo: Repo)
    suspend fun removeFavorite(repo: Repo)
    suspend fun isFavorite(id: Int): Boolean
}