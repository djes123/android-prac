package com.example.spisoksdetalyami.ui

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.spisoksdetalyami.data.api.RetrofitClient
import com.example.spisoksdetalyami.data.repository.RepoRepositoryImpl
import com.example.spisoksdetalyami.domain.model.Repo
import com.example.spisoksdetalyami.domain.usecase.GetReposUseCase
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch

sealed class RepoUiState {
    object Loading : RepoUiState()
    data class Success(val repos: List<Repo>) : RepoUiState()
    data class Error(val message: String) : RepoUiState()
}

class RepoListViewModel : ViewModel() {

    private val repository = RepoRepositoryImpl(RetrofitClient.api)
    private val getReposUseCase = GetReposUseCase(repository)

    private val _uiState = MutableStateFlow<RepoUiState>(RepoUiState.Loading)
    val uiState: StateFlow<RepoUiState> = _uiState

    private var currentQuery = "android"
    private var currentSort = "stars"

    init {
        loadRepos()
    }

    fun loadRepos(query: String = currentQuery, sort: String = currentSort) {
        currentQuery = query
        currentSort = sort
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