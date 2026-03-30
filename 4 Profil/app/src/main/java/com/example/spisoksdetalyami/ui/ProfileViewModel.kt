package com.example.spisoksdetalyami.ui

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.spisoksdetalyami.domain.model.UserProfile
import com.example.spisoksdetalyami.domain.usecase.GetProfileUseCase
import com.example.spisoksdetalyami.domain.usecase.SaveProfileUseCase
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch

class ProfileViewModel(
    private val getProfileUseCase: GetProfileUseCase,
    private val saveProfileUseCase: SaveProfileUseCase
) : ViewModel() {

    val profile: StateFlow<UserProfile> = getProfileUseCase()
        .stateIn(viewModelScope, SharingStarted.Eagerly, UserProfile())

    fun saveProfile(profile: UserProfile) {
        viewModelScope.launch {
            saveProfileUseCase(profile)
        }
    }
}