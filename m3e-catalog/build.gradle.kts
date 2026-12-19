plugins {
    alias(libs.plugins.android.application)
    alias(libs.plugins.kotlin.compose)
}

android {
    namespace = "dev.vanshu.m3e.catalog"
    compileSdk = 37
    compileSdkMinor = 1

    defaultConfig {
        applicationId = "dev.vanshu.m3e.catalog"
        minSdk = 31
        targetSdk = 37
        versionCode = 1
        versionName = "0.1.0"
    }

    buildFeatures {
        compose = true
    }

    compileOptions {
        sourceCompatibility = JavaVersion.VERSION_17
        targetCompatibility = JavaVersion.VERSION_17
    }
}

dependencies {
    implementation(project(":m3e-core"))
    implementation(project(":m3e-icons"))
    implementation(project(":m3e-navigation"))
    implementation(project(":m3e-components"))
    implementation(libs.androidx.activity.compose)
    implementation(libs.androidx.lifecycle.runtime.compose)
    debugImplementation(libs.androidx.ui.tooling)
}
