package com.example.domain.usecase

import com.example.domain.model.Article
import com.example.domain.repository.BookmarksRepository
import kotlinx.coroutines.flow.Flow

class GetBookmarkedArticlesUseCase(
    private val bookmarksRepository: BookmarksRepository
) {
//    operator fun invoke(): Flow<List<Article>> = bookmarksRepository.getBookmarkedArticles()
}
