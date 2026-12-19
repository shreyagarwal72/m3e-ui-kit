package dev.vanshu.m3e.core

import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.runtime.compositionLocalOf

/**
 * When true, [dev.vanshu.m3e.icons.M3EIcons] resolves to Rounded (solid) vectors
 * and containment badges use solid container colors.
 */
val LocalIconStyleSolid = compositionLocalOf { true }

/**
 * When true, containment surfaces and overlays apply the subtle bloom translucency.
 */
val LocalBloomEnabled = compositionLocalOf { false }

/**
 * When true, [dev.vanshu.m3e.navigation.ExpressiveHeader] renders with the expressive
 * rounded bottom shape and tonal decor.
 */
val LocalHeaderExpressive = compositionLocalOf { true }

/**
 * Global toggle for haptic feedback across M3E UI Kit components.
 */
val LocalHapticsEnabled = compositionLocalOf { true }

/**
 * Optional sound-effect callback invoked by controls (e.g. switches, toggles, sliders).
 * Defaults to a no-op so consuming apps have zero audio dependencies unless they opt in.
 */
val LocalM3ESfxPlayer = compositionLocalOf<(M3ESfxEvent) -> Unit> { {} }

enum class M3ESfxEvent {
    CLICK,
    TOGGLE_ON,
    TOGGLE_OFF,
    TICK,
    SELECT,
    BACK,
}

@Composable
fun ProvideM3EIconStyle(solid: Boolean, content: @Composable () -> Unit) {
    CompositionLocalProvider(LocalIconStyleSolid provides solid, content = content)
}
