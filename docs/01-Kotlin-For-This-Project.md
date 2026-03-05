# 01 - Kotlin For This Project（面向本项目的 Kotlin 速成）

你不需要先把 Kotlin 全学完才能写项目。你需要的是：**能读懂代码、能改动功能、能在面试里讲清楚设计**。

这份文档按“在本项目里一定会用到的 Kotlin 点”来讲。

---

## 1. `val` / `var`（强烈建议默认用 val）

- `val`：只读引用（推荐）
- `var`：可变引用（尽量少用）

在项目里：
- UI state 通常是不可变的 `data class`（下一节讲）
- 更新 state 时用 `copy(...)` 生成新对象，而不是到处 `var` 修改

---

## 2. `data class`（承载 UI 状态/模型的核心）

项目里你会看到：
- `VideoItem`、`Creator`：业务模型
- `FeedUiState`：页面状态（loading、列表、当前 index）

`data class` 的好处：
- 自动生成 `equals/hashCode/toString`
- 支持 `copy(...)` 做“不可变更新”

---

## 3. 空安全（`?`、`?:`、`!!`）

- `String?`：可能为 null
- `?.`：安全调用
- `?:`：Elvis 操作符（null 时给默认值）
- `!!`：强行非空（不推荐，容易崩）

在 Android 开发里：**避免 `!!` 基本就是加分项**。

---

## 4. `when`（比 Java switch 强很多）

你会在状态机/页面路由/错误码处理里频繁用到 `when`：
- `when (state) { is Loading -> ... }`
- `when (type) { A -> ...; B -> ... }`

---

## 5. 协程（Coroutine）：把“异步”写成“同步风格”

本项目里：
- `FeedViewModel` 使用 `viewModelScope.launch { ... }`
- `FakeFeedRepository` 使用 `delay(...)` 模拟网络

你需要掌握的最小集合：
- `launch {}`：开启一个协程
- `suspend fun`：挂起函数（可在协程里调用）
- `delay(...)`：非阻塞等待（不会卡 UI）

---

## 6. `Flow` / `StateFlow`（推荐你主力掌握）

为什么要用它？
- UI 需要一个“持续变化的状态源”
- Compose 会根据 state 自动重组（重新绘制）

在项目里：
- `FeedViewModel` 内部持有 `MutableStateFlow`
- 对外暴露 `StateFlow`

你需要掌握的最小集合：
- `MutableStateFlow(value)`：可更新
- `StateFlow`：只读
- `update { old -> new }`：根据旧值更新成新值

---

## 7. 不可变更新：`copy` + `map`

你会在 `toggleLike` / `toggleFavorite` 里看到类似逻辑：
- 找到目标 item
- 基于旧 item `copy(...)` 生成新 item
- 用 `map {}` 生成新列表

这是 Android/Compose 项目里非常“面试友好”的写法：
- 逻辑清晰
- 可测试
- 不容易产生状态错乱

---

## 8. 你下一阶段该系统学什么（建议顺序）

1) Kotlin 基础语法（集合、函数、lambda、扩展函数、sealed class）  
2) 协程/Flow（冷流热流、背压、异常处理、`combine`）  
3) Android 架构（MVVM、Repository、单向数据流）  
4) Compose（State、重组、性能、navigation、side-effect）  

