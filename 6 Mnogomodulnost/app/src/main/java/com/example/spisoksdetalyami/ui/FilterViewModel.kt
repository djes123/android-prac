package com.example.spisoksdetalyami.ui

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.spisoksdetalyami.data.preferences.FilterPreferences
import com.example.spisoksdetalyami.data.preferences.FilterSettings
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch

class FilterViewModel(
    private val filterPreferences: FilterPreferences,
    private val badgeCache: BadgeCache
) : ViewModel() {

    private val _settings = MutableStateFlow(FilterSettings())
    val settings: StateFlow<FilterSettings> = _settings

    init {
        viewModelScope.launch {
            filterPreferences.filterSettings.collect {
                _settings.value = it
            }
        }
    }

    fun updateQuery(query: String) {
        _settings.value = _settings.value.copy(query = query)
    }

    fun updateSort(sort: String) {
        _settings.value = _settings.value.copy(sort = sort)
    }

    fun updateLanguage(language: String) {
        _settings.value = _settings.value.copy(language = language)
    }

    fun saveAndApply() {
        viewModelScope.launch {
            filterPreferences.saveFilterSettings(_settings.value)
            val s = _settings.value
            badgeCache.hasActiveFilters =
                s.query != "android" || s.sort != "stars" || s.language.isNotBlank()
        }
    }
}