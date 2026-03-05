package com.example.minitok

import android.app.Application

class MiniTokApp : Application() {
    override fun onCreate() {
        super.onCreate()
        // 之后可以在这里初始化日志、依赖注入等
    }
}

