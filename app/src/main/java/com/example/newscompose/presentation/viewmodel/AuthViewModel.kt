package com.example.newscompose.presentation.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.newscompose.data.model.User
import com.example.newscompose.domain.usecase.LoginWithGoogleUseCase
import com.example.newscompose.domain.usecase.LogoutUseCase
import com.example.newscompose.domain.usecase.GetCurrentUserUseCase
import com.example.newscompose.domain.usecase.GetDarkModeUseCase
import com.example.newscompose.domain.usecase.SetDarkModeUseCase
import com.example.newscompose.domain.usecase.GetLanguageUseCase
import com.example.newscompose.domain.usecase.SetLanguageUseCase
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import javax.inject.Inject

/**
 * ViewModel for Authentication
 */
data class AuthUiState(
    val user: User? = null,
    val isLoading: Boolean = false,
    val error: String? = null,
    val isLoggedIn: Boolean = false,
    val isDarkMode: Boolean = false,
    val language: String = "us"
)

@HiltViewModel
class AuthViewModel @Inject constructor(
    private val loginWithGoogleUseCase: LoginWithGoogleUseCase,
    private val logoutUseCase: LogoutUseCase,
    private val getCurrentUserUseCase: GetCurrentUserUseCase,
    private val getDarkModeUseCase: GetDarkModeUseCase,
    private val setDarkModeUseCase: SetDarkModeUseCase,
    private val getLanguageUseCase: GetLanguageUseCase,
    private val setLanguageUseCase: SetLanguageUseCase
) : ViewModel() {
    
    private val _uiState = MutableStateFlow(AuthUiState())
    val uiState: StateFlow<AuthUiState> = _uiState.asStateFlow()
    
    init {
        loadCurrentUser()
        observeSettings()
    }

    private fun observeSettings() {
        viewModelScope.launch {
            getDarkModeUseCase().collect { isDark ->
                _uiState.update { it.copy(isDarkMode = isDark) }
            }
        }
        viewModelScope.launch {
            getLanguageUseCase().collect { language ->
                _uiState.update { it.copy(language = language) }
            }
        }
    }

    fun toggleDarkMode(isDark: Boolean) {
        viewModelScope.launch {
            setDarkModeUseCase(isDark)
        }
    }

    fun updateLanguage(languageCode: String) {
        viewModelScope.launch {
            setLanguageUseCase(languageCode)
        }
    }
    
    private fun loadCurrentUser() {
        viewModelScope.launch {
            getCurrentUserUseCase().collect { user ->
                _uiState.update {
                    it.copy(
                        user = user,
                        isLoggedIn = user != null
                    )
                }
            }
        }
    }
    
    fun loginWithGoogle(idToken: String) {
        viewModelScope.launch {
            _uiState.update { it.copy(isLoading = true, error = null) }
            
            val result = loginWithGoogleUseCase(idToken)
            
            result.onSuccess { user ->
                _uiState.update {
                    it.copy(
                        user = user,
                        isLoading = false,
                        isLoggedIn = true
                    )
                }
            }.onFailure { error ->
                _uiState.update {
                    it.copy(
                        isLoading = false,
                        error = error.message ?: "Login failed"
                    )
                }
            }
        }
    }
    
    fun logout() {
        viewModelScope.launch {
            _uiState.update { it.copy(isLoading = true, error = null) }
            
            val result = logoutUseCase()
            
            result.onSuccess {
                _uiState.update {
                    it.copy(
                        user = null,
                        isLoading = false,
                        isLoggedIn = false
                    )
                }
            }.onFailure { error ->
                _uiState.update {
                    it.copy(
                        isLoading = false,
                        error = error.message ?: "Logout failed"
                    )
                }
            }
        }
    }
    
    fun clearError() {
        _uiState.update { it.copy(error = null) }
    }
}
