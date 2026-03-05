package com.example.minitok.core.model

data class Creator(
    val id: String,
    val name: String
)

data class VideoItem(
    val id: String,
    val title: String,
    val creator: Creator,
    val tags: List<String>,
    val likeCount: Int,
    val commentCount: Int,
    val favoriteCount: Int,
    val isLiked: Boolean,
    val isFavorited: Boolean,
    val recommendScore: Int,
    val videoUrl: String
)
