package com.example.spisoksdetalyami.domain.usecase

import com.example.spisoksdetalyami.domain.model.UserProfile
import com.example.spisoksdetalyami.domain.repository.ProfileRepository

class SaveProfileUseCase(private val repository: ProfileRepository) {
    suspend operator fun invoke(profile: UserProfile) = repository.saveProfile(profile)
}