package com.example.data.di

import com.example.core.repository.FavoritesRepository
import com.example.core.repository.ProfileRepository
import com.example.core.repository.RepoRepository
import com.example.data.api.RetrofitClient
import com.example.data.db.AppDatabase
import com.example.data.preferences.FilterPreferences
import com.example.data.repository.FavoritesRepositoryImpl
import com.example.data.repository.ProfileRepositoryImpl
import com.example.data.repository.RepoRepositoryImpl
import org.koin.android.ext.koin.androidContext
import org.koin.dsl.module

val dataModule = module {
    single { AppDatabase.create(androidContext()) }
    single { get<AppDatabase>().repoDao() }
    single { FilterPreferences(androidContext()) }

    single<RepoRepository> { RepoRepositoryImpl(RetrofitClient.api) }
    single<FavoritesRepository> { FavoritesRepositoryImpl(get()) }
    single<ProfileRepository> { ProfileRepositoryImpl(androidContext()) }
}