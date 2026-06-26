package com.example.newscompose.data.model

import androidx.room.Entity
import androidx.room.ForeignKey
import androidx.room.PrimaryKey

/**
 * Comment model for user comments on news articles
 */
@Entity(
    tableName = "comments",
    foreignKeys = [
        ForeignKey(
            entity = NewsArticleEntity::class,
            parentColumns = ["url"],
            childColumns = ["articleUrl"],
            onDelete = ForeignKey.CASCADE
        )
    ]
)
data class CommentEntity(
    @PrimaryKey(autoGenerate = true)
    val id: Long = 0,
    val articleUrl: String,
    val userId: String,
    val userName: String,
    val userAvatar: String,
    val text: String,
    val timestamp: Long = System.currentTimeMillis(),
    val likes: Int = 0
)

data class Comment(
    val id: Long,
    val articleUrl: String,
    val userId: String,
    val userName: String,
    val userAvatar: String,
    val text: String,
    val timestamp: Long,
    val likes: Int = 0
)

fun CommentEntity.toDomainModel() = Comment(
    id = id,
    articleUrl = articleUrl,
    userId = userId,
    userName = userName,
    userAvatar = userAvatar,
    text = text,
    timestamp = timestamp,
    likes = likes
)

fun Comment.toEntity() = CommentEntity(
    id = id,
    articleUrl = articleUrl,
    userId = userId,
    userName = userName,
    userAvatar = userAvatar,
    text = text,
    timestamp = timestamp,
    likes = likes
)
