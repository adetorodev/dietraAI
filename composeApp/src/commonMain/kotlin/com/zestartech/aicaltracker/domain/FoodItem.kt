package com.zestartech.aicaltracker.domain

data class FoodItem(
    val id: String,                     // Food ID
    val name: String,                   // Food name
    val calories: Int,                  // Calories per serving
    val proteinGrams: Double,           // Protein amount
    val carbsGrams: Double,             // Carbohydrates amount
    val fatGrams: Double                // Fat amount
)