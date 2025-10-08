package com.example.domain.repository

import kotlinx.coroutines.flow.Flow

interface NetworkStatusTracker {
    suspend fun observe(): Flow<Boolean>
}