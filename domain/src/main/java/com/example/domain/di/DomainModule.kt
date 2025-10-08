package com.example.domain.di

import com.example.domain.usecase.*
import org.koin.core.module.dsl.singleOf
import org.koin.dsl.module


object DomainModule {
    fun getModules() = module{
        singleOf(::GetTopHeadlinesUseCase)
        singleOf(::GetInternetStatusUseCase)
        singleOf(::GetBookmarkedArticlesUseCase)
//        singleOf(::BookmarkArticleUseCase)
    }
}
