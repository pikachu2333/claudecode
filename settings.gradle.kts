pluginManagement {
    repositories {
        google()
        mavenCentral()
        gradlePluginPortal()
    }
}

dependencyResolutionManagement {
    repositoriesMode.set(RepositoriesMode.PREFER_PROJECT)
    repositories {
        google()
        mavenCentral()
    }
}

rootProject.name = "MiniTok"
include(":app")
// 官方推荐：通过 include_flutter.groovy 引入 Flutter module（:flutter）
apply(from = "flutter_module/.android/include_flutter.groovy")

