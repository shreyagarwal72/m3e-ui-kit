package dev.vanshu.m3e.core

import androidx.compose.animation.core.Spring
import androidx.compose.animation.core.spring

/**
 * Global optional SFX dispatcher so non-composable callbacks inside ported components
 * can trigger sound effects cleanly without depending on an app-specific audio engine.
 */
object M3ESfx {
    var listener: ((M3ESfxEvent) -> Unit)? = null

    fun play(event: M3ESfxEvent) {
        listener?.invoke(event)
    }
}

/**
 * Shared spring tokens used across M3E Expressive components.
 */
object PetalSpring {
    val Snappy = spring<Float>(dampingRatio = 0.72f, stiffness = Spring.StiffnessMediumLow)
    val Bouncy = spring<Float>(dampingRatio = 0.58f, stiffness = Spring.StiffnessLow)
    val Smooth = spring<Float>(dampingRatio = Spring.DampingRatioNoBouncy, stiffness = Spring.StiffnessMediumLow)
}
