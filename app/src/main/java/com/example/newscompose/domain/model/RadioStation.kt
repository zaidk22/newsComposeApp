package com.example.newscompose.domain.model

data class RadioStation(
    val id: String,
    val name: String,
    val streamUrl: String,
    val imageUrl: String,
    val description: String = ""
)
