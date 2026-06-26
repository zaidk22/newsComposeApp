package com.example.newscompose.domain.repository

import com.example.newscompose.domain.model.NewsArticleDomain
import com.example.newscompose.domain.model.CommentDomain
import kotlinx.coroutines.flow.Flow

/**
 * Repository interface for News operations
 * This is part of the Domain layer - defines business logic contracts
 */
interface NewsRepository {
    
    // News articles
    suspend fun getTopHeadlines(
        country: String = "us",
        page: Int = 1,
        pageSize: Int = 20
    ): Result<List<NewsArticleDomain>>
    
    suspend fun searchArticles(
        query: String,
        page: Int = 1,
        pageSize: Int = 20,
        sortBy: String = "publishedAt"
    ): Result<List<NewsArticleDomain>>
    
    fun getFavoriteArticles(): Flow<List<NewsArticleDomain>>
    
    suspend fun toggleFavorite(articleUrl: String, isFavorite: Boolean)
    
    suspend fun getArticleDetail(url: String): NewsArticleDomain?
    
    // Comments
    fun getComments(articleUrl: String): Flow<List<CommentDomain>>
    
    suspend fun addComment(comment: CommentDomain)
    
    suspend fun deleteComment(commentId: Long)
    
    suspend fun likeComment(commentId: Long)
    
    suspend fun getCommentsPaginated(
        articleUrl: String,
        page: Int,
        pageSize: Int = 10
    ): List<CommentDomain>
}
