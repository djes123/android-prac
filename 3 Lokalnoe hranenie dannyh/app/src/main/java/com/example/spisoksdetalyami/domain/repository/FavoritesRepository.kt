package com.example.spisoksdetalyami.domain.repository

import com.example.spisoksdetalyami.domain.model.Repo
import kotlinx.coroutines.flow.Flow

interface FavoritesRepository {
    fun getFavorites(): Flow<List<Repo>>
    suspend fun addFavorite(repo: Repo)
    suspend fun removeFavorite(repo: Repo)
    suspend fun isFavorite(id: Int): Boolean
}