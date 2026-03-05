package com.example.minitok.feature.feed

import androidx.compose.foundation.ExperimentalFoundationApi
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.pager.VerticalPager
import androidx.compose.foundation.pager.rememberPagerState
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Bookmark
import androidx.compose.material.icons.filled.BookmarkBorder
import androidx.compose.material.icons.filled.ChatBubbleOutline
import androidx.compose.material.icons.filled.Favorite
import androidx.compose.material.icons.filled.FavoriteBorder
import androidx.compose.material.icons.filled.Share
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.FilledTonalIconButton
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import android.net.Uri
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.minitok.core.model.VideoItem
import com.example.minitok.core.ui.VideoPlayer
import androidx.compose.runtime.remember
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.filled.Close
import androidx.compose.material.icons.filled.Send
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.BottomSheetScaffold
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.IconButton
import androidx.compose.material3.ModalBottomSheet
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.TextButton
import androidx.compose.material3.rememberModalBottomSheetState
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.window.Dialog
import androidx.compose.ui.window.DialogProperties
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.ui.draw.clip

@Composable
fun FeedScreen(
    viewModel: FeedViewModel = viewModel()
) {
    val uiState by viewModel.uiState.collectAsStateWithLifecycle()
    var showCommentsDialog by remember { mutableStateOf(false) }
    var selectedVideoId by remember { mutableStateOf<String?>(null) }

    if (showCommentsDialog && selectedVideoId != null) {
        CommentsDialog(
            videoId = selectedVideoId!!,
            onDismiss = { showCommentsDialog = false }
        )
    }

    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(MaterialTheme.colorScheme.background)
    ) {
        if (uiState.isLoading) {
            CircularProgressIndicator(modifier = Modifier.align(Alignment.Center))
            return
        }

        if (uiState.items.isEmpty()) {
            Text(
                text = "暂无内容",
                modifier = Modifier.align(Alignment.Center),
                style = MaterialTheme.typography.titleMedium
            )
            return
        }

        FeedPager(
            items = uiState.items,
            currentIndex = uiState.currentIndex,
            onPageChanged = viewModel::onPageChanged,
            onLike = viewModel::toggleLike,
            onFavorite = viewModel::toggleFavorite,
            onComment = { videoId ->
                selectedVideoId = videoId
                showCommentsDialog = true
            }
        )
    }
}

@OptIn(ExperimentalFoundationApi::class)
@Composable
private fun FeedPager(
    items: List<VideoItem>,
    currentIndex: Int,
    onPageChanged: (Int) -> Unit,
    onLike: (String) -> Unit,
    onFavorite: (String) -> Unit,
    onComment: (String) -> Unit
) {
    val pagerState = rememberPagerState(
        initialPage = currentIndex,
        pageCount = { items.size }
    )

    LaunchedEffect(pagerState.currentPage) {
        onPageChanged(pagerState.currentPage)
    }

    VerticalPager(
        state = pagerState,
        modifier = Modifier.fillMaxSize()
    ) { page ->
        val item = items[page]
        FeedPage(
            item = item,
            onLike = { onLike(item.id) },
            onFavorite = { onFavorite(item.id) },
            onComment = { onComment(item.id) }
        )
    }
}

@Composable
private fun FeedPage(
    item: VideoItem,
    onLike: () -> Unit,
    onFavorite: () -> Unit,
    onComment: () -> Unit
) {
    Surface(
        modifier = Modifier.fillMaxSize(),
        color = MaterialTheme.colorScheme.surface
    ) {
        Box(modifier = Modifier.fillMaxSize()) {
            VideoPlayer(
                videoUri = Uri.parse(item.videoUrl),
                modifier = Modifier.fillMaxSize(),
                shouldPlay = true
            )

            TopOverlay(modifier = Modifier.align(Alignment.TopCenter))

            RightActions(
                item = item,
                onLike = onLike,
                onFavorite = onFavorite,
                onComment = onComment,
                modifier = Modifier
                    .align(Alignment.CenterEnd)
                    .padding(end = 12.dp)
            )

            BottomInfo(
                item = item,
                modifier = Modifier
                    .align(Alignment.BottomStart)
                    .padding(16.dp)
            )
        }
    }
}

@Composable
private fun TopOverlay(modifier: Modifier = Modifier) {
    Row(
        modifier = modifier
            .fillMaxSize()
            .padding(top = 10.dp, start = 16.dp, end = 16.dp),
        verticalAlignment = Alignment.Top
    ) {
        Text(
            text = "MiniTok",
            style = MaterialTheme.typography.titleMedium,
            fontWeight = FontWeight.SemiBold
        )
        Spacer(modifier = Modifier.weight(1f))
        Text(
            text = "For You",
            style = MaterialTheme.typography.labelLarge,
            color = MaterialTheme.colorScheme.onSurfaceVariant
        )
    }
}

@Composable
private fun RightActions(
    item: VideoItem,
    onLike: () -> Unit,
    onFavorite: () -> Unit,
    onComment: () -> Unit,
    modifier: Modifier = Modifier
) {
    Column(
        modifier = modifier,
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.spacedBy(10.dp)
    ) {
        FilledTonalIconButton(onClick = onLike) {
            Icon(
                imageVector = if (item.isLiked) Icons.Filled.Favorite else Icons.Filled.FavoriteBorder,
                contentDescription = "Like"
            )
        }
        Text(text = formatCount(item.likeCount), style = MaterialTheme.typography.labelMedium)

        FilledTonalIconButton(onClick = onComment) {
            Icon(imageVector = Icons.Filled.ChatBubbleOutline, contentDescription = "Comment")
        }
        Text(text = formatCount(item.commentCount), style = MaterialTheme.typography.labelMedium)

        FilledTonalIconButton(onClick = onFavorite) {
            Icon(
                imageVector = if (item.isFavorited) Icons.Filled.Bookmark else Icons.Filled.BookmarkBorder,
                contentDescription = "Favorite"
            )
        }
        Text(text = formatCount(item.favoriteCount), style = MaterialTheme.typography.labelMedium)

        FilledTonalIconButton(onClick = { /* TODO 分享 */ }) {
            Icon(imageVector = Icons.Filled.Share, contentDescription = "Share")
        }
    }
}

@Composable
private fun BottomInfo(
    item: VideoItem,
    modifier: Modifier = Modifier
) {
    Column(modifier = modifier) {
        Text(
            text = "@${item.creator.name}",
            style = MaterialTheme.typography.titleSmall,
            fontWeight = FontWeight.SemiBold
        )
        Spacer(modifier = Modifier.height(6.dp))
        Text(
            text = item.title,
            style = MaterialTheme.typography.bodyMedium,
            maxLines = 2,
            overflow = TextOverflow.Ellipsis
        )
        Spacer(modifier = Modifier.height(8.dp))
        Row(verticalAlignment = Alignment.CenterVertically) {
            Text(
                text = item.tags.joinToString(separator = " · ") { "#$it" },
                style = MaterialTheme.typography.labelMedium,
                color = MaterialTheme.colorScheme.onSurfaceVariant,
                maxLines = 1,
                overflow = TextOverflow.Ellipsis
            )
            Spacer(modifier = Modifier.width(10.dp))
            HorizontalDivider(modifier = Modifier.width(24.dp))
            Spacer(modifier = Modifier.width(10.dp))
            Text(
                text = "推荐分 ${item.recommendScore}",
                style = MaterialTheme.typography.labelMedium,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )
        }
    }
}


private fun formatCount(value: Int): String {
    return when {
        value >= 10_000 -> "${value / 10_000}.${(value % 10_000) / 1000}w"
        value >= 1000 -> "${value / 1000}.${(value % 1000) / 100}k"
        else -> value.toString()
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
private fun CommentsDialog(
    videoId: String,
    onDismiss: () -> Unit
) {
    val sheetState = rememberModalBottomSheetState()
    var commentText by remember { mutableStateOf("") }
    val comments = remember {
        listOf(
            Comment("user1", "阿星同学", "这个视频讲得太好了！", "2小时前"),
            Comment("user2", "Android进阶君", "期待更多Compose教程！", "3小时前"),
            Comment("user3", "Flutter小助手", "Flutter部分也很精彩", "5小时前"),
            Comment("user4", "技术小白", "有点没听懂，能再详细点吗？", "1天前"),
            Comment("user5", "面试官", "这个项目很适合展示能力", "2天前")
        )
    }

    ModalBottomSheet(
        onDismissRequest = onDismiss,
        sheetState = sheetState,
        modifier = Modifier.fillMaxHeight(0.8f)
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(16.dp)
        ) {
            // 标题和关闭按钮
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(
                    text = "评论 (${comments.size})",
                    style = MaterialTheme.typography.titleLarge,
                    fontWeight = FontWeight.Bold
                )
                IconButton(onClick = onDismiss) {
                    Icon(Icons.Filled.Close, contentDescription = "关闭")
                }
            }

            Spacer(modifier = Modifier.height(16.dp))

            // 评论列表
            LazyColumn(
                modifier = Modifier.weight(1f),
                verticalArrangement = Arrangement.spacedBy(16.dp)
            ) {
                items(comments) { comment ->
                    CommentItem(comment = comment)
                }
            }

            Spacer(modifier = Modifier.height(16.dp))

            // 评论输入框
            Row(
                modifier = Modifier.fillMaxWidth(),
                verticalAlignment = Alignment.CenterVertically
            ) {
                OutlinedTextField(
                    value = commentText,
                    onValueChange = { commentText = it },
                    modifier = Modifier.weight(1f),
                    placeholder = { Text("写下你的评论...") },
                    singleLine = true
                )
                Spacer(modifier = Modifier.width(8.dp))
                IconButton(
                    onClick = {
                        if (commentText.isNotBlank()) {
                            // TODO: 添加评论
                            commentText = ""
                        }
                    },
                    enabled = commentText.isNotBlank()
                ) {
                    Icon(Icons.Filled.Send, contentDescription = "发送")
                }
            }
        }
    }
}

@Composable
private fun CommentItem(comment: Comment) {
    Column(
        modifier = Modifier.fillMaxWidth()
    ) {
        Row(
            verticalAlignment = Alignment.CenterVertically
        ) {
            Box(
                modifier = Modifier
                    .size(36.dp)
                    .clip(CircleShape)
                    .background(MaterialTheme.colorScheme.primaryContainer),
                contentAlignment = Alignment.Center
            ) {
                Text(
                    text = comment.username.first().toString(),
                    style = MaterialTheme.typography.labelMedium,
                    fontWeight = FontWeight.Bold,
                    color = MaterialTheme.colorScheme.onPrimaryContainer
                )
            }
            Spacer(modifier = Modifier.width(12.dp))
            Column {
                Text(
                    text = comment.username,
                    style = MaterialTheme.typography.bodyMedium,
                    fontWeight = FontWeight.SemiBold
                )
                Text(
                    text = comment.time,
                    style = MaterialTheme.typography.labelSmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
            }
        }
        Spacer(modifier = Modifier.height(8.dp))
        Text(
            text = comment.content,
            style = MaterialTheme.typography.bodyMedium
        )
    }
}

private data class Comment(
    val id: String,
    val username: String,
    val content: String,
    val time: String
)
