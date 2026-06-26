package com.example.newscompose.domain.usecase

import com.example.newscompose.data.model.User
import com.example.newscompose.domain.repository.AuthRepository
import javax.inject.Inject

/**
 * Use case for Google login
 */
class LoginWithGoogleUseCase @Inject constructor(
    private val repository: AuthRepository
) {
    suspend operator fun invoke(idToken: String): Result<User> =
        repository.loginWithGoogle(idToken)
}

/**
 * Use case for logout
 */
class LogoutUseCase @Inject constructor(
    private val repository: AuthRepository
) {
    suspend operator fun invoke(): Result<Unit> = repository.logout()
}

/**
 * Use case for getting current user
 */
class GetCurrentUserUseCase @Inject constructor(
    private val repository: AuthRepository
) {
    operator fun invoke() = repository.getCurrentUser()
}

/**
 * Use case for checking if user is logged in
 */
class IsUserLoggedInUseCase @Inject constructor(
    private val repository: AuthRepository
) {
    suspend operator fun invoke(): Boolean = repository.isUserLoggedIn()
}

/**
 * Use case for saving user
 */
class SaveUserUseCase @Inject constructor(
    private val repository: AuthRepository
) {
    suspend operator fun invoke(user: User) {
        repository.saveUser(user)
    }
}
