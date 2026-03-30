package com.example.spisoksdetalyami.domain.usecase

import com.example.spisoksdetalyami.domain.model.Repo
import com.example.spisoksdetalyami.domain.repository.FavoritesRepository

class RemoveFavoriteUseCase(private val repository: FavoritesRepository) {
    suspend operator fun invoke(repo: Repo) = repository.removeFavorite(repo)
}