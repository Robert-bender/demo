plugins {
    alias(libs.plugins.android.application)
    // AGP 9.0+ 已内置 Kotlin 支持，无需 org.jetbrains.kotlin.android；
    // 但 Compose 编译器仍需通过 org.jetbrains.kotlin.plugin.compose 启用
    alias(libs.plugins.kotlin.compose)
}

android {
    namespace = "com.example.androidwork1"
    compileSdk = 37

    defaultConfig {
        applicationId = "com.example.androidwork1"
        minSdk = 24
        targetSdk = 37
        versionCode = 1
        versionName = "1.0"

        testInstrumentationRunner = "androidx.test.runner.AndroidJUnitRunner"
    }

    buildTypes {
        release {
            isMinifyEnabled = false
        }
    }
    compileOptions {
        sourceCompatibility = JavaVersion.VERSION_11
        targetCompatibility = JavaVersion.VERSION_11
    }
    buildFeatures {
        compose = true
    }
}

dependencies {
    // ---- 原有 View 体系：前 4 个 XML 布局 + Java 启动 ----
    implementation(libs.appcompat)
    implementation(libs.material)
    implementation(libs.constraintlayout)
    implementation(libs.activity.ktx)

    // ---- Compose：第 5 个布局（Kotlin Compose 页面） ----
    // activity-compose 提供 ComponentActivity.setContent{}；
    // compose-bom 统一 ui / foundation / material3 版本，避免库版本冲突
    implementation(libs.activity.compose)
    implementation(platform(libs.compose.bom))
    implementation(libs.compose.ui)
    implementation(libs.compose.ui.graphics)
    implementation(libs.compose.foundation)
    implementation(libs.compose.material3)
    implementation(libs.compose.ui.tooling.preview)
    debugImplementation(libs.compose.ui.tooling)

    testImplementation(libs.junit)
    androidTestImplementation(libs.ext.junit)
    androidTestImplementation(libs.espresso.core)
}
