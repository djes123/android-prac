package com.example.spisoksdetalyami.domain.repository

import com.example.spisoksdetalyami.domain.model.UserProfile
import kotlinx.coroutines.flow.Flow

interface ProfileRepository {
    fun getProfile(): Flow<UserProfile>
    suspend fun saveProfile(profile: UserProfile)
}