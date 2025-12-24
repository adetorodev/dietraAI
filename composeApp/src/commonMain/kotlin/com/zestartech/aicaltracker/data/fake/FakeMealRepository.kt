package com.zestartech.aicaltracker.data.fake

import com.zestartech.aicaltracker.domain.Meal
import com.zestartech.aicaltracker.domain.repository.MealRepository

/**
 * In-memory fake implementation of MealRepository.
 * Used for testing and early UI development.
 */
class FakeMealRepository : MealRepository {

    private val meals = mutableListOf<Meal>() // Internal storage

    override suspend fun saveMeal(meal: Meal) {
        meals.add(meal) // Store meal
    }

    override suspend fun getMealsForDay(date: String): List<Meal> {
        return meals // No filtering yet (intentionally simple)
    }
}
