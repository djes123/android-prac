package com.example.core.usecase

import com.example.core.repository.FavoritesRepository

class GetFavoritesUseCase(private val repository: FavoritesRepository) {
    operator fun invoke() = repository.getFavorites()
}