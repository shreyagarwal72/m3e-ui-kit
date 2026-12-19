package dev.vanshu.m3e.catalog

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.material3.Button
import androidx.compose.material3.ExperimentalMaterial3ExpressiveApi
import androidx.compose.material3.FilledTonalButton
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.SegmentedButton
import androidx.compose.material3.SegmentedButtonDefaults
import androidx.compose.material3.SingleChoiceSegmentedButtonRow
import androidx.compose.material3.Slider
import androidx.compose.material3.Switch
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableFloatStateOf
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import dev.vanshu.m3e.components.M3EContainedLoadingIndicator
import dev.vanshu.m3e.core.AppFont
import dev.vanshu.m3e.core.GSFlexPreset
import dev.vanshu.m3e.core.M3ETheme
import dev.vanshu.m3e.icons.M3EIcons
import dev.vanshu.m3e.navigation.ExpressiveHeader

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            M3ECatalogApp()
        }
    }
}

@OptIn(ExperimentalMaterial3ExpressiveApi::class)
@Composable
private fun M3ECatalogApp() {
    var solidIcons by remember { mutableStateOf(true) }
    var expressiveHeader by remember { mutableStateOf(true) }
    var bloomEnabled by remember { mutableStateOf(false) }
    var presetIndex by remember { mutableIntStateOf(0) }
    var fontIndex by remember { mutableIntStateOf(0) }
    var sliderValue by remember { mutableFloatStateOf(0.65f) }

    val presets = GSFlexPreset.entries
    val fonts = AppFont.entries

    M3ETheme(
        appFont = fonts[fontIndex],
        fontPreset = presets[presetIndex],
        solidIcons = solidIcons,
        bloomEnabled = bloomEnabled,
        expressiveHeader = expressiveHeader,
    ) {
        Scaffold(
            topBar = {
                ExpressiveHeader(
                    title = "M3E UI Kit",
                    subtitle = "${fonts[fontIndex].label} · ${presets[presetIndex].label}",
                )
            },
        ) { innerPadding ->
            LazyColumn(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(innerPadding),
                contentPadding = PaddingValues(16.dp),
                verticalArrangement = Arrangement.spacedBy(16.dp),
            ) {
                item {
                    SectionCard(title = "Typography & Variable Axes") {
                        Text("Font Family", style = MaterialTheme.typography.labelLarge)
                        SingleChoiceSegmentedButtonRow(Modifier.fillMaxWidth()) {
                            fonts.forEachIndexed { i, f ->
                                SegmentedButton(
                                    selected = i == fontIndex,
                                    onClick = { fontIndex = i },
                                    shape = SegmentedButtonDefaults.itemShape(i, fonts.size),
                                    label = { Text(f.label.take(6)) },
                                )
                            }
                        }
                        Spacer(Modifier.height(8.dp))
                        Text("GS Flex Preset", style = MaterialTheme.typography.labelLarge)
                        SingleChoiceSegmentedButtonRow(Modifier.fillMaxWidth()) {
                            presets.forEachIndexed { i, p ->
                                SegmentedButton(
                                    selected = i == presetIndex,
                                    onClick = { presetIndex = i },
                                    shape = SegmentedButtonDefaults.itemShape(i, presets.size),
                                    label = { Text(p.label.take(6)) },
                                )
                            }
                        }
                    }
                }

                item {
                    SectionCard(title = "Theme Switches") {
                        ToggleRow("Solid M3E Icons", solidIcons) { solidIcons = it }
                        ToggleRow("Expressive Header", expressiveHeader) { expressiveHeader = it }
                        ToggleRow("Bloom Surfaces", bloomEnabled) { bloomEnabled = it }
                    }
                }

                item {
                    SectionCard(title = "Controls & Loading") {
                        Row(
                            horizontalArrangement = Arrangement.spacedBy(12.dp),
                            verticalAlignment = Alignment.CenterVertically,
                        ) {
                            Button(onClick = {}) {
                                Icon(M3EIcons.AutoAwesome, contentDescription = null)
                                Spacer(Modifier.padding(4.dp))
                                Text("Primary")
                            }
                            FilledTonalButton(onClick = {}) { Text("Tonal") }
                            M3EContainedLoadingIndicator()
                        }
                        Spacer(Modifier.height(8.dp))
                        Text("Slider: ${(sliderValue * 100).toInt()}%", style = MaterialTheme.typography.labelMedium)
                        Slider(value = sliderValue, onValueChange = { sliderValue = it })
                    }
                }
            }
        }
    }
}

@Composable
private fun SectionCard(title: String, content: @Composable () -> Unit) {
    Column(
        modifier = Modifier.fillMaxWidth(),
        verticalArrangement = Arrangement.spacedBy(8.dp),
    ) {
        Text(
            text = title,
            style = MaterialTheme.typography.titleMedium,
            color = MaterialTheme.colorScheme.primary,
        )
        content()
    }
}

@Composable
private fun ToggleRow(label: String, checked: Boolean, onCheckedChange: (Boolean) -> Unit) {
    Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.SpaceBetween,
        verticalAlignment = Alignment.CenterVertically,
    ) {
        Text(label, style = MaterialTheme.typography.bodyLarge)
        Switch(checked = checked, onCheckedChange = onCheckedChange)
    }
}
