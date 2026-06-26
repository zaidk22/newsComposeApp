package com.example.newscompose.presentation.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.newscompose.domain.model.NewsArticleDomain
import com.example.newscompose.domain.usecase.GetFavoriteArticlesUseCase
import com.example.newscompose.domain.usecase.ToggleFavoriteUseCase
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import javax.inject.Inject

/**
 * ViewModel for Favorites Screen
 */
data class FavoritesUiState(
    val articles: List<NewsArticleDomain> = emptyList(),
    val isLoading: Boolean = false,
    val isEmpty: Boolean = true
)

@HiltViewModel
class FavoritesViewModel @Inject constructor(
    private val getFavoriteArticlesUseCase: GetFavoriteArticlesUseCase,
    private val toggleFavoriteUseCase: ToggleFavoriteUseCase
) : ViewModel() {
    
    private val _uiState = MutableStateFlow(FavoritesUiState())
    val uiState: StateFlow<FavoritesUiState> = _uiState.asStateFlow()
    
    init {
        loadFavorites()
    }
    
    private fun loadFavorites() {
        viewModelScope.launch {
            _uiState.update { it.copy(isLoading = true) }
            
            getFavoriteArticlesUseCase().collect { articles ->
                _uiState.update {
                    it.copy(
                        articles = articles,
                        isLoading = false,
                        isEmpty = articles.isEmpty()
                    )
                }
            }
        }
    }
    
    fun removeFavorite(article: NewsArticleDomain) {
        viewModelScope.launch {
            toggleFavoriteUseCase(article.url, false)
        }
    }
}
