# 04 - Flutter（如何“结合 Flutter”展示你的跨端能力）

## 1. Flutter 子项目是什么

仓库里有一个可运行的 Flutter App：
- 目录：`flutter_dashboard/`
- 定位：**数据看板 + 创作端入口（示例）**

它的目的不是替代 Android 主项目，而是让你在面试中补齐：
- 你确实能写 Flutter 页面
- 你能做多页面结构与组件拆分
- 你能把“Android 主项目 + Flutter 子项目”组合成一个完整作品集

---

## 2. 如何运行 Flutter 子项目

在仓库根目录执行：

```bash
cd flutter_dashboard
flutter run
```

## 2.1 Android Add-to-App（重要：模拟器 ABI 要求）

Flutter 在 Android 上通常不再提供 **x86（32-bit）** 引擎库（你的闪退就是这个原因）。

因此当你在 Android App 内打开 Flutter 页面时，请使用：
- 真机：基本都是 **arm64-v8a**（可用）
- 模拟器：请选择 **x86_64** 系统镜像（可用）

如果你用的是 x86（32-bit）模拟器，会出现类似崩溃：
- `libflutter.so is for EM_ARM (40) instead of EM_386 (3)`

---

## 3. 面试怎么讲（推荐表述）

你可以这样说：

- “我的 Android 主项目做核心业务链路（推荐 Feed、交互、推荐分）。我另外做了一个 Flutter Dashboard 作为配套运营/创作端，用来展示跨端能力与组件化 UI 思维。”
- “两端都采用类似的页面拆分方式：上层页面组装，下层组件复用；状态变化驱动 UI 更新。”

---

## 4. 下一步升级：真正做到 Add-to-App（可选但很加分）

如果你想做到“Android App 内一键打开 Flutter 页面”（Add-to-App），建议路线：

1) 新建 Flutter **module**（不是 app）：

```bash
flutter create -t module flutter_module
```

2) 按 Flutter 官方 Add-to-App 文档，把 module 产物以 AAR 形式集成到 Android 工程
3) Android 里通过 `FlutterActivity` 打开 Flutter 页面

注意：
- 这一步工程改动比较多，但含金量也很高
- 建议你在简历里把它写成“可选加分项”，做出来面试非常亮眼

