package com.zestartech.aicaltracker.usecase

import com.zestartech.aicaltracker.domain.AIInferenceResult
import com.zestartech.aicaltracker.domain.repository.AIRepository

/**
 * Analyzes food input using AI.
 */
class AnalyzeFoodUseCase(
    private val aiRepository: AIRepository // AI abstraction
) {

    /**
     * Performs AI-based food analysis.
     */
    suspend operator fun invoke(input: String): AIInferenceResult {
        return aiRepository.analyzeFood(input) // Delegates inference
    }
}
