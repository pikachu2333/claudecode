package com.example.minitok.feature.feed

import com.example.minitok.core.model.Creator
import com.example.minitok.core.model.VideoItem
import kotlinx.coroutines.delay

class FakeFeedRepository : FeedRepository {
    override suspend fun getForYouFeed(): List<VideoItem> {
        // 模拟网络延迟
        delay(350)

        val creators = listOf(
            Creator(id = "u1", name = "阿星同学"),
            Creator(id = "u2", name = "Android进阶君"),
            Creator(id = "u3", name = "Flutter小助手")
        )

        return listOf(
            VideoItem(
                id = "v1",
                title = "3 分钟理解 Compose 状态管理（State/StateFlow）",
                creator = creators[1],
                tags = listOf("Android", "Compose", "MVVM"),
                likeCount = 1280,
                commentCount = 96,
                favoriteCount = 240,
                isLiked = false,
                isFavorited = false,
                recommendScore = 72,
                videoUrl = "https://commondatastorage.googleapis.com/gtv-videos-bucket/sample/BigBuckBunny.mp4"
            ),
            VideoItem(
                id = "v2",
                title = "协程 + Flow：面试常问点一次讲清",
                creator = creators[0],
                tags = listOf("Kotlin", "Coroutine", "Flow"),
                likeCount = 860,
                commentCount = 51,
                favoriteCount = 190,
                isLiked = false,
                isFavorited = false,
                recommendScore = 68,
                videoUrl = "https://commondatastorage.googleapis.com/gtv-videos-bucket/sample/ElephantsDream.mp4"
            ),
            VideoItem(
                id = "v3",
                title = "Flutter 实习怎么写项目？我用 Dashboard 来展示数据",
                creator = creators[2],
                tags = listOf("Flutter", "Dashboard", "可视化"),
                likeCount = 540,
                commentCount = 22,
                favoriteCount = 88,
                isLiked = false,
                isFavorited = false,
                recommendScore = 65,
                videoUrl = "https://commondatastorage.googleapis.com/gtv-videos-bucket/sample/ForBiggerBlazes.mp4"
            ),
            VideoItem(
                id = "v4",
                title = "推荐系统入门：用一个打分公式模拟‘猜你喜欢’",
                creator = creators[0],
                tags = listOf("推荐", "打分", "工程化"),
                likeCount = 132,
                commentCount = 8,
                favoriteCount = 31,
                isLiked = false,
                isFavorited = false,
                recommendScore = 60,
                videoUrl = "https://commondatastorage.googleapis.com/gtv-videos-bucket/sample/ForBiggerEscapes.mp4"
            )
        )
    }
}
