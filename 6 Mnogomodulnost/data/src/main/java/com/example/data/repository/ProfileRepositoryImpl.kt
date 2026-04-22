package com.example.data.repository

import android.content.Context
import androidx.datastore.preferences.core.edit
import androidx.datastore.preferences.core.stringPreferencesKey
import androidx.datastore.preferences.preferencesDataStore
import com.example.core.model.UserProfile
import com.example.core.repository.ProfileRepository
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map

private val Context.profileDataStore by preferencesDataStore(name = "profile_prefs")

class ProfileRepositoryImpl(private val context: Context) : ProfileRepository {

    private val FULL_NAME = stringPreferencesKey("full_name")
    private val PHOTO_URI = stringPreferencesKey("photo_uri")
    private val RESUME_URL = stringPreferencesKey("resume_url")
    private val POSITION = stringPreferencesKey("position")
    private val PAIR_TIME = stringPreferencesKey("pair_time")
    private val NOTIFICATION_DEST = stringPreferencesKey("notification_destination")

    override fun getProfile(): Flow<UserProfile> = context.profileDataStore.data.map { prefs ->
        UserProfile(
            fullName = prefs[FULL_NAME] ?: "",
            photoUri = prefs[PHOTO_URI] ?: "",
            resumeUrl = prefs[RESUME_URL] ?: "",
            position = prefs[POSITION] ?: "",
            pairTime = prefs[PAIR_TIME] ?: "",
            notificationDestination = prefs[NOTIFICATION_DEST] ?: "list"
        )
    }

    override suspend fun saveProfile(profile: UserProfile) {
        context.profileDataStore.edit { prefs ->
            prefs[FULL_NAME] = profile.fullName
            prefs[PHOTO_URI] = profile.photoUri
            prefs[RESUME_URL] = profile.resumeUrl
            prefs[POSITION] = profile.position
            prefs[PAIR_TIME] = profile.pairTime
            prefs[NOTIFICATION_DEST] = profile.notificationDestination
        }
    }
}