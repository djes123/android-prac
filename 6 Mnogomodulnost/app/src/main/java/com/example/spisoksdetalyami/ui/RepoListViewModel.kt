package com.example.spisoksdetalyami.ui

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import androidx.paging.Pager
import androidx.paging.PagingConfig
import androidx.paging.PagingData
import androidx.paging.cachedIn
import com.example.core.model.Repo
import com.example.core.usecase.GetReposUseCase
import com.example.data.api.RetrofitClient
import com.example.data.paging.RepoPagingSource
import com.example.data.preferences.FilterPreferences
import kotlinx.coroutines.flow.*
import kotlinx.coroutines.launch

class RepoListViewModel(
    private val getReposUseCase: GetReposUseCase,
    private val filterPreferences: FilterPreferences,
    private val badgeCache: BadgeCache
) : ViewModel() {

    private val _currentQuery = MutableStateFlow("android")
    private val _currentSort = MutableStateFlow("stars")

    val reposFlow: StateFlow<PagingData<Repo>> = combine(
        _currentQuery,
        _currentSort
    ) { query, sort ->
        Pager(
            config = PagingConfig(
                pageSize = 20,
                prefetchDistance = 5,
                enablePlaceholders = false
            ),
            pagingSourceFactory = {
                RepoPagingSource(RetrofitClient.api, query, sort)
            }
        ).flow
    }
        .flatMapLatest { it }
        .cachedIn(viewModelScope)
        .stateIn(viewModelScope, SharingStarted.Eagerly, PagingData.empty())

    val hasActiveFilters: StateFlow<Boolean> = filterPreferences.filterSettings
        .map { it.query != "android" || it.sort != "stars" || it.language.isNotBlank() }
        .onEach { badgeCache.hasActiveFilters = it }
        .stateIn(viewModelScope, SharingStarted.Eagerly, false)

    init {
        viewModelScope.launch {
            filterPreferences.filterSettings.collect { settings ->
                _currentQuery.value = settings.query
                _currentSort.value = settings.sort
            }
        }
    }

    fun loadRepos(query: String, sort: String = "stars") {
        _currentQuery.value = query
        _currentSort.value = sort
    }
}