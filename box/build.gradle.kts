import org.jetbrains.kotlin.gradle.dsl.JvmTarget

plugins {
    id("com.android.library")
    id("org.jetbrains.kotlin.android")
    id("kotlin-kapt")
}

android {
    namespace = "com.github.tvbox.osc"
    compileSdk = 36

    defaultConfig {
        minSdk = 21
        consumerProguardFiles("proguard-rules.pro")
    }

    buildFeatures {
        // 原工程虽在旧脚本里开启 dataBinding，但源码与布局均未使用 Binding 类，这里关闭以减少生成代码。
        dataBinding = false
        buildConfig = true
    }

    packaging {
        jniLibs {
            useLegacyPackaging = true
        }
        resources {
            excludes += setOf(
                "/META-INF/DEPENDENCIES",
                "/META-INF/{AL2.0,LGPL2.1}",
                "META-INF/notice.txt",
                "META-INF/NOTICE.txt"
            )
        }
    }

    compileOptions {
        sourceCompatibility = JavaVersion.VERSION_17
        targetCompatibility = JavaVersion.VERSION_17
    }
}

kotlin {
    compilerOptions {
        jvmTarget.set(JvmTarget.JVM_17)
    }
}

kapt {
    arguments {
        arg("room.schemaLocation", "$projectDir/schemas")
    }
}

// xpp3 与 Android 框架内置的 XmlPullParser 实现冲突，R8 混淆阶段会报接口实现冲突，全局排除。
configurations.all {
    exclude(group = "xpp3", module = "xpp3")
    exclude(group = "xpp3", module = "xpp3_min")
    exclude(group = "org.xmlpull", module = "xpp3")
}

dependencies {
    api(fileTree(mapOf("dir" to "libs", "include" to listOf("*.jar"))))

    implementation("org.jetbrains.kotlin:kotlin-stdlib:2.2.10")

    // WebDAV
    implementation("com.github.thegrizzlylabs:sardine-android:0.8") {
        exclude(group = "com.squareup.okhttp3")
    }
    implementation("org.nanohttpd:nanohttpd:2.3.1")
    implementation("org.nanohttpd:nanohttpd-websocket:2.3.1")
    implementation("com.google.zxing:core:3.5.1")

    implementation("androidx.appcompat:appcompat:1.7.0")
    implementation("androidx.constraintlayout:constraintlayout:2.1.4")
    implementation("androidx.lifecycle:lifecycle-extensions:2.2.0")
    implementation("androidx.recyclerview:recyclerview:1.3.2")
    implementation("androidx.fragment:fragment:1.8.8")
    implementation("com.google.android.material:material:1.12.0")

    implementation(project(":quickjs"))

    kapt("androidx.room:room-compiler:2.6.1")
    implementation("com.github.alidili:FlowLayout:v1.5")
    implementation("androidx.room:room-runtime:2.6.1")
    implementation("androidx.multidex:multidex:2.0.1")
    implementation("com.squareup.okhttp3:okhttp:3.12.11")
    implementation("com.squareup.okio:okio:3.3.0")
    implementation("com.github.CymChad:BaseRecyclerViewAdapterHelper:2.9.49-androidx")
    implementation("com.kingja.loadsir:loadsir:1.3.8")
    implementation("org.greenrobot:eventbus:3.3.1")
    implementation("com.orhanobut:hawk:2.0.1")
    implementation("com.google.code.gson:gson:2.10.1")
    implementation("com.google.guava:guava:32.1.3-android")
    implementation("com.github.bumptech.glide:glide:4.16.0")
    kapt("com.github.bumptech.glide:compiler:4.16.0")
    implementation("me.jessyan:autosize:1.2.1")
    implementation("com.thoughtworks.xstream:xstream:1.4.20") {
        exclude(group = "xmlpull", module = "xmlpull")
    }
    implementation("net.sourceforge.streamsupport:android-retrofuture:1.7.4")
    implementation("androidx.annotation:annotation:1.8.2")

    // 播放器：media3。壳工程 Aerial 使用 1.8.1，Gradle 仲裁取较高版本；nextlib/阿里云若引用 1.3.1 独有 API 需在 CI 日志中再核对。
    implementation("androidx.media3:media3-exoplayer:1.3.1")
    implementation("androidx.media3:media3-ui:1.3.1")
    implementation("androidx.media3:media3-exoplayer-dash:1.3.1")
    implementation("androidx.media3:media3-exoplayer-hls:1.3.1")
    implementation("androidx.media3:media3-exoplayer-rtsp:1.3.1")
    implementation("androidx.media3:media3-datasource-rtmp:1.3.1")
    implementation("androidx.media3:media3-common:1.3.1")
    implementation("androidx.media3:media3-extractor:1.3.1")
    implementation("com.github.anilbeesetti.nextlib:nextlib-media3ext:0.7.1")

    implementation("com.aliyun.sdk.android:AliyunPlayer:5.5.2.0-full")
    implementation("com.alivc.conan:AlivcConan:0.9.5")
    implementation("xyz.doikki.android.dkplayer:dkplayer-ui:3.3.7")
    implementation("xyz.doikki.android.dkplayer:videocache:3.3.7")

    implementation("com.lzy.net:okgo:3.0.4")
    implementation("com.owen:tv-recyclerview:3.0.0")
    implementation("com.blankj:utilcodex:1.31.0")
    implementation("com.github.getActivity:XXPermissions:18.5")
    implementation("org.jsoup:jsoup:1.16.1")
    implementation("com.github.hedzr:android-file-chooser:v1.2.0-final")
    implementation("commons-io:commons-io:2.13.0")
    implementation("com.googlecode.juniversalchardet:juniversalchardet:1.0.3")
    implementation("org.apache.commons:commons-text:1.10.0")
    implementation("com.github.seven332:jcifs:1.3.19")
    implementation("org.conscrypt:conscrypt-android:2.5.2")
    implementation("io.github.inflationx:viewpump:2.1.1")
    implementation("io.github.inflationx:calligraphy3:3.1.1")

    implementation("com.yanzhenjie.andserver:api:2.1.12")
    // 注：andserver 2.1.12 的注解处理器在 AGP 8.12 / Kotlin 2.2 的 kapt 下崩溃，首版先不启用其处理器。
    // kapt("com.yanzhenjie.andserver:processor:2.1.12")

    implementation("com.github.ctiao:DanmakuFlameMaster:0.9.25")
    implementation("org.simpleframework:simple-xml:2.7.1") {
        exclude(group = "stax", module = "stax-api")
        exclude(group = "xpp3", module = "xpp3")
    }
}
