package com.example.data.local

import android.content.Context
import androidx.datastore.core.DataStore
import androidx.datastore.dataStore

val Context.articleListDataStore: DataStore<Bookmarks.ArticleList> by dataStore(
    fileName = "articles.pb",
    serializer = ArticleListSerializer
)
