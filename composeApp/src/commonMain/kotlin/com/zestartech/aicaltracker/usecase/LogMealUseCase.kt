package com.zestartech.aicaltracker.usecase

import com.zestartech.aicaltracker.domain.Meal
import com.zestartech.aicaltracker.domain.repository.MealRepository

/**
 * Logs a meal consumed by the user.
 */
class LogMealUseCase(
    private val mealRepository: MealRepository // Injected dependency
) {

    /**
     * Saves a meal entry.
     */
    suspend operator fun invoke(meal: Meal) {
        mealRepository.saveMeal(meal) // Persist meal
    }
}
