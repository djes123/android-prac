package com.example.spisoksdetalyami

import android.app.Application
import com.example.data.di.dataModule
import com.example.feature_profile.di.profileModule
import com.example.spisoksdetalyami.di.appModule
import com.example.spisoksdetalyami.notification.NotificationHelper
import org.koin.android.ext.koin.androidContext
import org.koin.core.context.startKoin

class App : Application() {
    override fun onCreate() {
        super.onCreate()
        startKoin {
            androidContext(this@App)
            modules(appModule, dataModule, profileModule)
        }
        NotificationHelper.createNotificationChannel(this)
    }
}