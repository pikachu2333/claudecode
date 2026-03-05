package com.example.minitok.feature.feed

import com.example.minitok.core.model.VideoItem

interface FeedRepository {
    suspend fun getForYouFeed(): List<VideoItem>
}

