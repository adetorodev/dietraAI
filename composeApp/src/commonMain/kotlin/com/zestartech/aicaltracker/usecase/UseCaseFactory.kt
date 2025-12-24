package com.zestartech.aicaltracker.usecase

import com.zestartech.aicaltracker.domain.repository.AIRepository
import com.zestartech.aicaltracker.domain.repository.MealRepository
import com.zestartech.aicaltracker.domain.repository.NutritionRepository
import com.zestartech.aicaltracker.domain.repository.UserRepository

/**
 * Factory responsible for wiring use cases.
 * Keeps construction logic centralized.
 */
class UseCaseFactory(
    private val userRepository: UserRepository,
    private val mealRepository: MealRepository,
    private val nutritionRepository: NutritionRepository, // Not used yet
    private val aiRepository: AIRepository
) {

    /**
     * Builds all application use cases.
     */
    fun create(): AppUseCases {
        return AppUseCases(
            getCurrentUser = GetCurrentUserUseCase(userRepository),
            logMeal = LogMealUseCase(mealRepository),
            getDailyCalories = GetDailyCaloriesUseCase(mealRepository),
            analyzeFood = AnalyzeFoodUseCase(aiRepository)
        )
    }
}
