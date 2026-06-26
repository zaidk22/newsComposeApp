package com.example.newscompose.data.model

import androidx.room.Entity
import androidx.room.PrimaryKey
import kotlinx.serialization.Serializable

/**
 * NewsArticle data model for API response
 * Represents a news article from NewsAPI
 */
@Serializable
data class NewsArticleResponse(
    val status: String,
    val totalResults: Int,
    val articles: List<NewsArticleDto>
)

/**
 * Data Transfer Object for News Article from API
 */
@Serializable
data class NewsArticleDto(
    val source: SourceDto,
    val author: String?,
    val title: String,
    val description: String?,
    val url: String,
    val urlToImage: String?,
    val publishedAt: String,
    val content: String?
) {
    fun toEntity() = NewsArticleEntity(
        source = source.name,
        author = author ?: "",
        title = title,
        description = description ?: "",
        url = url,
        urlToImage = urlToImage ?: "",
        publishedAt = publishedAt,
        content = content ?: "",
        isFavorite = false
    )
}

@Serializable
data class SourceDto(
    val id: String?,
    val name: String
)

/**
 * Room Database Entity for News Article
 */
@Entity(tableName = "news_articles")
data class NewsArticleEntity(
    @PrimaryKey
    val url: String,
    val source: String,
    val author: String,
    val title: String,
    val description: String,
    val urlToImage: String,
    val publishedAt: String,
    val content: String,
    val isFavorite: Boolean = false,
    val addedAt: Long = System.currentTimeMillis()
)

// Domain model
data class NewsArticle(
    val url: String,
    val source: String,
    val author: String,
    val title: String,
    val description: String,
    val urlToImage: String,
    val publishedAt: String,
    val content: String,
    val isFavorite: Boolean = false
)

// Extension functions for conversion
fun NewsArticleEntity.toDomainModel() = NewsArticle(
    url = url,
    source = source,
    author = author,
    title = title,
    description = description,
    urlToImage = urlToImage,
    publishedAt = publishedAt,
    content = content,
    isFavorite = isFavorite
)

fun NewsArticle.toEntity() = NewsArticleEntity(
    url = url,
    source = source,
    author = author,
    title = title,
    description = description,
    urlToImage = urlToImage,
    publishedAt = publishedAt,
    content = content,
    isFavorite = isFavorite
)
