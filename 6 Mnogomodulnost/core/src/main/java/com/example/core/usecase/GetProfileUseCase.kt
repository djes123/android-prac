package com.example.core.usecase

import com.example.core.repository.ProfileRepository

class GetProfileUseCase(private val repository: ProfileRepository) {
    operator fun invoke() = repository.getProfile()
}