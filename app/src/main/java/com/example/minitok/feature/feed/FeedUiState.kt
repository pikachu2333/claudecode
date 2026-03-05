package com.example.minitok.feature.feed

import com.example.minitok.core.model.VideoItem

data class FeedUiState(
    val isLoading: Boolean = true,
    val items: List<VideoItem> = emptyList(),
    val currentIndex: Int = 0
)

