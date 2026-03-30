package com.example.spisoksdetalyami.domain.usecase

import com.example.spisoksdetalyami.domain.repository.ProfileRepository

class GetProfileUseCase(private val repository: ProfileRepository) {
    operator fun invoke() = repository.getProfile()
}