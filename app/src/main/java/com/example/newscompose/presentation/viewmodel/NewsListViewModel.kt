package com.example.newscompose.presentation.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.newscompose.domain.model.NewsArticleDomain
import com.example.newscompose.domain.usecase.GetTopHeadlinesUseCase
import com.example.newscompose.domain.usecase.SearchArticlesUseCase
import com.example.newscompose.domain.usecase.GetFavoriteArticlesUseCase
import com.example.newscompose.domain.usecase.ToggleFavoriteUseCase
import com.example.newscompose.domain.usecase.GetLanguageUseCase
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import javax.inject.Inject

/**
 * ViewModel for News List Screen
 * Manages loading, displaying, and pagination of news articles
 */
data class NewsListUiState(
    val articles: List<NewsArticleDomain> = emptyList(),
    val isLoading: Boolean = false,
    val error: String? = null,
    val currentPage: Int = 1,
    val hasMorePages: Boolean = true,
    val selectedCategory: String = "general"
)

@HiltViewModel
class NewsListViewModel @Inject constructor(
    private val getTopHeadlinesUseCase: GetTopHeadlinesUseCase,
    private val searchArticlesUseCase: SearchArticlesUseCase,
    private val toggleFavoriteUseCase: ToggleFavoriteUseCase,
    private val getFavoriteArticlesUseCase: GetFavoriteArticlesUseCase,
    private val getLanguageUseCase: GetLanguageUseCase
) : ViewModel() {
    
    private val _uiState = MutableStateFlow(NewsListUiState())
    val uiState: StateFlow<NewsListUiState> = _uiState.asStateFlow()

    private var currentLanguage = "us"
    
    init {
        observeLanguage()
    }

    private fun observeLanguage() {
        viewModelScope.launch {
            getLanguageUseCase().collect { language ->
                currentLanguage = language
                refreshArticles()
            }
        }
    }
    
    fun loadTopHeadlines(country: String? = null, page: Int = 1) {
        val targetCountry = country ?: currentLanguage
        viewModelScope.launch {
            _uiState.update { it.copy(isLoading = true, error = null) }
            
            val result = getTopHeadlinesUseCase(targetCountry, page)
            
            result.onSuccess { articles ->
                _uiState.update {
                    it.copy(
                        articles = if (page == 1) articles else it.articles + articles,
                        isLoading = false,
                        hasMorePages = articles.isNotEmpty(),
                        currentPage = page
                    )
                }
            }.onFailure { error ->
                _uiState.update {
                    it.copy(
                        isLoading = false,
                        error = error.message ?: "Unknown error occurred"
                    )
                }
            }
        }
    }
    
    fun searchArticles(query: String, page: Int = 1) {
        if (query.isEmpty()) {
            loadTopHeadlines(page = page)
            return
        }
        
        viewModelScope.launch {
            _uiState.update { it.copy(isLoading = true, error = null) }
            
            val result = searchArticlesUseCase(query, page)
            
            result.onSuccess { articles ->
                _uiState.update {
                    it.copy(
                        articles = if (page == 1) articles else it.articles + articles,
                        isLoading = false,
                        hasMorePages = articles.isNotEmpty(),
                        currentPage = page
                    )
                }
            }.onFailure { error ->
                _uiState.update {
                    it.copy(
                        isLoading = false,
                        error = error.message ?: "Search failed"
                    )
                }
            }
        }
    }
    
    fun toggleFavorite(article: NewsArticleDomain) {
        viewModelScope.launch {
            toggleFavoriteUseCase(article.url, !article.isFavorite)
            
            // Update the UI state
            _uiState.update { state ->
                state.copy(
                    articles = state.articles.map { a ->
                        if (a.url == article.url) a.copy(isFavorite = !a.isFavorite) else a
                    }
                )
            }
        }
    }
    
    fun loadNextPage(query: String? = null) {
        val nextPage = _uiState.value.currentPage + 1
        if (query.isNullOrEmpty()) {
            loadTopHeadlines(page = nextPage)
        } else {
            searchArticles(query, page = nextPage)
        }
    }
    
    fun clearError() {
        _uiState.update { it.copy(error = null) }
    }
    
    fun refreshArticles() {
        _uiState.update { it.copy(currentPage = 1, articles = emptyList()) }
        loadTopHeadlines()
    }
}
