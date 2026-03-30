package com.example.spisoksdetalyami.domain.usecase

import com.example.spisoksdetalyami.domain.repository.FavoritesRepository

class GetFavoritesUseCase(private val repository: FavoritesRepository) {
    operator fun invoke() = repository.getFavorites()
}