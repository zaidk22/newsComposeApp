package com.example.newscompose.data.local

import androidx.room.Database
import androidx.room.RoomDatabase
import com.example.newscompose.data.model.CommentEntity
import com.example.newscompose.data.model.NewsArticleEntity

/**
 * Room Database for News Compose App
 */
@Database(
    entities = [NewsArticleEntity::class, CommentEntity::class],
    version = 1,
    exportSchema = false
)
abstract class NewsDatabase : RoomDatabase() {
    
    abstract fun newsArticleDao(): NewsArticleDao
    abstract fun commentDao(): CommentDao
    
    companion object {
        const val DATABASE_NAME = "news_compose_db"
    }
}
