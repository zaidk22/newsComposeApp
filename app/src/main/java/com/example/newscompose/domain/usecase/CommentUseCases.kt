package com.example.newscompose.domain.usecase

import com.example.newscompose.domain.model.CommentDomain
import com.example.newscompose.domain.repository.NewsRepository
import javax.inject.Inject

/**
 * Use case for adding a comment
 */
class AddCommentUseCase @Inject constructor(
    private val repository: NewsRepository
) {
    suspend operator fun invoke(comment: CommentDomain) {
        repository.addComment(comment)
    }
}

/**
 * Use case for getting comments
 */
class GetCommentsUseCase @Inject constructor(
    private val repository: NewsRepository
) {
    operator fun invoke(articleUrl: String) = repository.getComments(articleUrl)
}

/**
 * Use case for getting paginated comments
 */
class GetCommentsPaginatedUseCase @Inject constructor(
    private val repository: NewsRepository
) {
    suspend operator fun invoke(
        articleUrl: String,
        page: Int,
        pageSize: Int = 10
    ): List<CommentDomain> =
        repository.getCommentsPaginated(articleUrl, page, pageSize)
}

/**
 * Use case for deleting a comment
 */
class DeleteCommentUseCase @Inject constructor(
    private val repository: NewsRepository
) {
    suspend operator fun invoke(commentId: Long) {
        repository.deleteComment(commentId)
    }
}

/**
 * Use case for liking a comment
 */
class LikeCommentUseCase @Inject constructor(
    private val repository: NewsRepository
) {
    suspend operator fun invoke(commentId: Long) {
        repository.likeComment(commentId)
    }
}
