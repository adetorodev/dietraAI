package com.zestartech.aicaltracker.usecase

import com.zestartech.aicaltracker.domain.User
import com.zestartech.aicaltracker.domain.repository.UserRepository


/**
 * Retrieves the currently authenticated user.
 */
class GetCurrentUserUseCase(
    private val userRepository: UserRepository // Dependency inversion
) {

    /**
     * Executes the use case.
     */
    suspend operator fun invoke(): User? {
        return userRepository.getCurrentUser() // Delegates to repository
    }

    suspend fun saveUser(user: User) {
        return userRepository.saveUser(user)
    }
}
