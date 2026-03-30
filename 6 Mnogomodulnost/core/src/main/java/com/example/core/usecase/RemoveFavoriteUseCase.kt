package com.example.core.usecase

import com.example.core.model.Repo
import com.example.core.repository.FavoritesRepository

class RemoveFavoriteUseCase(private val repository: FavoritesRepository) {
    suspend operator fun invoke(repo: Repo) = repository.removeFavorite(repo)
}