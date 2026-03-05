package com.example.minitok.feature.feed

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.minitok.core.model.VideoItem
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

class FeedViewModel(
    private val repository: FeedRepository = FakeFeedRepository()
) : ViewModel() {

    private val _uiState = MutableStateFlow(FeedUiState())
    val uiState: StateFlow<FeedUiState> = _uiState

    init {
        viewModelScope.launch {
            val items = repository.getForYouFeed()
            _uiState.update { it.copy(isLoading = false, items = items, currentIndex = 0) }
        }
    }

    fun onPageChanged(index: Int) {
        _uiState.update { it.copy(currentIndex = index) }

        // 一个非常简化的“曝光加分”逻辑：每滑到一条视频，推荐分 + 1
        val current = _uiState.value.items.getOrNull(index) ?: return
        bumpRecommendScore(current.id, delta = 1)
    }

    fun toggleLike(videoId: String) {
        _uiState.update { state ->
            state.copy(items = state.items.map { item ->
                if (item.id != videoId) item else {
                    val nowLiked = !item.isLiked
                    item.copy(
                        isLiked = nowLiked,
                        likeCount = (item.likeCount + if (nowLiked) 1 else -1).coerceAtLeast(0),
                        recommendScore = (item.recommendScore + if (nowLiked) 3 else -2).coerceAtLeast(0)
                    )
                }
            })
        }
    }

    fun toggleFavorite(videoId: String) {
        _uiState.update { state ->
            state.copy(items = state.items.map { item ->
                if (item.id != videoId) item else {
                    val nowFav = !item.isFavorited
                    item.copy(
                        isFavorited = nowFav,
                        favoriteCount = (item.favoriteCount + if (nowFav) 1 else -1).coerceAtLeast(0),
                        recommendScore = (item.recommendScore + if (nowFav) 2 else -1).coerceAtLeast(0)
                    )
                }
            })
        }
    }

    private fun bumpRecommendScore(videoId: String, delta: Int) {
        _uiState.update { state ->
            state.copy(items = state.items.map { item ->
                if (item.id != videoId) item else item.copy(
                    recommendScore = (item.recommendScore + delta).coerceAtLeast(0)
                )
            })
        }
    }
}

