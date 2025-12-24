package com.zestartech.aicaltracker.usecase

import com.zestartech.aicaltracker.domain.repository.MealRepository


/**
 * Calculates total calories consumed for a day.
 */
class GetDailyCaloriesUseCase(
    private val mealRepository: MealRepository // Meal data source
) {

    /**
     * Returns total calories for a given day.
     */
    suspend operator fun invoke(date: String): Int {
        val meals = mealRepository.getMealsForDay(date) // Fetch meals
        return meals.sumOf { it.totalCalories() }       // Aggregate calories
    }
}
