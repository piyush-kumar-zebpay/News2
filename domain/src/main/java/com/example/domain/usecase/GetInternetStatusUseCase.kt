package com.example.domain.usecase


import com.example.domain.repository.NetworkStatusTracker
import kotlinx.coroutines.flow.Flow

class GetInternetStatusUseCase(
    private val tracker: NetworkStatusTracker
) {
    suspend operator fun invoke(): Flow<Boolean> {
        return tracker.observe()
    }
}