package com.example.newscompose.data.remote

import com.example.newscompose.data.model.NewsArticleResponse
import retrofit2.http.GET
import retrofit2.http.Query

/**
 * Retrofit API Service for News API
 * Base URL: https://newsapi.org/v2/
 * Documentation: https://newsapi.org/
 */
interface NewsApiService {
    
    /**
     * Get top headlines
     * @param country Country code (e.g., "us", "in", "gb")
     * @param page Page number for pagination
     * @param pageSize Number of articles per page
     * @param apiKey API key from NewsAPI
     */
    @GET("top-headlines")
    suspend fun getTopHeadlines(
        @Query("country") country: String = "us",
        @Query("page") page: Int = 1,
        @Query("pageSize") pageSize: Int = 20,
        @Query("apiKey") apiKey: String
    ): NewsArticleResponse
    
    /**
     * Search for articles
     * @param q Search query
     * @param page Page number for pagination
     * @param pageSize Number of articles per page
     * @param sortBy Sorting option (publishedAt, relevancy, popularity)
     * @param apiKey API key from NewsAPI
     */
    @GET("everything")
    suspend fun searchArticles(
        @Query("q") q: String,
        @Query("page") page: Int = 1,
        @Query("pageSize") pageSize: Int = 20,
        @Query("sortBy") sortBy: String = "publishedAt",
        @Query("apiKey") apiKey: String
    ): NewsArticleResponse
    
    /**
     * Get articles by category
     * @param category Category name
     * @param country Country code
     * @param page Page number for pagination
     * @param pageSize Number of articles per page
     * @param apiKey API key from NewsAPI
     */
    @GET("top-headlines")
    suspend fun getArticlesByCategory(
        @Query("category") category: String,
        @Query("country") country: String = "us",
        @Query("page") page: Int = 1,
        @Query("pageSize") pageSize: Int = 20,
        @Query("apiKey") apiKey: String
    ): NewsArticleResponse
}
