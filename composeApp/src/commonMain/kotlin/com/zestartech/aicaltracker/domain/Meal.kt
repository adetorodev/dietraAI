package com.zestartech.aicaltracker.domain

import kotlin.time.Instant

/**
 * Represents a meal consumed by the user.
 */
data class Meal(
    val id: String,                     // Meal ID
    val foodItems: List<FoodItem>,      // Foods in the meal
    val eatenAt: Instant                // Timestamp of consumption
) {

    /**
     * Calculates total calories for the meal.
     */
    fun totalCalories(): Int {
        return foodItems.sumOf { it.calories }
    }
}