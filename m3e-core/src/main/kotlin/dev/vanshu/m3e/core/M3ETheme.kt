package dev.vanshu.m3e.core

import android.os.Build
import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.material3.ColorScheme
import androidx.compose.material3.ExperimentalMaterial3ExpressiveApi
import androidx.compose.material3.MaterialExpressiveTheme
import androidx.compose.material3.MotionScheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.dynamicDarkColorScheme
import androidx.compose.material3.dynamicLightColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.runtime.remember
import androidx.compose.ui.platform.LocalContext

@OptIn(ExperimentalMaterial3ExpressiveApi::class)
@Composable
fun M3ETheme(
    darkTheme: Boolean = isSystemInDarkTheme(),
    dynamicColor: Boolean = true,
    colorScheme: ColorScheme? = null,
    appFont: AppFont = AppFont.GOOGLE_SANS_FLEX,
    fontPreset: GSFlexPreset = GSFlexPreset.SIGNATURE,
    solidIcons: Boolean = true,
    bloomEnabled: Boolean = false,
    expressiveHeader: Boolean = true,
    hapticsEnabled: Boolean = true,
    onSfx: (M3ESfxEvent) -> Unit = {},
    content: @Composable () -> Unit,
) {
    val context = LocalContext.current
    val resolvedScheme = colorScheme ?: when {
        dynamicColor && Build.VERSION.SDK_INT >= Build.VERSION_CODES.S -> {
            if (darkTheme) dynamicDarkColorScheme(context) else dynamicLightColorScheme(context)
        }
        darkTheme -> darkColorScheme()
        else -> lightColorScheme()
    }
    val typography = remember(appFont, fontPreset) {
        VariableFontFactory.createTypography(appFont, fontPreset)
    }

    CompositionLocalProvider(
        LocalIconStyleSolid provides solidIcons,
        LocalBloomEnabled provides bloomEnabled,
        LocalHeaderExpressive provides expressiveHeader,
        LocalHapticsEnabled provides hapticsEnabled,
        LocalM3ESfxPlayer provides onSfx,
    ) {
        MaterialExpressiveTheme(
            colorScheme = resolvedScheme,
            typography = typography,
            motionScheme = MotionScheme.expressive(),
            content = content,
        )
    }
}
