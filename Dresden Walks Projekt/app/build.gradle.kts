plugins {
    alias(libs.plugins.android.application)
}

android {
    namespace = "com.dresdenwalks.app"
    compileSdk {
        version = release(37)
    }

    defaultConfig {
        applicationId = "com.dresdenwalks.app"
        minSdk = 24
        targetSdk = 37
        versionCode = 1
        versionName = "1.0"

        testInstrumentationRunner = "androidx.test.runner.AndroidJUnitRunner"
    }

    buildTypes {
        release {
            optimization {
                enable = true
                packageScope = setOf("androidx.**", "kotlin.**", "kotlinx.**")
            }
        }
    }
    compileOptions {
        sourceCompatibility = JavaVersion.VERSION_11
        targetCompatibility = JavaVersion.VERSION_11
    }
}

dependencies {
    // Android Activity 相关功能
    implementation(libs.activity.ktx)
    // AndroidX 应用兼容组件
    implementation(libs.appcompat)
    // ConstraintLayout 约束布局
    implementation(libs.constraintlayout)
    // Material Design 组件
    // 用于 Toolbar、BottomNavigationView、NavigationView 等
    implementation(libs.material)
    // 单元测试
    testImplementation(libs.junit)
    // Android 设备端测试
    androidTestImplementation(libs.espresso.core)
    androidTestImplementation(libs.ext.junit)
    // DrawerLayout：左侧抽屉式菜单
    implementation(libs.drawerlayout)
}