package com.example.newscompose.domain.repository

import com.example.newscompose.data.model.User
import kotlinx.coroutines.flow.Flow

/**
 * Repository interface for Authentication operations
 */
interface AuthRepository {
    
    fun getCurrentUser(): Flow<User?>
    
    suspend fun loginWithGoogle(idToken: String): Result<User>
    
    suspend fun logout(): Result<Unit>
    
    suspend fun saveUser(user: User)
    
    suspend fun isUserLoggedIn(): Boolean
}
