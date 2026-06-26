package com.example.newscompose.data.repository

import com.example.newscompose.data.local.CommentDao
import com.example.newscompose.data.local.NewsArticleDao
import com.example.newscompose.data.model.toEntity
import com.example.newscompose.data.model.toDomainModel
import com.example.newscompose.data.remote.NewsApiService
import com.example.newscompose.domain.model.CommentDomain
import com.example.newscompose.domain.model.NewsArticleDomain
import com.example.newscompose.domain.model.toDomain
import com.example.newscompose.domain.model.toData
import com.example.newscompose.domain.repository.NewsRepository
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map
import javax.inject.Inject

/**
 * Implementation of NewsRepository
 * Provides data from local database and remote API
 */
class NewsRepositoryImpl @Inject constructor(
    private val newsApiService: NewsApiService,
    private val newsArticleDao: NewsArticleDao,
    private val commentDao: CommentDao,
    private val apiKey: String
) : NewsRepository {
    
    override suspend fun getTopHeadlines(
        country: String,
        page: Int,
        pageSize: Int
    ): Result<List<NewsArticleDomain>> = try {
        val response = newsApiService.getTopHeadlines(
            country = country,
            page = page,
            pageSize = pageSize,
            apiKey = apiKey
        )
        
        if (response.status == "ok") {
            // Save to local database
            val entities = response.articles.map { it.toEntity() }
            newsArticleDao.insertArticles(entities)
            
            Result.success(entities.map { it.toDomainModel().toDomain() })
        } else {
            Result.failure(Exception("API Error: ${response.status}"))
        }
    } catch (e: Exception) {
        Result.failure(e)
    }
    
    override suspend fun searchArticles(
        query: String,
        page: Int,
        pageSize: Int,
        sortBy: String
    ): Result<List<NewsArticleDomain>> = try {
        val response = newsApiService.searchArticles(
            q = query,
            page = page,
            pageSize = pageSize,
            sortBy = sortBy,
            apiKey = apiKey
        )
        
        if (response.status == "ok") {
            val entities = response.articles.map { it.toEntity() }
            newsArticleDao.insertArticles(entities)
            Result.success(entities.map { it.toDomainModel().toDomain() })
        } else {
            Result.failure(Exception("API Error: ${response.status}"))
        }
    } catch (e: Exception) {
        Result.failure(e)
    }
    
    override fun getFavoriteArticles(): Flow<List<NewsArticleDomain>> =
        newsArticleDao.getFavoriteArticles()
            .map { entities -> entities.map { it.toDomainModel().toDomain() } }
    
    override suspend fun toggleFavorite(articleUrl: String, isFavorite: Boolean) {
        newsArticleDao.updateFavoriteStatus(articleUrl, isFavorite)
    }
    
    override suspend fun getArticleDetail(url: String): NewsArticleDomain? =
        newsArticleDao.getArticleByUrl(url)?.toDomainModel()?.toDomain()
    
    // Comments
    override fun getComments(articleUrl: String): Flow<List<CommentDomain>> =
        commentDao.getCommentsByArticle(articleUrl)
            .map { entities -> entities.map { it.toDomainModel().toDomain() } }
    
    override suspend fun addComment(comment: CommentDomain) {
        commentDao.insertComment(comment.toData().toEntity())
    }
    
    override suspend fun deleteComment(commentId: Long) {
        commentDao.deleteCommentById(commentId)
    }
    
    override suspend fun likeComment(commentId: Long) {
        commentDao.incrementLikes(commentId)
    }
    
    override suspend fun getCommentsPaginated(
        articleUrl: String,
        page: Int,
        pageSize: Int
    ): List<CommentDomain> {
        val offset = (page - 1) * pageSize
        return commentDao.getCommentsByArticlePaginated(articleUrl, pageSize, offset)
            .map { it.toDomainModel().toDomain() }
    }
}
