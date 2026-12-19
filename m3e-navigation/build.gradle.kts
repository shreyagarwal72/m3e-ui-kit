plugins {
    alias(libs.plugins.android.library)
    alias(libs.plugins.kotlin.compose)
    `maven-publish`
}

android {
    namespace = "dev.vanshu.m3e.navigation"
    compileSdk = 37
    compileSdkMinor = 1

    defaultConfig {
        minSdk = 31
        consumerProguardFiles("consumer-rules.pro")
    }

    buildFeatures {
        compose = true
    }

    compileOptions {
        sourceCompatibility = JavaVersion.VERSION_17
        targetCompatibility = JavaVersion.VERSION_17
    }

    publishing {
        singleVariant("release") {
            withSourcesJar()
        }
    }
}

dependencies {
    api(project(":m3e-core"))
    api(project(":m3e-icons"))
    api(libs.androidx.activity.compose)
    api(libs.androidx.navigation.compose)
    api(libs.kotlinx.coroutines.android)
}

afterEvaluate {
    publishing {
        publications {
            register<MavenPublication>("release") {
                groupId = providers.gradleProperty("GROUP").getOrElse("com.github.shreyagarwal72.m3e-ui-kit")
                artifactId = "m3e-navigation"
                version = providers.gradleProperty("VERSION_NAME").getOrElse("0.1.0")
                from(components["release"])
            }
        }
    }
}
