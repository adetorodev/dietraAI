package com.zestartech.aicaltracker.domain.repository

import com.zestartech.aicaltracker.domain.NutritionProfile

interface NutritionRepository {

    /**
     * Returns the user's nutrition profile.
     */
    suspend fun getNutritionProfile(): NutritionProfile?
}