package com.example.news2

import android.app.Application
import org.koin.android.ext.koin.androidContext
import org.koin.core.context.startKoin
import timber.log.Timber
import com.example.data.di.DataModule
import com.example.domain.di.DomainModule
import com.example.presentation.di.UiModule

class NewsApplication: Application() {
    override fun onCreate() {
        super.onCreate()

        startKoin {
            androidContext(this@NewsApplication)
            modules(DataModule.getModules() +
                    DomainModule.getModules() +
                    listOf(UiModule.getModule()))
        }

//        if (BuildConfig.DEBUG) {
//            Timber.plant(Timber.DebugTree())
//        }
    }
}
