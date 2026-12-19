package dev.vanshu.m3e.components

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.ExperimentalMaterial3ExpressiveApi
import androidx.compose.material3.LoadingIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp

/**
 * Self-contained Material 3 Expressive loading indicator wrapped in a tonal pill container.
 */
@OptIn(ExperimentalMaterial3ExpressiveApi::class)
@Composable
fun M3EContainedLoadingIndicator(
    modifier: Modifier = Modifier,
    size: Dp = 48.dp,
    indicatorSize: Dp = 32.dp,
    containerColor: Color = MaterialTheme.colorScheme.primaryContainer,
    indicatorColor: Color = MaterialTheme.colorScheme.onPrimaryContainer,
) {
    Surface(
        modifier = modifier.size(size),
        shape = CircleShape,
        color = containerColor,
        tonalElevation = 2.dp,
    ) {
        Box(contentAlignment = Alignment.Center) {
            LoadingIndicator(
                modifier = Modifier.size(indicatorSize),
                color = indicatorColor,
            )
        }
    }
}

@Composable
fun M3EContainedCircularProgress(
    progress: () -> Float,
    modifier: Modifier = Modifier,
    size: Dp = 48.dp,
    indicatorSize: Dp = 32.dp,
    containerColor: Color = MaterialTheme.colorScheme.primaryContainer,
    indicatorColor: Color = MaterialTheme.colorScheme.onPrimaryContainer,
) {
    Surface(
        modifier = modifier.size(size),
        shape = CircleShape,
        color = containerColor,
        tonalElevation = 2.dp,
    ) {
        Box(contentAlignment = Alignment.Center) {
            CircularProgressIndicator(
                progress = progress,
                modifier = Modifier.size(indicatorSize),
                color = indicatorColor,
                strokeWidth = 3.dp,
            )
        }
    }
}
