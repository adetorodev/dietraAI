package com.zestartech.aicaltracker.usecase

/**
 * Aggregates all use cases.
 * This is the single entry point for UI layers.
 */
data class AppUseCases(
    val getCurrentUser: GetCurrentUserUseCase,
    val logMeal: LogMealUseCase,
    val getDailyCalories: GetDailyCaloriesUseCase,
    val analyzeFood: AnalyzeFoodUseCase
)
