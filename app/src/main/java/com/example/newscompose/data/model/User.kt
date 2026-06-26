package com.example.newscompose.data.model

import kotlinx.serialization.Serializable

/**
 * User authentication model
 */
@Serializable
data class User(
    val id: String,
    val name: String,
    val email: String,
    val photoUrl: String? = null,
    val isLoggedIn: Boolean = false
)

/**
 * Authentication response model
 */
@Serializable
data class AuthResponse(
    val success: Boolean,
    val user: User?,
    val token: String? = null,
    val message: String? = null
)
