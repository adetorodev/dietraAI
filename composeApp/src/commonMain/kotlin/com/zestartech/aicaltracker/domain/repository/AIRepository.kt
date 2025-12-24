package com.zestartech.aicaltracker.domain.repository

import com.zestartech.aicaltracker.domain.AIInferenceResult

interface AIRepository {

    /**
     * Performs AI inference on food input.
     */
    suspend fun analyzeFood(input: String): AIInferenceResult
}