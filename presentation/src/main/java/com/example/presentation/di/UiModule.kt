package com.example.presentation.di

import com.example.presentation.viewmodel.NewsViewModel
import org.koin.androidx.viewmodel.dsl.viewModel
import org.koin.dsl.module

object UiModule {
    fun getModule() = module{
        viewModel {
            NewsViewModel(
                get(),
                get(),
//                get()
            )
        }
    }
}