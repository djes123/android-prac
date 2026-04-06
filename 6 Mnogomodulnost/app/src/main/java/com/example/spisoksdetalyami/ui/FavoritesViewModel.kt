package com.example.spisoksdetalyami.ui

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.core.model.Repo
import com.example.core.usecase.AddFavoriteUseCase
import com.example.core.usecase.GetFavoritesUseCase
import com.example.core.usecase.RemoveFavoriteUseCase
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch

class FavoritesViewModel(
    getFavoritesUseCase: GetFavoritesUseCase,
    private val addFavoriteUseCase: AddFavoriteUseCase,
    private val removeFavoriteUseCase: RemoveFavoriteUseCase
) : ViewModel() {

    val favorites: StateFlow<List<Repo>> = getFavoritesUseCase()
        .stateIn(viewModelScope, SharingStarted.Eagerly, emptyList())

    fun addFavorite(repo: Repo) {
        viewModelScope.launch { addFavoriteUseCase(repo) }
    }

    fun removeFavorite(repo: Repo) {
        viewModelScope.launch { removeFavoriteUseCase(repo) }
    }
}