package com.zestartech.aicaltracker.domain

data class MealPlan(
    val id: String,                     // Meal plan ID
    val meals: List<Meal>               // Planned meals
)