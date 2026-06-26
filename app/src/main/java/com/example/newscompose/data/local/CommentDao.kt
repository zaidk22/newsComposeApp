package com.example.newscompose.data.local

import androidx.room.Dao
import androidx.room.Delete
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import androidx.room.Update
import com.example.newscompose.data.model.CommentEntity
import kotlinx.coroutines.flow.Flow

/**
 * Data Access Object for Comments
 */
@Dao
interface CommentDao {
    
    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertComment(comment: CommentEntity)
    
    @Update
    suspend fun updateComment(comment: CommentEntity)
    
    @Delete
    suspend fun deleteComment(comment: CommentEntity)
    
    @Query("SELECT * FROM comments WHERE articleUrl = :articleUrl ORDER BY timestamp DESC")
    fun getCommentsByArticle(articleUrl: String): Flow<List<CommentEntity>>
    
    @Query("SELECT * FROM comments WHERE articleUrl = :articleUrl ORDER BY timestamp DESC LIMIT :limit OFFSET :offset")
    suspend fun getCommentsByArticlePaginated(
        articleUrl: String,
        limit: Int,
        offset: Int
    ): List<CommentEntity>
    
    @Query("SELECT COUNT(*) FROM comments WHERE articleUrl = :articleUrl")
    suspend fun getCommentCount(articleUrl: String): Int
    
    @Query("DELETE FROM comments WHERE id = :commentId")
    suspend fun deleteCommentById(commentId: Long)
    
    @Query("UPDATE comments SET likes = likes + 1 WHERE id = :commentId")
    suspend fun incrementLikes(commentId: Long)
}
