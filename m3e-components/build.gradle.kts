plugins {
    alias(libs.plugins.android.library)
    alias(libs.plugins.kotlin.compose)
    `maven-publish`
}

android {
    namespace = "dev.vanshu.m3e.components"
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
    api(project(":m3e-navigation"))
}

afterEvaluate {
    publishing {
        publications {
            register<MavenPublication>("release") {
                groupId = providers.gradleProperty("GROUP").getOrElse("com.github.shreyagarwal72.m3e-ui-kit")
                artifactId = "m3e-components"
                version = providers.gradleProperty("VERSION_NAME").getOrElse("0.1.0")
                from(components["release"])
            }
        }
    }
}
