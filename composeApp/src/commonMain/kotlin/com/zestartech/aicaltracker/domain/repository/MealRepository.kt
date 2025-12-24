package com.zestartech.aicaltracker.domain.repository

import com.zestartech.aicaltracker.domain.Meal

interface MealRepository {

    /**
     * Saves a meal entry.
     */
    suspend fun saveMeal(meal: Meal)

    /**
     * Returns all meals for a given day (ISO date string).
     */
    suspend fun getMealsForDay(date: String): List<Meal>
}