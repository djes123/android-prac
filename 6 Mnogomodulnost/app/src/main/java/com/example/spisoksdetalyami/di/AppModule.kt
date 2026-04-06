package com.example.spisoksdetalyami.di

import com.example.core.usecase.AddFavoriteUseCase
import com.example.core.usecase.GetFavoritesUseCase
import com.example.core.usecase.GetReposUseCase
import com.example.core.usecase.RemoveFavoriteUseCase
import com.example.data.preferences.FilterPreferences
import com.example.spisoksdetalyami.ui.BadgeCache
import com.example.spisoksdetalyami.ui.FavoritesViewModel
import com.example.spisoksdetalyami.ui.FilterViewModel
import com.example.spisoksdetalyami.ui.RepoListViewModel
import org.koin.androidx.viewmodel.dsl.viewModel
import org.koin.dsl.module

val appModule = module {
    single { BadgeCache() }

    factory { GetReposUseCase(get()) }
    factory { GetFavoritesUseCase(get()) }
    factory { AddFavoriteUseCase(get()) }
    factory { RemoveFavoriteUseCase(get()) }

    viewModel { RepoListViewModel(get<GetReposUseCase>(), get<FilterPreferences>(), get<BadgeCache>()) }
    viewModel { FilterViewModel(get<FilterPreferences>(), get<BadgeCache>()) }
    viewModel { FavoritesViewModel(get<GetFavoritesUseCase>(), get<AddFavoriteUseCase>(), get<RemoveFavoriteUseCase>()) }
}