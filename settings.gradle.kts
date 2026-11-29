pluginManagement {
    repositories {
        google()
        mavenCentral()
        gradlePluginPortal()
        maven { url = uri("https://jitpack.io") }
        maven { url = uri("https://maven.aliyun.com/repository/public") }
    }
}
dependencyResolutionManagement {
    repositoriesMode.set(RepositoriesMode.FAIL_ON_PROJECT_REPOS)
    repositories {
        google()
        mavenCentral()
        maven { url = uri("https://jitpack.io") }
        maven { url = uri("https://maven.aliyun.com/repository/public") }
        maven { url = uri("https://maven.aliyun.com/repository/google") }
        maven { url = uri("https://chaquo.com/maven") }
    }
}
rootProject.name = "Aerial"
include(":app")
include(":lite")
// TVBox (Box) 以库模块并入：影视播放器内核与界面。
include(":box")
include(":quickjs")
// pyramid（Python 爬虫）依赖 chaquo-python，首版先不纳入，避免 Linux CI 上构建阻塞。
// include(":pyramid")
