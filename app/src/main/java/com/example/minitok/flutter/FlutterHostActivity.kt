package com.example.minitok.flutter

import android.os.Build
import io.flutter.embedding.android.FlutterActivity
import io.flutter.embedding.engine.FlutterEngine
import io.flutter.plugin.common.MethodChannel

class FlutterHostActivity : FlutterActivity() {

    override fun configureFlutterEngine(flutterEngine: FlutterEngine) {
        super.configureFlutterEngine(flutterEngine)

        MethodChannel(
            flutterEngine.dartExecutor.binaryMessenger,
            CHANNEL_HOST
        ).setMethodCallHandler { call, result ->
            when (call.method) {
                "getHostInfo" -> result.success(getHostInfo())
                else -> result.notImplemented()
            }
        }
    }

    private fun getHostInfo(): Map<String, Any?> {
        val pkg = applicationContext.packageName
        val packageInfo = if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.TIRAMISU) {
            applicationContext.packageManager.getPackageInfo(
                pkg,
                android.content.pm.PackageManager.PackageInfoFlags.of(0)
            )
        } else {
            @Suppress("DEPRECATION")
            applicationContext.packageManager.getPackageInfo(pkg, 0)
        }

        val versionCode = if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.P) {
            packageInfo.longVersionCode
        } else {
            @Suppress("DEPRECATION")
            packageInfo.versionCode.toLong()
        }

        return mapOf(
            "packageName" to pkg,
            "versionName" to packageInfo.versionName,
            "versionCode" to versionCode,
            "sdkInt" to Build.VERSION.SDK_INT,
            "device" to "${Build.MANUFACTURER} ${Build.MODEL}",
            "abi" to Build.SUPPORTED_ABIS.joinToString()
        )
    }

    private companion object {
        const val CHANNEL_HOST = "minitok/host"
    }
}

