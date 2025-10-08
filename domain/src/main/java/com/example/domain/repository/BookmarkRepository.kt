package com.example.domain.repository//package com.example.repository

//import com.example.news.data.model.Bookmarks
import com.example.domain.model.Article
import kotlinx.coroutines.flow.Flow

interface BookmarksRepository {
//    val bookmarksFlow: Flow<List<Bookmarks.Article>>

    suspend fun addBookmark(article: Article)

    suspend fun removeBookmark(articleUrl: String)
}
