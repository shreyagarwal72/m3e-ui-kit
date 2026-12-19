# M3E UI Kit (`dev.vanshu.m3e`)

Reusable **Material 3 Expressive (M3E)** Jetpack Compose UI kit extracted and unified from **Spectra** and **Petal**.

## Modules

| Module | Contents |
| :--- | :--- |
| `m3e-core` | `M3ETheme`, `VariableFontFactory` (`google_sans_flex_variable.ttf` & `nunito_variable.ttf` with exact axis presets), `SmoothRoundedShape`, `CompositionLocal` hooks (`LocalIconStyleSolid`, `LocalBloomEnabled`, `LocalHeaderExpressive`, `LocalHapticsEnabled`, `LocalM3ESfxPlayer`) |
| `m3e-icons` | `M3EIcons` adaptive registry (solid `Rounded` / `Outlined` driven by `LocalIconStyleSolid`) |
| `m3e-navigation` | `ExpressiveHeader`, `M3EFloatingNavBar`, `M3EBottomBlur`, `M3EPredictiveBack` + `PredictiveSnapshotStore`, `M3ESharedTransition` |
| `m3e-components` | Containment UI (`M3EContainment`), `M3EBentoTile`, `M3EControls` (toggles, segmented buttons, switches, buttons), `FancySlider` + `CustomSlider` + `CustomRangeSlider`, `M3EContainedLoadingIndicator`, `M3EFeaturedCarousel`, `M3EChatInput`, `M3EPageBackground` |
| `m3e-catalog` | Sample app module for previewing and testing all components |

## Usage

### Local Development (`includeBuild`)
In your app's `settings.gradle.kts`:
```kotlin
includeBuild("../m3e-ui-kit")
```

### JitPack (for CI & all apps)
In your app's `settings.gradle.kts`:
```kotlin
dependencyResolutionManagement {
    repositories {
        google()
        mavenCentral()
        maven("https://jitpack.io")
    }
}
```
In your app's `build.gradle.kts`:
```kotlin
dependencies {
    implementation("com.github.shreyagarwal72.m3e-ui-kit:m3e-core:v0.1.0")
    implementation("com.github.shreyagarwal72.m3e-ui-kit:m3e-icons:v0.1.0")
    implementation("com.github.shreyagarwal72.m3e-ui-kit:m3e-navigation:v0.1.0")
    implementation("com.github.shreyagarwal72.m3e-ui-kit:m3e-components:v0.1.0")
}
```

## Quick Start

```kotlin
M3ETheme(
    appFont = AppFont.GOOGLE_SANS_FLEX,
    fontPreset = GSFlexPreset.SIGNATURE,
    solidIcons = true,
    expressiveHeader = true,
) {
    ExpressiveHeader(title = "Home", onBack = null)
    // Your content here
}
```

## Design Rules

- **No bordered / outlined AI-generated components.** Never use `OutlinedTextField`, `OutlinedButton`, default bordered `SegmentedButton`, or `BorderStroke` on cards/containers.
- Always use **borderless tonal surfaces** with `SmoothRoundedShape`:
  - `M3ESegmentedRow` instead of `SingleChoiceSegmentedButtonRow` / `SegmentedButton`
  - `M3ETogglePill` instead of bordered chips/toggles
  - Filled tonal `TextField` (`indicatorColor = Color.Transparent`) instead of `OutlinedTextField`
