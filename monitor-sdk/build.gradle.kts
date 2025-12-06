plugins {
    // 1. 必须启用 Library 插件 (注意没有 apply false)
    alias(libs.plugins.android.library)
    // 如果你有 kotlin 插件，也要加上
    // alias(libs.plugins.jetbrains.kotlin.android)
}

android {
    // 2. 这里的 namespace 必须和你的包名一致
    namespace = "com.example.monitor_sdk"
    compileSdk = 34 // 或者和你主项目一致的版本

    defaultConfig {
        minSdk = 24 // 建议设为 21 或 24

        testInstrumentationRunner = "androidx.test.runner.AndroidJUnitRunner"
        consumerProguardFiles("consumer-rules.pro")

        // 3. C++ 编译配置 (内部)
        externalNativeBuild {
            cmake {
                cppFlags("")
            }
        }
    }

    buildTypes {
        release {
            isMinifyEnabled = false
            proguardFiles(
                getDefaultProguardFile("proguard-android-optimize.txt"),
                "proguard-rules.pro"
            )
        }
    }

    // 4. C++ 链接配置 (指向 CMakeLists.txt)
    externalNativeBuild {
        cmake {
            // 这里指定 CMakeLists.txt 的路径
            // file() 函数会从当前 build.gradle.kts 所在的目录开始找
            path = file("CMakeLists.txt")
        }
    }

    compileOptions {
        sourceCompatibility = JavaVersion.VERSION_1_8
        targetCompatibility = JavaVersion.VERSION_1_8
    }
}

dependencies {
    // 基础依赖 (根据你的 libs.versions.toml 实际命名可能有所不同)
    // 如果报错找不到 libs.xxx，可以直接换成字符串写法，如 implementation("androidx.core:core-ktx:1.12.0")



    implementation("androidx.core:core-ktx:1.12.0")

    implementation("androidx.appcompat:appcompat:1.6.1")


    implementation(libs.material)
}