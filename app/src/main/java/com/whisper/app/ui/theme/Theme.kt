package com.whisper.app.ui.theme

import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color

// Warm Cream, Sand & Terracotta Palette (from your design)
val CreamBackground = Color(0xFFFBF5EF)
val SandSurface = Color(0xFFF5ECE3)
val PeachCard = Color(0xFFF7EAE0)
val WarmWhite = Color(0xFFFFFFFF)
val BorderSand = Color(0xFFE5D4C6)

val TerracottaPrimary = Color(0xFFC46236)
val TerracottaDark = Color(0xFFA84D24)
val MidnightStarBg = Color(0xFF141928)
val GoldStarAccent = Color(0xFFF5D59C)

val InkDark = Color(0xFF231B16)
val InkMuted = Color(0xFF6E5B50)
val TrustGreen = Color(0xFF2E7D5B)
val WhatsAppGreen = Color(0xFF25D366)

private val WhisperColorScheme = lightColorScheme(
    primary = TerracottaPrimary,
    onPrimary = WarmWhite,
    primaryContainer = PeachCard,
    onPrimaryContainer = InkDark,
    secondary = MidnightStarBg,
    onSecondary = GoldStarAccent,
    background = CreamBackground,
    onBackground = InkDark,
    surface = WarmWhite,
    onSurface = InkDark,
    surfaceVariant = SandSurface,
    onSurfaceVariant = InkMuted,
    outline = BorderSand
)

@Composable
fun WhisperTheme(content: @Composable () -> Unit) {
    MaterialTheme(
        colorScheme = WhisperColorScheme,
        content = content
    )
}
