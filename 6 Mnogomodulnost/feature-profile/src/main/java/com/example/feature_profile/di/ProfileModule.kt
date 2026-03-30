package com.example.feature_profile.di

import com.example.core.usecase.GetProfileUseCase
import com.example.core.usecase.SaveProfileUseCase
import com.example.feature_profile.ProfileViewModel
import org.koin.android.ext.koin.androidContext
import org.koin.androidx.viewmodel.dsl.viewModel
import org.koin.dsl.module

val profileModule = module {
    factory { GetProfileUseCase(get()) }
    factory { SaveProfileUseCase(get()) }
    viewModel { ProfileViewModel(get(), get(), androidContext()) }
}