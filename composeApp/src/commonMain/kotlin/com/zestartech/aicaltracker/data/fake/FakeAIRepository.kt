package com.zestartech.aicaltracker.data.fake

import com.zestartech.aicaltracker.domain.AIInferenceResult
import com.zestartech.aicaltracker.domain.repository.AIRepository

/**
 * Fake AI repository for development.
 */
class FakeAIRepository : AIRepository {

    override suspend fun analyzeFood(input: String): AIInferenceResult {
        return AIInferenceResult(
            detectedFoodName = input,
            confidenceScore = 0.95,
            estimatedCalories = 250
        )
    }
}
