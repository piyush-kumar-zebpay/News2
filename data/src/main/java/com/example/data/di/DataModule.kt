package com.example.data.di

import com.example.data.local.ArticleDatabase
import com.example.data.remote.NewsApi
import com.example.data.remote.VideoNewsApi
import com.example.data.repository.NewsRepositoryImpl
import com.example.data.utils.NetworkStatusTrackerImpl
import com.example.domain.repository.NetworkStatusTracker
import com.example.domain.repository.NewsRepository
import io.ktor.client.HttpClient
import io.ktor.client.engine.cio.CIO
import io.ktor.client.plugins.contentnegotiation.ContentNegotiation
import io.ktor.serialization.kotlinx.json.json
import kotlinx.serialization.json.Json
import org.koin.android.ext.koin.androidContext
import org.koin.core.module.dsl.bind
import org.koin.core.module.dsl.singleOf
import org.koin.dsl.module

object DataModule {
    private const val API_KEY = "373defa50545436bbc2c603ed356fb6d"

    fun getModules() = module {
        single {
            HttpClient(CIO) {
                install(ContentNegotiation) {
                    json(Json { ignoreUnknownKeys = false; isLenient = false })
                }
            }
        }

        singleOf(::NewsApi)
        singleOf(::VideoNewsApi)

        single { ArticleDatabase.getDatabase(androidContext()) }
        single { get<ArticleDatabase>().articleDao() }

        single<NewsRepository> {
            NewsRepositoryImpl(
                get(), get(), API_KEY, get(), context = androidContext()
            )
        }

//        single<BookmarksRepository> {
//            BookmarksRepositoryImpl(androidContext())
//        }

        singleOf(::NetworkStatusTrackerImpl) { bind<NetworkStatusTracker>() }

//        single { BookmarksRepository(androidContext()) }
    }
}
