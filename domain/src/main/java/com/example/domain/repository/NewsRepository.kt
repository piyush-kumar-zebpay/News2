package com.example.domain.repository

import com.example.domain.model.HeadlinesResult
import com.example.domain.model.Result

interface NewsRepository {
    suspend fun getTopHeadlines(): Result<HeadlinesResult>
}
