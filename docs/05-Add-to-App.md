# 05 - Add-to-App（App 内嵌 Flutter）的原理与本项目落地

这份文档回答两件事：
- **原理**：为什么 Android App 里能打开 Flutter 页面？Flutter “引擎”是什么？
- **落地**：本仓库是怎么集成的？关键文件在哪？如何扩展到更“像业务”的形态？

---

## 1. Add-to-App 是什么（你在面试里怎么一句话解释）

**Add-to-App = 在现有原生 App 中嵌入 Flutter 模块（module）作为一个或多个页面/功能模块。**

你可以把它类比成：
- Android 主 App：负责核心链路（登录、推荐、Native 性能/播放器、系统能力）
- Flutter module：作为“可快速迭代的业务模块”（运营看板、创作端、活动页、表单页）

---

## 2. 核心原理：FlutterEngine + Dart Isolate + Platform Channel

### 2.1 FlutterEngine（引擎）是什么

当你打开 Flutter 页面时，本质是在 Android 进程里启动一个 Flutter runtime：
- 加载 Flutter 的 native 动态库（比如 `libflutter.so`）
- 启动 Dart VM / Dart Isolate（跑你的 Dart 代码）
- 建立渲染管线（Skia）把 Flutter UI 绘制到一个 `Surface`

这整套运行时由 **FlutterEngine** 统一管理。

### 2.2 FlutterActivity 做了什么

`FlutterActivity` 是 Flutter 官方提供的 Activity，它负责：
- 创建/绑定 `FlutterEngine`
- 把渲染输出显示到屏幕
- 转发生命周期（onCreate/onResume/onPause…）

你在宿主 App 里“打开 Flutter 页面”，通常就是启动一个继承自 `FlutterActivity` 的 Activity。

### 2.3 Android ↔ Flutter 怎么通信（重点加分项）

通信靠 **Platform Channel**：
- Flutter 侧用 `MethodChannel` 发起调用
- Android 侧在 `configureFlutterEngine` 里注册 handler
- 数据通过二进制 messenger 在两端传递

本项目演示：
- Flutter module 调 `minitok/host.getHostInfo`
- Android 返回包名、版本、机型、ABI 等信息

---

## 3. 官方推荐的 Gradle 结构（本项目采用的方式）

Flutter module 生成后自带一个脚本：`flutter_module/.android/include_flutter.groovy`  
它会做两件关键事：

- **把 `:flutter` 子工程 include 进来**（指向 `flutter_module/.android/Flutter`）
- **应用 Flutter 的 Gradle loader**（让 `dev.flutter.flutter-gradle-plugin` 能生效）

因此宿主 Android 工程（根目录）只需要：
- 在 `settings.gradle.kts` 里 `apply(from = ".../include_flutter.groovy")`
- 在 `app/build.gradle.kts` 里 `implementation(project(":flutter"))`

---

## 4. 本仓库里对应的关键文件

### 4.1 Gradle 集成入口
- `settings.gradle.kts`：引入 Flutter module（:flutter）
- `app/build.gradle.kts`：依赖 `implementation(project(":flutter"))`

### 4.2 打开 Flutter 页面（Activity）
- `app/src/main/java/com/example/minitok/flutter/FlutterHostActivity.kt`
  - 继承 `FlutterActivity`
  - 在 `configureFlutterEngine` 里注册 `MethodChannel`

### 4.3 Flutter module 代码
- `flutter_module/lib/main.dart`
  - Module UI：Dashboard + Creator
  - 通过 `MethodChannel('minitok/host')` 获取宿主信息并展示

---

## 5. 常见坑（你已经遇到过的）

### 5.1 模拟器 ABI 问题（打开即闪退）

Flutter 在 Android 上通常不提供 **x86（32-bit）** 引擎库。
如果你用 x86(32-bit) 模拟器，会出现：
- `libflutter.so is for EM_ARM (40) instead of EM_386 (3)`

解决：
- 使用 **x86_64** 模拟器，或 **arm64** 真机。

### 5.2 仓库/依赖解析问题（aapt2 找不到）

Flutter 插件/构建链可能会使用 Flutter 的仓库镜像（本项目使用 `storage.flutter-io.cn`）。
如果你环境网络受限，需要确保 `:app` 和 `:flutter` 都能访问到所需仓库。

---

## 6. 下一步怎么把 Add-to-App 做得更“业务”

建议按这两个方向升级（很面试加分）：

- **A. Cached FlutterEngine**：提前 warm-up 引擎，秒开 Flutter 页
- **B. 更真实的双端通信**：
  - Android 把推荐/用户信息通过 channel 传给 Flutter
  - Flutter 把“发布作品/草稿”回传给 Android

