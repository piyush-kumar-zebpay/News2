package com.example.domain.usecase

import com.example.domain.model.HeadlinesResult
import com.example.domain.model.Result
import com.example.domain.repository.NewsRepository

class GetTopHeadlinesUseCase(private val repository: NewsRepository) {
    suspend operator fun invoke(): Result<HeadlinesResult> {
        return repository.getTopHeadlines()
    }
}
