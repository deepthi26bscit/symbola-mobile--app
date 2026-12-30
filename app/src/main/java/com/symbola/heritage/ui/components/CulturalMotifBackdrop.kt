package com.symbola.heritage.ui.components

import androidx.compose.foundation.Canvas
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.graphics.drawscope.rotate
import kotlin.math.PI
import kotlin.math.cos
import kotlin.math.sin

/**
 * Subtle ornamental cultural motif backdrop (mandala arcs, lotus petals, compass stars,
 * and geometric diamond lattice) painted smoothly with Jetpack Compose Canvas.
 */
@Composable
fun CulturalPatternBackdrop(
    modifier: Modifier = Modifier,
    lineColor: Color = Color(0xFFE5B959).copy(alpha = 0.14f),
    accentColor: Color = Color(0xFFFAF2E4).copy(alpha = 0.08f)
) {
    Canvas(modifier = modifier.fillMaxSize()) {
        val w = size.width
        val h = size.height

        // Top-right sacred mandala arcs
        val mandalaCenter = Offset(w * 0.90f, h * 0.16f)
        val mandalaR = minOf(w, h) * 0.56f
        for (factor in listOf(0.45f, 0.72f, 1.0f, 1.24f)) {
            drawCircle(
                color = lineColor,
                radius = mandalaR * factor,
                center = mandalaCenter,
                style = Stroke(width = 1.4f)
            )
        }
        // Radiating mandala petals
        for (i in 0 until 12) {
            rotate(i * 30f, pivot = mandalaCenter) {
                val p = Path().apply {
                    moveTo(mandalaCenter.x, mandalaCenter.y - mandalaR * 0.72f)
                    quadraticTo(
                        mandalaCenter.x + mandalaR * 0.14f,
                        mandalaCenter.y - mandalaR * 0.48f,
                        mandalaCenter.x,
                        mandalaCenter.y - mandalaR * 0.28f
                    )
                    quadraticTo(
                        mandalaCenter.x - mandalaR * 0.14f,
                        mandalaCenter.y - mandalaR * 0.48f,
                        mandalaCenter.x,
                        mandalaCenter.y - mandalaR * 0.72f
                    )
                }
                drawPath(p, color = accentColor, style = Stroke(width = 1.1f))
                val angleRad = (i * 30f) * PI.toFloat() / 180f
                drawCircle(
                    color = lineColor,
                    radius = 2.6f,
                    center = Offset(
                        mandalaCenter.x + cos(angleRad) * mandalaR * 0.86f,
                        mandalaCenter.y + sin(angleRad) * mandalaR * 0.86f
                    )
                )
            }
        }

        // Bottom-left geometric Zellige star lattice
        val starCenter = Offset(w * 0.08f, h * 0.92f)
        val starR = minOf(w, h) * 0.42f
        for (rot in listOf(0f, 45f)) {
            rotate(rot, pivot = starCenter) {
                drawRect(
                    color = lineColor.copy(alpha = lineColor.alpha * 0.8f),
                    topLeft = Offset(starCenter.x - starR * 0.5f, starCenter.y - starR * 0.5f),
                    size = androidx.compose.ui.geometry.Size(starR, starR),
                    style = Stroke(width = 1.2f)
                )
            }
        }

        // Delicate sweeping horizon arc
        val wave = Path().apply {
            moveTo(0f, h * 0.78f)
            cubicTo(w * 0.30f, h * 0.62f, w * 0.68f, h * 0.96f, w, h * 0.70f)
        }
        drawPath(wave, color = accentColor, style = Stroke(width = 1.5f, cap = StrokeCap.Round))

        // Subtle gold starlight dots
        val stars = listOf(
            Offset(w * 0.22f, h * 0.22f),
            Offset(w * 0.48f, h * 0.14f),
            Offset(w * 0.63f, h * 0.34f),
            Offset(w * 0.35f, h * 0.52f),
            Offset(w * 0.76f, h * 0.68f)
        )
        stars.forEach { pt ->
            drawCircle(color = lineColor, radius = 2.8f, center = pt)
        }
    }
}

/**
 * Decorative antique-gold horizontal lotus divider for editorial sections and quotes.
 */
@Composable
fun OrnamentalLotusDivider(
    modifier: Modifier = Modifier,
    color: Color = Color(0xFFC48F2A)
) {
    Canvas(modifier = modifier) {
        val midY = size.height / 2f
        val midX = size.width / 2f
        val gap = 22f
        drawLine(
            color = color.copy(alpha = 0.45f),
            start = Offset(0f, midY),
            end = Offset(midX - gap, midY),
            strokeWidth = 1.5f,
            cap = StrokeCap.Round
        )
        drawLine(
            color = color.copy(alpha = 0.45f),
            start = Offset(midX + gap, midY),
            end = Offset(size.width, midY),
            strokeWidth = 1.5f,
            cap = StrokeCap.Round
        )
        // Center diamond lotus mark
        val diamond = Path().apply {
            moveTo(midX, midY - 7f)
            lineTo(midX + 9f, midY)
            lineTo(midX, midY + 7f)
            lineTo(midX - 9f, midY)
            close()
        }
        drawPath(diamond, color = color)
        drawCircle(color = color.copy(alpha = 0.65f), radius = 2.5f, center = Offset(midX - 15f, midY))
        drawCircle(color = color.copy(alpha = 0.65f), radius = 2.5f, center = Offset(midX + 15f, midY))
    }
}
