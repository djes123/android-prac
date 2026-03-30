package com.example.core.usecase

import com.example.core.model.Repo
import com.example.core.repository.FavoritesRepository

class AddFavoriteUseCase(private val repository: FavoritesRepository) {
    suspend operator fun invoke(repo: Repo) = repository.addFavorite(repo)
}