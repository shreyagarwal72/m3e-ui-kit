package dev.vanshu.m3e.components

import androidx.compose.animation.animateColorAsState
import androidx.compose.animation.core.Spring
import androidx.compose.animation.core.animateDpAsState
import androidx.compose.animation.core.spring
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import dev.vanshu.m3e.core.SmoothRoundedShape

/**
 * Borderless tonal M3E segmented selector row using connected [SmoothRoundedShape] pills.
 */
@Composable
fun M3ESegmentedRow(
    items: List<String>,
    selectedIndex: Int,
    onSelect: (Int) -> Unit,
    modifier: Modifier = Modifier,
) {
    val scheme = MaterialTheme.colorScheme
    Row(
        modifier = modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.spacedBy(3.dp),
    ) {
        items.forEachIndexed { idx, label ->
            val selected = idx == selectedIndex
            val isFirst = idx == 0
            val isLast = idx == items.lastIndex
            val outer = 22.dp
            val inner = 6.dp
            val shape = if (selected) {
                CircleShape
            } else {
                SmoothRoundedShape(
                    topStart = if (isFirst) outer else inner,
                    bottomStart = if (isFirst) outer else inner,
                    topEnd = if (isLast) outer else inner,
                    bottomEnd = if (isLast) outer else inner,
                )
            }
            val bg by animateColorAsState(
                targetValue = if (selected) scheme.primary else scheme.surfaceContainerHighest,
                animationSpec = spring(stiffness = Spring.StiffnessMediumLow),
                label = "m3eSegBg",
            )
            val fg by animateColorAsState(
                targetValue = if (selected) scheme.onPrimary else scheme.onSurfaceVariant,
                label = "m3eSegFg",
            )
            Surface(
                modifier = Modifier
                    .weight(1f)
                    .clip(shape)
                    .clickable { onSelect(idx) },
                shape = shape,
                color = bg,
            ) {
                Box(
                    modifier = Modifier.padding(vertical = 10.dp, horizontal = 4.dp),
                    contentAlignment = Alignment.Center,
                ) {
                    Text(
                        text = label,
                        style = MaterialTheme.typography.labelMedium,
                        color = fg,
                        fontWeight = if (selected) FontWeight.Bold else FontWeight.Medium,
                        maxLines = 1,
                        softWrap = false,
                    )
                }
            }
        }
    }
}

/**
 * Expressive morphing pill toggle button with spring corner-radius & color transition.
 */
@Composable
fun M3ETogglePill(
    label: String,
    checked: Boolean,
    onCheckedChange: (Boolean) -> Unit,
    modifier: Modifier = Modifier,
) {
    val scheme = MaterialTheme.colorScheme
    val corner by animateDpAsState(
        targetValue = if (checked) 24.dp else 10.dp,
        animationSpec = spring(dampingRatio = 0.65f, stiffness = Spring.StiffnessMediumLow),
        label = "m3ePillCorner",
    )
    val bg by animateColorAsState(
        targetValue = if (checked) scheme.primary else scheme.surfaceContainerHighest,
        label = "m3ePillBg",
    )
    val fg by animateColorAsState(
        targetValue = if (checked) scheme.onPrimary else scheme.onSurfaceVariant,
        label = "m3ePillFg",
    )
    Surface(
        modifier = modifier
            .clip(RoundedCornerShape(corner))
            .clickable { onCheckedChange(!checked) },
        shape = RoundedCornerShape(corner),
        color = bg,
    ) {
        Text(
            text = label,
            color = fg,
            style = MaterialTheme.typography.labelLarge,
            fontWeight = FontWeight.SemiBold,
            modifier = Modifier.padding(horizontal = 14.dp, vertical = 8.dp),
        )
    }
}
