package com.example.spisoksdetalyami.ui

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.spisoksdetalyami.data.preferences.FilterPreferences
import com.example.spisoksdetalyami.domain.model.Repo
import com.example.spisoksdetalyami.domain.usecase.GetReposUseCase
import kotlinx.coroutines.flow.*
import kotlinx.coroutines.launch

sealed class RepoUiState {
    object Loading : RepoUiState()
    data class Success(val repos: List<Repo>) : RepoUiState()
    data class Error(val message: String) : RepoUiState()
}

class RepoListViewModel(
    private val getReposUseCase: GetReposUseCase,
    private val filterPreferences: FilterPreferences,
    private val badgeCache: BadgeCache
) : ViewModel() {

    private val _uiState = MutableStateFlow<RepoUiState>(RepoUiState.Loading)
    val uiState: StateFlow<RepoUiState> = _uiState

    val hasActiveFilters: StateFlow<Boolean> = filterPreferences.filterSettings
        .map { it.query != "android" || it.sort != "stars" || it.language.isNotBlank() }
        .onEach { badgeCache.hasActiveFilters = it }
        .stateIn(viewModelScope, SharingStarted.Eagerly, false)

    init {
        viewModelScope.launch {
            filterPreferences.filterSettings.collect { settings ->
                loadRepos(settings.query, settings.sort)
            }
        }
    }

    fun loadRepos(query: String = "android", sort: String = "stars") {
        viewModelScope.launch {
            _uiState.value = RepoUiState.Loading
            try {
                val repos = getReposUseCase(query = query, sort = sort)
                _uiState.value = RepoUiState.Success(repos)
            } catch (e: Exception) {
                _uiState.value = RepoUiState.Error(e.message ?: "Unknown error")
            }
        }
    }
}