package com.example.newscompose.presentation.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import androidx.media3.common.MediaItem
import androidx.media3.exoplayer.ExoPlayer
import com.example.newscompose.domain.model.CommentDomain
import com.example.newscompose.domain.model.NewsArticleDomain
import com.example.newscompose.domain.usecase.GetArticleDetailUseCase
import com.example.newscompose.domain.usecase.GetCommentsUseCase
import com.example.newscompose.domain.usecase.AddCommentUseCase
import com.example.newscompose.domain.usecase.DeleteCommentUseCase
import com.example.newscompose.domain.usecase.LikeCommentUseCase
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import javax.inject.Inject

/**
 * ViewModel for News Detail Screen
 */
data class NewsDetailUiState(
    val article: NewsArticleDomain? = null,
    val comments: List<CommentDomain> = emptyList(),
    val isLoading: Boolean = false,
    val error: String? = null,
    val isMusicPlaying: Boolean = false,
    val commentText: String = ""
)

@HiltViewModel
class NewsDetailViewModel @Inject constructor(
    private val getArticleDetailUseCase: GetArticleDetailUseCase,
    private val getCommentsUseCase: GetCommentsUseCase,
    private val addCommentUseCase: AddCommentUseCase,
    private val deleteCommentUseCase: DeleteCommentUseCase,
    private val likeCommentUseCase: LikeCommentUseCase,
    private val exoPlayer: ExoPlayer
) : ViewModel() {
    
    private val _uiState = MutableStateFlow(NewsDetailUiState())
    val uiState: StateFlow<NewsDetailUiState> = _uiState.asStateFlow()
    
    fun loadArticleDetail(url: String) {
        viewModelScope.launch {
            _uiState.update { it.copy(isLoading = true, error = null) }
            
            try {
                val article = getArticleDetailUseCase(url)
                
                if (article != null) {
                    _uiState.update { it.copy(article = article, isLoading = false) }
                    loadComments(url)
                } else {
                    _uiState.update {
                        it.copy(
                            isLoading = false,
                            error = "Article not found"
                        )
                    }
                }
            } catch (e: Exception) {
                _uiState.update {
                    it.copy(
                        isLoading = false,
                        error = e.message ?: "Failed to load article"
                    )
                }
            }
        }
    }
    
    fun loadComments(articleUrl: String) {
        viewModelScope.launch {
            getCommentsUseCase(articleUrl).collect { comments ->
                _uiState.update { it.copy(comments = comments) }
            }
        }
    }
    
    fun updateCommentText(text: String) {
        _uiState.update { it.copy(commentText = text) }
    }
    
    fun addComment(currentUserId: String, userName: String, userAvatar: String) {
        viewModelScope.launch {
            val article = _uiState.value.article
            val commentText = _uiState.value.commentText
            
            if (article != null && commentText.isNotEmpty()) {
                val comment = CommentDomain(
                    articleUrl = article.url,
                    userId = currentUserId,
                    userName = userName,
                    userAvatar = userAvatar,
                    text = commentText
                )
                
                try {
                    addCommentUseCase(comment)
                    _uiState.update { it.copy(commentText = "") }
                } catch (e: Exception) {
                    _uiState.update { it.copy(error = "Failed to add comment") }
                }
            }
        }
    }
    
    fun deleteComment(commentId: Long) {
        viewModelScope.launch {
            try {
                deleteCommentUseCase(commentId)
            } catch (e: Exception) {
                _uiState.update { it.copy(error = "Failed to delete comment") }
            }
        }
    }
    
    fun likeComment(commentId: Long) {
        viewModelScope.launch {
            try {
                likeCommentUseCase(commentId)
            } catch (e: Exception) {
                _uiState.update { it.copy(error = "Failed to like comment") }
            }
        }
    }
    
    fun toggleMusicPlayback() {
        if (_uiState.value.isMusicPlaying) {
            exoPlayer.pause()
        } else {
            // Play a default relaxing track or the first radio station for background
            if (exoPlayer.mediaItemCount == 0) {
                val mediaItem = MediaItem.fromUri("https://jazz.streamr.ru/jazz-64.mp3")
                exoPlayer.setMediaItem(mediaItem)
                exoPlayer.prepare()
            }
            exoPlayer.play()
        }
        _uiState.update { it.copy(isMusicPlaying = !it.isMusicPlaying) }
    }
    
    fun clearError() {
        _uiState.update { it.copy(error = null) }
    }
}
