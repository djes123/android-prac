package com.example.core.usecase

import com.example.core.model.UserProfile
import com.example.core.repository.ProfileRepository

class SaveProfileUseCase(private val repository: ProfileRepository) {
    suspend operator fun invoke(profile: UserProfile) = repository.saveProfile(profile)
}