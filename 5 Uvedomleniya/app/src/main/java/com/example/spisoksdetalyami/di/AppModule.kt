package com.example.spisoksdetalyami.di

import com.example.spisoksdetalyami.data.api.RetrofitClient
import com.example.spisoksdetalyami.data.db.AppDatabase
import com.example.spisoksdetalyami.data.preferences.FilterPreferences
import com.example.spisoksdetalyami.data.repository.FavoritesRepositoryImpl
import com.example.spisoksdetalyami.data.repository.ProfileRepositoryImpl
import com.example.spisoksdetalyami.data.repository.RepoRepositoryImpl
import com.example.spisoksdetalyami.domain.repository.FavoritesRepository
import com.example.spisoksdetalyami.domain.repository.ProfileRepository
import com.example.spisoksdetalyami.domain.repository.RepoRepository
import com.example.spisoksdetalyami.domain.usecase.*
import com.example.spisoksdetalyami.ui.*
import org.koin.android.ext.koin.androidContext
import org.koin.androidx.viewmodel.dsl.viewModel
import org.koin.dsl.module

val appModule = module {

    single { AppDatabase.create(androidContext()) }
    single { get<AppDatabase>().repoDao() }

    single { FilterPreferences(androidContext()) }

    single { BadgeCache() }

    single<RepoRepository> { RepoRepositoryImpl(RetrofitClient.api) }
    single<FavoritesRepository> { FavoritesRepositoryImpl(get()) }
    single<ProfileRepository> { ProfileRepositoryImpl(androidContext()) }

    factory { GetReposUseCase(get()) }
    factory { GetFavoritesUseCase(get()) }
    factory { AddFavoriteUseCase(get()) }
    factory { RemoveFavoriteUseCase(get()) }
    factory { GetProfileUseCase(get()) }
    factory { SaveProfileUseCase(get()) }

    viewModel { RepoListViewModel(get(), get(), get()) }
    viewModel { FilterViewModel(get(), get()) }
    viewModel { FavoritesViewModel(get(), get(), get()) }
    viewModel { ProfileViewModel(get(), get(), androidContext()) }
}