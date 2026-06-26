package com.example.newscompose.domain.usecase

import com.example.newscompose.domain.model.NewsArticleDomain
import com.example.newscompose.domain.repository.NewsRepository
import javax.inject.Inject

/**
 * Use case for getting top headlines
 */
class GetTopHeadlinesUseCase @Inject constructor(
    private val repository: NewsRepository
) {
    suspend operator fun invoke(
        country: String = "us",
        page: Int = 1,
        pageSize: Int = 20
    ): Result<List<NewsArticleDomain>> =
        repository.getTopHeadlines(country, page, pageSize)
}

/**
 * Use case for searching articles
 */
class SearchArticlesUseCase @Inject constructor(
    private val repository: NewsRepository
) {
    suspend operator fun invoke(
        query: String,
        page: Int = 1,
        pageSize: Int = 20,
        sortBy: String = "publishedAt"
    ): Result<List<NewsArticleDomain>> =
        repository.searchArticles(query, page, pageSize, sortBy)
}

/**
 * Use case for toggling favorite status
 */
class ToggleFavoriteUseCase @Inject constructor(
    private val repository: NewsRepository
) {
    suspend operator fun invoke(articleUrl: String, isFavorite: Boolean) {
        repository.toggleFavorite(articleUrl, isFavorite)
    }
}

/**
 * Use case for getting favorite articles
 */
class GetFavoriteArticlesUseCase @Inject constructor(
    private val repository: NewsRepository
) {
    operator fun invoke() = repository.getFavoriteArticles()
}

/**
 * Use case for getting article detail
 */
class GetArticleDetailUseCase @Inject constructor(
    private val repository: NewsRepository
) {
    suspend operator fun invoke(url: String): NewsArticleDomain? =
        repository.getArticleDetail(url)
}
