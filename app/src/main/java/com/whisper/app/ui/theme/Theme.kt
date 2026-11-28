package com.whisper.app.ui.theme

import androidx.compose.foundation.Canvas
import androidx.compose.foundation.layout.size
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.StrokeJoin
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import kotlin.math.cos
import kotlin.math.sin

// Warm Eye-Friendly Linen & Amber Palette
val WarmCreamBg = Color(0xFFFBF7F0)       // Soft Cotton Paper
val WarmSandCard = Color(0xFFF3ECE1)      // Gentle Parchment Card
val WarmSandElevated = Color(0xFFEBE1D1)  // Input & Highlight Surface
val TerracottaPrimary = Color(0xFFC86D51) // Warm Sunset Clay Accent
val SageSecondary = Color(0xFF7A8B74)     // Calm Botanical Sage
val HoneyGold = Color(0xFFD9A05B)         // Soft Starlight Gold
val DeepGalaxyIndigo = Color(0xFF23263A)  // Logo Badge Night Sky
val EspressoInk = Color(0xFF2C2621)       // Soft Warm Charcoal Text
val TaupeMuted = Color(0xFF7A7067)        // Muted Subtitle Text
val SoftDivider = Color(0xFFE0D5C5)

private val WhisperWarmScheme = lightColorScheme(
    primary = TerracottaPrimary,
    onPrimary = Color(0xFFFFFBF5),
    secondary = SageSecondary,
    onSecondary = Color(0xFFFFFBF5),
    tertiary = HoneyGold,
    background = WarmCreamBg,
    onBackground = EspressoInk,
    surface = WarmSandCard,
    onSurface = EspressoInk,
    surfaceVariant = WarmSandElevated,
    onSurfaceVariant = TaupeMuted,
    outline = SoftDivider
)

@Composable
fun WhisperTheme(content: @Composable () -> Unit) {
    MaterialTheme(
        colorScheme = WhisperWarmScheme,
        content = content
    )
}

@Composable
fun WhisperGalaxyStarLogo(
    modifier: Modifier = Modifier,
    size: Dp = 76.dp
) {
    Canvas(modifier = modifier.size(size)) {
        val w = this.size.width
        val h = this.size.height
        val center = Offset(w / 2f, h / 2f)
        val radius = w / 2f

        // Deep twilight indigo rounded galaxy badge
        drawRoundRect(
            brush = Brush.radialGradient(
                colors = listOf(Color(0xFF2F314A), DeepGalaxyIndigo, Color(0xFF171928)),
                center = center,
                radius = radius * 1.15f
            ),
            cornerRadius = androidx.compose.ui.geometry.CornerRadius(w * 0.28f, h * 0.28f)
        )

        // Warm golden nebula glow
        drawCircle(
            brush = Brush.radialGradient(
                colors = listOf(Color(0x66F7CFA0), Color(0x22C86D51), Color.Transparent),
                center = center,
                radius = radius * 0.78f
            ),
            radius = radius * 0.78f,
            center = center
        )

        // Stardust particles
        val stars = listOf(
            Triple(0.28f, 0.28f, 0.022f),
            Triple(0.74f, 0.30f, 0.018f),
            Triple(0.25f, 0.68f, 0.020f),
            Triple(0.75f, 0.70f, 0.024f),
            Triple(0.50f, 0.20f, 0.016f),
            Triple(0.68f, 0.48f, 0.015f)
        )
        stars.forEach { (fx, fy, fr) ->
            drawCircle(
                color = Color(0xFFFCE1BD).copy(alpha = 0.85f),
                radius = w * fr,
                center = Offset(w * fx, h * fy)
            )
        }

        // 5-pointed rounded star path
        val starPath = Path()
        val outerR = w * 0.27f
        val innerR = w * 0.125f
        for (i in 0 until 10) {
            val angle = Math.toRadians(-90.0 + i * 36.0)
            val r = if (i % 2 == 0) outerR else innerR
            val x = center.x + (r * cos(angle)).toFloat()
            val y = center.y + (r * sin(angle)).toFloat()
            if (i == 0) starPath.moveTo(x, y) else starPath.lineTo(x, y)
        }
        starPath.close()

        drawPath(
            path = starPath,
            color = Color(0xFFFCE1BD).copy(alpha = 0.24f)
        )
        drawPath(
            path = starPath,
            color = Color(0xFFFCE1BD),
            style = Stroke(width = w * 0.042f, join = StrokeJoin.Round, cap = StrokeCap.Round)
        )

        // Flowing whisper ribbon tail
        val ribbon = Path().apply {
            moveTo(w * 0.52f, h * 0.56f)
            cubicTo(
                w * 0.56f, h * 0.70f,
                w * 0.68f, h * 0.72f,
                w * 0.80f, h * 0.60f
            )
        }
        drawPath(
            path = ribbon,
            color = Color(0xFFF7CFA0),
            style = Stroke(width = w * 0.036f, cap = StrokeCap.Round)
        )
    }
}
