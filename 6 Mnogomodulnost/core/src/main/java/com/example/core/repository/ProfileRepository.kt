package com.example.core.repository

import com.example.core.model.UserProfile
import kotlinx.coroutines.flow.Flow

interface ProfileRepository {
    fun getProfile(): Flow<UserProfile>
    suspend fun saveProfile(profile: UserProfile)
}