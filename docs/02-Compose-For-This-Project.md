# 02 - Compose For This Project（你需要掌握的 Compose 关键点）

Compose 的核心一句话：**UI = f(state)**  
也就是：UI 是 state 的函数，state 变了，UI 自动跟着变。

---

## 1. `@Composable` 是什么

`@Composable fun FeedScreen() { ... }` 表示这是一个 UI 组件函数。

要点：
- Composable 不应该直接做复杂业务（网络/数据库）
- 复杂业务放 `ViewModel`，Composable 只负责“展示 + 转发用户操作”

---

## 2. 页面拆分：大 Composable 拆成小 Composable

推荐页现在拆成了：
- `FeedScreen`：拿 state、处理 loading/empty
- `FeedPager`：竖滑 pager
- `FeedPage`：每页 UI
- `RightActions` / `BottomInfo`：进一步拆分

这样做的好处：
- 好维护
- 好复用
- 方便未来替换“视频占位”为 ExoPlayer

---

## 3. State 是怎么进 UI 的

ViewModel：
- 用 `StateFlow` 维护 `FeedUiState`

UI：
- 用 `collectAsStateWithLifecycle()` 订阅 state
- state 更新 → Compose 自动重组（重新执行 Composable）

---

## 4. Side-effect：`LaunchedEffect`

推荐页里用它做“滑到哪一页就上报/加分”：
- `LaunchedEffect(pagerState.currentPage) { onPageChanged(...) }`

要点：
- 用 `LaunchedEffect(key)` 表示 key 变化时触发一次协程逻辑

---

## 5. 下一步要做视频播放时怎么改

把 `FeedPage` 里的 `PosterPlaceholder(...)` 替换成：
- 方案 A：ExoPlayer + `AndroidView`（最常见）
- 方案 B：Media3 + Compose 方案（后续可以升级）

关键是：
- 只替换一个区域，不要推倒整个页面
- 播放器生命周期要跟随页面可见性（滑走暂停）

