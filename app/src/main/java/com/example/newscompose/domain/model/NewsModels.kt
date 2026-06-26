package com.example.newscompose.domain.model

/**
 * Domain model for News Article
 * This is what the UI layer uses
 */
data class NewsArticleDomain(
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

/**
 * Domain model for Comment
 */
data class CommentDomain(
    val id: Long = 0,
    val articleUrl: String,
    val userId: String,
    val userName: String,
    val userAvatar: String,
    val text: String,
    val timestamp: Long = System.currentTimeMillis(),
    val likes: Int = 0
)

/**
 * Extension functions for conversion
 */
fun com.example.newscompose.data.model.NewsArticle.toDomain() = NewsArticleDomain(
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

fun NewsArticleDomain.toData() = com.example.newscompose.data.model.NewsArticle(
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

fun com.example.newscompose.data.model.Comment.toDomain() = CommentDomain(
    id = id,
    articleUrl = articleUrl,
    userId = userId,
    userName = userName,
    userAvatar = userAvatar,
    text = text,
    timestamp = timestamp,
    likes = likes
)

fun CommentDomain.toData() = com.example.newscompose.data.model.Comment(
    id = id,
    articleUrl = articleUrl,
    userId = userId,
    userName = userName,
    userAvatar = userAvatar,
    text = text,
    timestamp = timestamp,
    likes = likes
)
