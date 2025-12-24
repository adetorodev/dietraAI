package com.zestartech.aicaltracker.domain

data class NutritionProfile(
    val dailyCaloriesTarget: Int,       // Daily calorie goal
    val proteinTargetGrams: Double,      // Daily protein target
    val carbsTargetGrams: Double,        // Daily carbs target
    val fatTargetGrams: Double           // Daily fat target
)