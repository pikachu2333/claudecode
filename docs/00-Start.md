# 00 - Start（如何跑起来 & 如何扩展）

## 1. 运行 Android

### 方式 A：Android Studio
- 打开仓库根目录（例如：`F:\GAME\technology\claudecode`）
- 等待 Gradle Sync 完成
- 选择运行配置 `app`，点击 Run

### 方式 B：命令行

```bash
.\gradlew.bat :app:assembleDebug
```

如果你想装到手机上（需要 adb 环境）：

```bash
.\gradlew.bat :app:installDebug
```

---

## 2. 你应该先看哪些代码

- App 入口：`app/src/main/java/com/example/minitok/MainActivity.kt`
  - 底部导航 + `NavHost`
- 推荐页（最重要）：`app/src/main/java/com/example/minitok/feature/feed/FeedScreen.kt`
  - 竖滑 Feed UI
- 推荐页状态：`app/src/main/java/com/example/minitok/feature/feed/FeedViewModel.kt`
  - `StateFlow` 驱动 UI，处理点赞/收藏/曝光加分

---

## 3. 如何扩展（最推荐的迭代顺序）

### 第一步：把“视频占位”换成真正的视频播放
- 替换 `FeedScreen.kt` 里的 `PosterPlaceholder(...)` 区域
- 目标：接入 ExoPlayer（每页一个播放器或复用一个播放器）

### 第二步：把 Fake 数据换成网络数据
- 新建 `core/network/`：Retrofit + OkHttp
- 把 `FakeFeedRepository` 替换成 `RemoteFeedRepository`

### 第三步：评论页、个人主页、搜索页做完整
- 评论：分页 + 输入框 + 提交（先本地，后接后端）
- 个人主页：作品瀑布流
- 搜索：历史记录 + 热词 + 结果页

