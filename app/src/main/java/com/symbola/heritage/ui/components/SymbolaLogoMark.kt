package com.symbola.heritage.ui.components

import androidx.compose.foundation.Canvas
import androidx.compose.foundation.layout.size
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.graphics.drawscope.translate
import androidx.compose.ui.semantics.contentDescription
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.unit.dp
import kotlin.math.PI
import kotlin.math.cos
import kotlin.math.sin

/**
 * Reusable vector emblem matching Symbola's official adaptive launcher icon
 * (deep terracotta medallion, antique-gold heritage ring, lotus petals, and curved arc base).
 */
@Composable
fun SymbolaLogoMark(
    modifier: Modifier = Modifier.size(120.dp),
    showAuraRing: Boolean = false
) {
    Canvas(
        modifier = modifier.semantics {
            contentDescription = "Symbola app logo"
        }
    ) {
        val dim = size.minDimension
        val cx = size.width / 2f
        val cy = size.height / 2f

        val outerScale = if (showAuraRing) 0.76f else 1f
        val medallionRadius = (dim / 2f) * outerScale

        if (showAuraRing) {
            // Soft ambient golden aura behind the medallion
            drawCircle(
                brush = Brush.radialGradient(
                    colors = listOf(
                        Color(0xFFE5B959).copy(alpha = 0.28f),
                        Color(0xFFE5B959).copy(alpha = 0.08f),
                        Color.Transparent
                    ),
                    center = Offset(cx, cy),
                    radius = dim / 2f
                ),
                radius = dim / 2f,
                center = Offset(cx, cy)
            )

            // Delicate outer compass ring
            val auraRadius = dim * 0.46f
            drawCircle(
                color = Color(0xFFE5B959).copy(alpha = 0.36f),
                radius = auraRadius,
                center = Offset(cx, cy),
                style = Stroke(width = (dim * 0.009f).coerceAtLeast(1.2f))
            )

            // Subtle secondary dashed-feel inner ring via dots
            val dotRadius = dim * 0.422f
            for (i in 0 until 24) {
                val angle = (i * 15.0) * PI / 180.0
                val isCardinal = i % 6 == 0
                val px = cx + (cos(angle) * dotRadius).toFloat()
                val py = cy + (sin(angle) * dotRadius).toFloat()
                if (isCardinal) {
                    val d = dim * 0.022f
                    val diamond = Path().apply {
                        moveTo(px, py - d)
                        lineTo(px + d, py)
                        lineTo(px, py + d)
                        lineTo(px - d, py)
                        close()
                    }
                    drawPath(diamond, color = Color(0xFFF5D894))
                } else {
                    drawCircle(
                        color = Color(0xFFE5B959).copy(alpha = if (i % 3 == 0) 0.7f else 0.28f),
                        radius = (if (i % 3 == 0) dim * 0.009f else dim * 0.005f).coerceAtLeast(1.2f),
                        center = Offset(px, py)
                    )
                }
            }
        }

        // Base terracotta emblem circle
        drawCircle(
            brush = Brush.radialGradient(
                colors = listOf(
                    Color(0xFFA84630),
                    Color(0xFF9E3E2A),
                    Color(0xFF7B2C1C)
                ),
                center = Offset(cx - medallionRadius * 0.18f, cy - medallionRadius * 0.22f),
                radius = medallionRadius * 1.45f
            ),
            radius = medallionRadius,
            center = Offset(cx, cy)
        )

        // Subtle rim bevel around medallion
        drawCircle(
            color = Color(0xFFE5B959).copy(alpha = 0.55f),
            radius = medallionRadius - (dim * 0.006f),
            center = Offset(cx, cy),
            style = Stroke(width = (dim * 0.012f).coerceAtLeast(1.5f))
        )

        // Map the 108x108 launcher icon artwork coordinates directly inside the medallion
        val unit = (medallionRadius * 2f) / 108f
        val left = cx - 54f * unit
        val top = cy - 54f * unit

        translate(left = left, top = top) {
            fun p(x: Float, y: Float) = Offset(x * unit, y * unit)

            // Inner dark medallion depth circle
            drawCircle(
                color = Color(0xFF241713).copy(alpha = 0.34f),
                radius = 36f * unit,
                center = p(54f, 54f)
            )

            // Outer golden heritage ring
            drawCircle(
                color = Color(0xFFE5B959),
                radius = 30f * unit,
                center = p(54f, 54f),
                style = Stroke(width = 2.6f * unit)
            )

            // Center ivory lotus petal
            val centerPetal = Path().apply {
                moveTo(54f * unit, 32f * unit)
                cubicTo(61f * unit, 42f * unit, 62f * unit, 56f * unit, 54f * unit, 67f * unit)
                cubicTo(46f * unit, 56f * unit, 47f * unit, 42f * unit, 54f * unit, 32f * unit)
                close()
            }
            drawPath(centerPetal, color = Color(0xFFFAF2E4))

            // Left antique-gold lotus petal
            val leftPetal = Path().apply {
                moveTo(35f * unit, 44f * unit)
                cubicTo(44f * unit, 46f * unit, 51f * unit, 55f * unit, 52f * unit, 66f * unit)
                cubicTo(41f * unit, 63f * unit, 35f * unit, 54f * unit, 35f * unit, 44f * unit)
                close()
            }
            drawPath(leftPetal, color = Color(0xFFE5B959))

            // Right antique-gold lotus petal
            val rightPetal = Path().apply {
                moveTo(73f * unit, 44f * unit)
                cubicTo(64f * unit, 46f * unit, 57f * unit, 55f * unit, 56f * unit, 66f * unit)
                cubicTo(67f * unit, 63f * unit, 73f * unit, 54f * unit, 73f * unit, 44f * unit)
                close()
            }
            drawPath(rightPetal, color = Color(0xFFE5B959))

            // Curved ivory heritage arc base
            val arcBase = Path().apply {
                moveTo(34f * unit, 69f * unit)
                quadraticTo(54f * unit, 79f * unit, 74f * unit, 69f * unit)
            }
            drawPath(
                arcBase,
                color = Color(0xFFFAF2E4),
                style = Stroke(width = 3.2f * unit, cap = StrokeCap.Round)
            )

            // Center terracotta seed dot
            drawCircle(
                color = Color(0xFF9E3E2A),
                radius = 2.6f * unit,
                center = p(54f, 65f)
            )
        }
    }
}
