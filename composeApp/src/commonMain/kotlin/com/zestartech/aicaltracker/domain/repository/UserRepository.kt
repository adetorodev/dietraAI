package com.zestartech.aicaltracker.domain.repository

import com.zestartech.aicaltracker.domain.User


interface UserRepository {

    /**
     * Returns the currently authenticated user.
     */
    suspend fun getCurrentUser(): User?

    /**
     * Persists a user.
     */
    suspend fun saveUser(user: User)
}