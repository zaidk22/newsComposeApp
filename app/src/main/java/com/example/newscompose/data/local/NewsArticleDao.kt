package com.example.newscompose.data.local

import androidx.room.Dao
import androidx.room.Delete
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import androidx.room.Update
import com.example.newscompose.data.model.NewsArticleEntity
import kotlinx.coroutines.flow.Flow

/**
 * Data Access Object for News Articles
 */
@Dao
interface NewsArticleDao {
    
    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertArticle(article: NewsArticleEntity)
    
    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertArticles(articles: List<NewsArticleEntity>)
    
    @Update
    suspend fun updateArticle(article: NewsArticleEntity)
    
    @Delete
    suspend fun deleteArticle(article: NewsArticleEntity)
    
    @Query("SELECT * FROM news_articles WHERE isFavorite = 1 ORDER BY addedAt DESC")
    fun getFavoriteArticles(): Flow<List<NewsArticleEntity>>
    
    @Query("SELECT * FROM news_articles ORDER BY publishedAt DESC LIMIT :limit OFFSET :offset")
    suspend fun getArticles(limit: Int, offset: Int): List<NewsArticleEntity>
    
    @Query("SELECT * FROM news_articles WHERE url = :url")
    suspend fun getArticleByUrl(url: String): NewsArticleEntity?
    
    @Query("SELECT * FROM news_articles WHERE isFavorite = 1")
    suspend fun getAllFavorites(): List<NewsArticleEntity>
    
    @Query("UPDATE news_articles SET isFavorite = :isFavorite WHERE url = :url")
    suspend fun updateFavoriteStatus(url: String, isFavorite: Boolean)
    
    @Query("DELETE FROM news_articles WHERE addedAt < :cutoffTime AND isFavorite = 0")
    suspend fun deleteOldArticles(cutoffTime: Long)
    
    @Query("SELECT COUNT(*) FROM news_articles")
    suspend fun getArticleCount(): Int
}
