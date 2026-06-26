package com.example.newscompose.domain.repository

import kotlinx.coroutines.flow.Flow

interface UserSettingsRepository {
    fun isDarkMode(): Flow<Boolean>
    suspend fun setDarkMode(isDark: Boolean)
    
    fun getLanguage(): Flow<String>
    suspend fun setLanguage(languageCode: String)
}
