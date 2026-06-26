package com.example.newscompose.data.repository

import androidx.datastore.core.DataStore
import androidx.datastore.preferences.core.Preferences
import androidx.datastore.preferences.core.edit
import androidx.datastore.preferences.core.stringPreferencesKey
import com.example.newscompose.data.model.User
import com.example.newscompose.domain.repository.AuthRepository
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.flow.map
import kotlinx.serialization.json.Json
import javax.inject.Inject

/**
 * Implementation of AuthRepository
 * Handles user authentication and storage
 */
class AuthRepositoryImpl @Inject constructor(
    private val dataStore: DataStore<Preferences>
) : AuthRepository {
    
    companion object {
        private val USER_KEY = stringPreferencesKey("user")
        private val LOGIN_TOKEN_KEY = stringPreferencesKey("login_token")
    }
    
    override fun getCurrentUser(): Flow<User?> = dataStore.data.map { preferences ->
        preferences[USER_KEY]?.let { userJson ->
            try {
                Json.decodeFromString<User>(userJson)
            } catch (e: Exception) {
                null
            }
        }
    }
    
    override suspend fun loginWithGoogle(idToken: String): Result<User> = try {
        // In a real app, you would verify the idToken with your backend
        // For now, we'll create a mock user
        val user = User(
            id = System.currentTimeMillis().toString(),
            name = "Google User",
            email = "user@gmail.com",
            photoUrl = null,
            isLoggedIn = true
        )
        
        // Save to DataStore
        dataStore.edit { preferences ->
            preferences[USER_KEY] = Json.encodeToString(User.serializer(), user)
            preferences[LOGIN_TOKEN_KEY] = idToken
        }
        
        Result.success(user)
    } catch (e: Exception) {
        Result.failure(e)
    }
    
    override suspend fun logout(): Result<Unit> = try {
        dataStore.edit { preferences ->
            preferences.remove(USER_KEY)
            preferences.remove(LOGIN_TOKEN_KEY)
        }
        Result.success(Unit)
    } catch (e: Exception) {
        Result.failure(e)
    }
    
    override suspend fun saveUser(user: User) {
        dataStore.edit { preferences ->
            preferences[USER_KEY] = Json.encodeToString(User.serializer(), user)
        }
    }
    
    override suspend fun isUserLoggedIn(): Boolean {
        return dataStore.data.map { preferences ->
            preferences[USER_KEY] != null
        }.first()
    }
}
