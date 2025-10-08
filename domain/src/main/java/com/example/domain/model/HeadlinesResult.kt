package com.example.domain.model

data class HeadlinesResult(
    val newsArticles: List<Article>,
    val videoArticles: List<Article>,
//    val isBookmarked : Boolean,
//    val observeBookmarks: Flow<List<Article>>
)
