package com.aegis.browser

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.activity.viewModels
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.darkColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import com.aegis.browser.ui.AegisRuntimeScreen
import com.aegis.browser.ui.theme.BorderHairline
import com.aegis.browser.ui.theme.ObsidianBg
import com.aegis.browser.ui.theme.ShieldActiveEmerald
import com.aegis.browser.ui.theme.SurfaceDark
import com.aegis.browser.ui.theme.SurfaceElevated
import com.aegis.browser.ui.theme.TextPrimary
import com.aegis.browser.ui.theme.TextSecondary
import com.aegis.browser.viewmodel.BrowserViewModel

private val AegisOledColorScheme = darkColorScheme(
    primary = ShieldActiveEmerald,
    onPrimary = ObsidianBg,
    primaryContainer = SurfaceElevated,
    onPrimaryContainer = ShieldActiveEmerald,
    secondary = ShieldActiveEmerald,
    onSecondary = ObsidianBg,
    background = ObsidianBg,
    onBackground = TextPrimary,
    surface = SurfaceDark,
    onSurface = TextPrimary,
    surfaceVariant = SurfaceElevated,
    onSurfaceVariant = TextSecondary,
    outline = BorderHairline
)

class MainActivity : ComponentActivity() {
    private val browserViewModel: BrowserViewModel by viewModels()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            AegisBrowserTheme {
                Surface(
                    modifier = Modifier.fillMaxSize(),
                    color = ObsidianBg
                ) {
                    AegisRuntimeScreen(viewModel = browserViewModel)
                }
            }
        }
    }
}

@Composable
private fun AegisBrowserTheme(content: @Composable () -> Unit) {
    MaterialTheme(
        colorScheme = AegisOledColorScheme,
        content = content
    )
}
