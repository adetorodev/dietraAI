package com.zestartech.aicaltracker.domain

data class AIInferenceResult(
    val detectedFoodName: String,        // AI-detected food name
    val confidenceScore: Double,         // Confidence (0.0 - 1.0)
    val estimatedCalories: Int           // Estimated calories
)