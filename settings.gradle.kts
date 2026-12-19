pluginManagement {
    repositories {
        google()
        mavenCentral()
        gradlePluginPortal()
    }
}

dependencyResolutionManagement {
    repositoriesMode.set(RepositoriesMode.FAIL_ON_PROJECT_REPOS)
    repositories {
        google()
        mavenCentral()
        maven("https://jitpack.io")
    }
}

rootProject.name = "m3e-ui-kit"

include(
    ":m3e-core",
    ":m3e-icons",
    ":m3e-navigation",
    ":m3e-components",
    ":m3e-catalog",
)
