package com.kamalbramwell.dating

import android.app.Application
import com.kamalbramwell.dating.di.appModule
import org.koin.android.ext.koin.androidContext
import org.koin.android.ext.koin.androidLogger
import org.koin.core.context.startKoin

class DatingApplication : Application() {
    override fun onCreate() {
        super.onCreate()

        startKoin {
            androidLogger()
            androidContext(this@DatingApplication)
            modules(appModule)
        }
    }
}
