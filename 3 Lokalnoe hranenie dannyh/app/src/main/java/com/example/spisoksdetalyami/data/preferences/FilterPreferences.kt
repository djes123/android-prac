package com.example.spisoksdetalyami.data.preferences

import android.content.Context
import androidx.datastore.preferences.core.edit
import androidx.datastore.preferences.core.stringPreferencesKey
import androidx.datastore.preferences.preferencesDataStore
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map

private val Context.dataStore by preferencesDataStore(name = "filter_prefs")

data class FilterSettings(
    val query: String = "android",
    val sort: String = "stars",
    val language: String = ""
)

class FilterPreferences(private val context: Context) {

    private val QUERY_KEY = stringPreferencesKey("query")
    private val SORT_KEY = stringPreferencesKey("sort")
    private val LANGUAGE_KEY = stringPreferencesKey("language")

    val filterSettings: Flow<FilterSettings> = context.dataStore.data.map { prefs ->
        FilterSettings(
            query = prefs[QUERY_KEY] ?: "android",
            sort = prefs[SORT_KEY] ?: "stars",
            language = prefs[LANGUAGE_KEY] ?: ""
        )
    }

    suspend fun saveFilterSettings(settings: FilterSettings) {
        context.dataStore.edit { prefs ->
            prefs[QUERY_KEY] = settings.query
            prefs[SORT_KEY] = settings.sort
            prefs[LANGUAGE_KEY] = settings.language
        }
    }
}