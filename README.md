# MiniTok（字节 Android 实习项目展示用）

这是一个面向「短视频 Feed / 推荐流」场景的练手项目，目标是让你在面试中可以系统地展示：

- **Android 工程能力**：Kotlin、Compose、MVVM、协程/Flow、模块化思路
- **业务理解**：推荐流、互动（赞/藏/评）与简单推荐打分逻辑
- **Flutter 基础能力**：仓库内包含一个可运行的 Flutter 子项目（数据看板）

---

## 快速开始（Android）

- **Android Studio**：直接打开仓库根目录 `F:\GAME\technology\claudecode`，等待 Gradle Sync 完成后运行 `app`
- **命令行**：

```bash
.\gradlew.bat :app:assembleDebug
```

---

## 你现在已经有什么（高优先级展示点）

- **推荐页（Feed）**：竖滑全屏（`VerticalPager`）+ 赞/藏/评论入口 + “推荐分”随行为变化
- **工程骨架**：底部导航 + 三个页面（推荐/搜索/我的）

推荐页代码入口：
- `app/src/main/java/com/example/minitok/feature/feed/FeedScreen.kt`
- `app/src/main/java/com/example/minitok/feature/feed/FeedViewModel.kt`

---

## Flutter 子项目（用于展示 Flutter 能力）

Flutter 子项目目录：`flutter_dashboard/`

运行方式（在该目录下）：

```bash
flutter run
```

更多说明见：`docs/04-Flutter.md`

> 注意：如果你在 Android 内打开 Flutter 页面出现“打开即闪退”，优先检查模拟器 ABI。请使用 **x86_64** 模拟器或 **arm64** 真机（详见 `docs/04-Flutter.md`）。

---

## 文档（建议按顺序读）

- `docs/00-Start.md`：如何运行、如何扩展页面
- `docs/01-Kotlin-For-This-Project.md`：面向本项目的 Kotlin 速成（重点：读得懂、改得动）
- `docs/02-Compose-For-This-Project.md`：Compose 状态、Composable 拆分、页面组织
- `docs/03-Feed-Design.md`：推荐页实现、推荐分逻辑、下一步如何接 ExoPlayer/后端
- `docs/04-Flutter.md`：Flutter 子项目介绍、如何与 Android 组合展示
- `docs/05-Add-to-App.md`：Android 内嵌 Flutter 的原理与本项目落地（MethodChannel 示例）

