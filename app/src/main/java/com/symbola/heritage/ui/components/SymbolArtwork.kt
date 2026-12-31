package com.symbola.heritage.ui.components

import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.aspectRatio
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.geometry.CornerRadius
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Rect
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.StrokeJoin
import androidx.compose.ui.graphics.drawscope.DrawScope
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.graphics.drawscope.rotate
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import com.symbola.heritage.data.model.Category
import com.symbola.heritage.data.model.HeritageItem
import kotlin.math.PI
import kotlin.math.cos
import kotlin.math.sin

/**
 * Museum-grade bespoke geometric artwork rendered cleanly offline for every symbol,
 * tradition, and living heritage item in Symbola.
 */
@Composable
fun HeritageArtworkMedallion(
    item: HeritageItem,
    modifier: Modifier = Modifier,
    cornerRadius: Dp = 20.dp,
    circular: Boolean = false,
    showOrnamentalRing: Boolean = true
) {
    val shape = if (circular) CircleShape else RoundedCornerShape(cornerRadius)
    val bgBrush = Brush.radialGradient(
        colors = listOf(
            item.accentColor.copy(alpha = 0.22f),
            item.secondaryAccentColor.copy(alpha = 0.14f),
            item.accentColor.copy(alpha = 0.06f)
        )
    )

    Box(
        modifier = modifier
            .clip(shape)
            .background(Color(0xFF1F1916))
            .background(bgBrush),
        contentAlignment = Alignment.Center
    ) {
        Canvas(
            modifier = Modifier
                .fillMaxSize()
                .aspectRatio(1f, matchHeightConstraintsFirst = false)
                .padding(6.dp)
        ) {
            val c = center
            val r = size.minDimension * 0.44f

            // Subtle museum background aura
            drawCircle(
                brush = Brush.radialGradient(
                    colors = listOf(
                        item.accentColor.copy(alpha = 0.35f),
                        item.secondaryAccentColor.copy(alpha = 0.12f),
                        Color.Transparent
                    ),
                    center = c,
                    radius = r * 1.35f
                ),
                radius = r * 1.35f,
                center = c
            )

            if (showOrnamentalRing) {
                drawCircle(
                    color = Color(0xFFF5ECE0).copy(alpha = 0.18f),
                    radius = r * 1.04f,
                    center = c,
                    style = Stroke(width = size.minDimension * 0.012f)
                )
                drawCircle(
                    color = item.secondaryAccentColor.copy(alpha = 0.45f),
                    radius = r * 0.96f,
                    center = c,
                    style = Stroke(width = size.minDimension * 0.006f)
                )
            }

            when (item.id) {
                "lotus" -> drawLotus(c, r)
                "yin_yang" -> drawYinYang(c, r * 0.80f)
                "ankh" -> drawAnkh(c, r)
                "torii" -> drawTorii(c, r)
                "nazar" -> drawNazar(c, r * 0.82f)
                "hamsa" -> drawHamsa(c, r)
                "sankofa" -> drawSankofa(c, r)
                "triquetra" -> drawTriquetra(c, r * 0.78f)
                "koru" -> drawKoru(c, r * 0.80f)
                "dreamcatcher" -> drawDreamcatcher(c, r)
                "chakana" -> drawChakana(c, r * 0.82f)
                "ouroboros" -> drawOuroboros(c, r * 0.80f)
                "kolam_star" -> drawKolamStar(c, r * 0.84f)
                "daruma" -> drawDaruma(c, r * 0.78f)
                "eye_of_horus" -> drawEyeOfHorus(c, r * 0.85f)
                "fleur_de_lis" -> drawFleurDeLis(c, r * 0.82f)
                "enso" -> drawEnso(c, r * 0.74f)
                "mandala" -> drawMandala(c, r * 0.84f)
                "tree_of_life" -> drawTreeOfLife(c, r * 0.84f)
                "gye_nyame" -> drawGyeNyame(c, r * 0.78f)
                "scarab" -> drawScarab(c, r * 0.84f)
                "kente" -> drawKente(c, r * 0.78f)
                "kintsugi" -> drawKintsugi(c, r * 0.78f)
                "endless_knot" -> drawEndlessKnot(c, r * 0.78f)

                // Expanded Encyclopedia Symbols (Tamil, Indian, Asian, African, European & World)
                "vilakku" -> drawVilakku(c, r * 0.84f)
                "yazhi" -> drawYazhiEmblem(c, r * 0.82f)
                "bharatanatyam_mudra" -> drawMudraBloom(c, r * 0.82f)
                "thirukkural_palm" -> drawPalmLeaf(c, r * 0.82f)
                "peacock_mayura" -> drawPeacockFeather(c, r * 0.84f)
                "ashoka_chakra" -> drawDharmaWheel(c, r * 0.80f)
                "origami_crane" -> drawOrigamiCrane(c, r * 0.84f)
                "dragon_east_asia" -> drawCloudDragonEmblem(c, r * 0.82f)
                "adinkra_dwennimmen" -> drawDwennimmen(c, r * 0.80f)
                "laurel_wreath" -> drawLaurelWreath(c, r * 0.82f)
                "kaveinga_star" -> drawCompassStar(c, r * 0.84f)
                "quetzal_feather" -> drawQuetzalPlume(c, r * 0.84f)

                // Tamil Nadu Heritage (Temples, Festivals, Traditional Arts, Architecture & Symbols)
                "brihadeeswarar" -> drawCholaVimana(c, r * 0.86f)
                "meenakshi_temple" -> drawMaduraiGopuram(c, r * 0.86f)
                "pongal" -> drawPongalPot(c, r * 0.84f)
                "chithirai" -> drawTempleChariot(c, r * 0.84f)
                "tanjore_paint" -> drawTanjoreArch(c, r * 0.84f)
                "kancheevaram" -> drawKanjeevaramZari(c, r * 0.80f)
                "mahabalipuram" -> drawShoreTemple(c, r * 0.86f)
                "chettinad" -> drawAthangudiTile(c, r * 0.80f)
                "annapakshi" -> drawAnnapakshi(c, r * 0.84f)

                // Indian Culture Categories
                "bengal_tiger" -> drawBengalTiger(c, r * 0.84f)
                "banyan_tree" -> drawBanyanTree(c, r * 0.84f)
                "banarasi_silk" -> drawBanarasiBrocade(c, r * 0.80f)
                "kurta_sherwani" -> drawKurtaMotif(c, r * 0.84f)
                "masala_thali" -> drawIndianThali(c, r * 0.82f)
                "masala_chai" -> drawChaiKulhad(c, r * 0.84f)
                "sitar_raga" -> drawSitar(c, r * 0.86f)
                "tabla_rhythm" -> drawTablaPair(c, r * 0.84f)
                "kathak_dance" -> drawGhungrooSwirl(c, r * 0.82f)
                "kathakali_mask" -> drawKathakaliCrown(c, r * 0.84f)
                "onam_sadya" -> drawPookalam(c, r * 0.82f)
                "navratri_garba" -> drawDandiyaGarba(c, r * 0.84f)

                // Global Culture Country Entries
                "hanbok_korea" -> drawHanbok(c, r * 0.84f)
                "carnival_samba" -> drawCarnivalPlume(c, r * 0.84f)
                "venetian_mask" -> drawVenetianMask(c, r * 0.84f)
                "aboriginal_dot_art" -> drawDotArtSongline(c, r * 0.84f)
                "whirling_dervish" -> drawSemaSkirt(c, r * 0.84f)
                "olympic_flame" -> drawOlympicTorch(c, r * 0.86f)
                "pyramids_giza" -> drawGizaPyramids(c, r * 0.86f)
                "viking_knotwork" -> drawRunestoneKnot(c, r * 0.84f)

                // Traditions
                "diwali" -> drawDiyaLamp(c, r * 0.85f)
                "hanami" -> drawSakura(c, r * 0.82f)
                "dia_de_los_muertos" -> drawMarigoldSun(c, r * 0.82f, Color(0xFFE38219), Color(0xFFC2306E))
                "lunar_new_year" -> drawLantern(c, r * 0.84f, Color(0xFFD63031), Color(0xFFE5B959))
                "nowruz" -> drawSunburst(c, r * 0.82f, Color(0xFFE0B23A), Color(0xFF3E7D4A))
                "inti_raymi" -> drawSunburst(c, r * 0.84f, Color(0xFFE5B034), Color(0xFF9E3A2C))
                "timkat" -> drawEthiopianCross(c, r * 0.82f)
                "holi" -> drawHoliSplashes(c, r * 0.82f)
                "obon" -> drawFloatingLantern(c, r * 0.82f)
                "mid_autumn" -> drawMoonFestival(c, r * 0.82f)
                "waitangi" -> drawWaveSpiral(c, r * 0.82f, item.accentColor, item.secondaryAccentColor)
                "songkran" -> drawWaterRipple(c, r * 0.82f, Color(0xFF39B5C0), Color(0xFFF5E6C4))

                // Living Heritage
                "zellige" -> drawZelligeTile(c, r * 0.82f)
                "block_printing" -> drawBlockPrintMotif(c, r * 0.82f)
                "talavera" -> drawTalaveraRosette(c, r * 0.82f)
                "tartan" -> drawTartanWeave(c, r * 0.78f)
                "tea_ceremony" -> drawTeaBowl(c, r * 0.82f)
                "subak" -> drawTerraces(c, r * 0.82f)
                "griot" -> drawKoraMotif(c, r * 0.82f)
                "georgian_polyphony" -> drawHarmonyArcs(c, r * 0.82f)
                "persian_carpet" -> drawCarpetMedallion(c, r * 0.82f)
                "kyoto_machiya" -> drawLatticeScreen(c, r * 0.82f)

                else -> {
                    when (item.category) {
                        Category.SYMBOL, Category.RELIGION -> drawMandala(c, r * 0.8f)
                        Category.TRADITION, Category.TRADITIONAL_ART ->
                            drawSunburst(c, r * 0.8f, item.accentColor, item.secondaryAccentColor)
                        Category.HERITAGE, Category.HISTORY, Category.MONUMENTS ->
                            drawZelligeTile(c, r * 0.8f)
                    }
                }
            }
        }
    }
}

private fun DrawScope.drawLotus(c: Offset, r: Float) {
    val petalGold = Color(0xFFE5B959)
    val petalPink = Color(0xFFE07A8E)
    val petalCream = Color(0xFFF7E7E1)

    // Back petals
    for (angle in listOf(-62f, -32f, 0f, 32f, 62f)) {
        rotate(angle, pivot = Offset(c.x, c.y + r * 0.32f)) {
            val path = Path().apply {
                moveTo(c.x, c.y + r * 0.32f)
                cubicTo(c.x - r * 0.28f, c.y - r * 0.05f, c.x - r * 0.16f, c.y - r * 0.45f, c.x, c.y - r * 0.52f)
                cubicTo(c.x + r * 0.16f, c.y - r * 0.45f, c.x + r * 0.28f, c.y - r * 0.05f, c.x, c.y + r * 0.32f)
                close()
            }
            drawPath(path, color = petalPink.copy(alpha = 0.85f))
            drawPath(path, color = petalGold.copy(alpha = 0.7f), style = Stroke(width = r * 0.03f))
        }
    }
    // Inner glowing petals
    for (angle in listOf(-24f, 0f, 24f)) {
        rotate(angle, pivot = Offset(c.x, c.y + r * 0.28f)) {
            val path = Path().apply {
                moveTo(c.x, c.y + r * 0.28f)
                cubicTo(c.x - r * 0.18f, c.y + r * 0.02f, c.x - r * 0.12f, c.y - r * 0.30f, c.x, c.y - r * 0.38f)
                cubicTo(c.x + r * 0.12f, c.y - r * 0.30f, c.x + r * 0.18f, c.y + r * 0.02f, c.x, c.y + r * 0.28f)
                close()
            }
            drawPath(path, color = petalCream.copy(alpha = 0.92f))
            drawPath(path, color = petalPink.copy(alpha = 0.6f), style = Stroke(width = r * 0.022f))
        }
    }
    // Base ripple arc
    drawArc(
        color = petalGold.copy(alpha = 0.8f),
        startAngle = 15f,
        sweepAngle = 150f,
        useCenter = false,
        topLeft = Offset(c.x - r * 0.56f, c.y + r * 0.18f),
        size = Size(r * 1.12f, r * 0.30f),
        style = Stroke(width = r * 0.045f, cap = StrokeCap.Round)
    )
    drawCircle(color = petalGold, radius = r * 0.07f, center = Offset(c.x, c.y + r * 0.25f))
}

private fun DrawScope.drawYinYang(c: Offset, r: Float) {
    val light = Color(0xFFF6EFE2)
    val dark = Color(0xFF1A1614)
    val rect = Rect(c.x - r, c.y - r, c.x + r, c.y + r)

    // Full light circle
    drawCircle(color = light, radius = r, center = c)
    // Dark left semicircle
    drawArc(color = dark, startAngle = 90f, sweepAngle = 180f, useCenter = true, topLeft = rect.topLeft, size = rect.size)
    // Top light inner circle
    drawCircle(color = light, radius = r * 0.5f, center = Offset(c.x, c.y - r * 0.5f))
    // Bottom dark inner circle
    drawCircle(color = dark, radius = r * 0.5f, center = Offset(c.x, c.y + r * 0.5f))
    // Opposite dots
    drawCircle(color = dark, radius = r * 0.16f, center = Offset(c.x, c.y - r * 0.5f))
    drawCircle(color = light, radius = r * 0.16f, center = Offset(c.x, c.y + r * 0.5f))
    // Outer antique gold rim
    drawCircle(color = Color(0xFFD5A644), radius = r, center = c, style = Stroke(width = r * 0.06f))
}

private fun DrawScope.drawAnkh(c: Offset, r: Float) {
    val gold = Color(0xFFE5B959)
    val stroke = r * 0.16f

    // Loop at top
    val loop = Path().apply {
        moveTo(c.x, c.y - r * 0.08f)
        cubicTo(c.x - r * 0.36f, c.y - r * 0.32f, c.x - r * 0.34f, c.y - r * 0.78f, c.x, c.y - r * 0.78f)
        cubicTo(c.x + r * 0.34f, c.y - r * 0.78f, c.x + r * 0.36f, c.y - r * 0.32f, c.x, c.y - r * 0.08f)
        close()
    }
    drawPath(loop, color = gold, style = Stroke(width = stroke, join = StrokeJoin.Round, cap = StrokeCap.Round))
    // Crossbar
    drawLine(gold, Offset(c.x - r * 0.44f, c.y - r * 0.04f), Offset(c.x + r * 0.44f, c.y - r * 0.04f), strokeWidth = stroke, cap = StrokeCap.Round)
    // Vertical stem
    drawLine(gold, Offset(c.x, c.y - r * 0.04f), Offset(c.x, c.y + r * 0.76f), strokeWidth = stroke, cap = StrokeCap.Round)
    // Subtle inner highlight
    drawLine(Color(0xFFFAF2DC).copy(alpha = 0.55f), Offset(c.x - r * 0.32f, c.y - r * 0.04f), Offset(c.x + r * 0.32f, c.y - r * 0.04f), strokeWidth = stroke * 0.18f, cap = StrokeCap.Round)
}

private fun DrawScope.drawTorii(c: Offset, r: Float) {
    val vermilion = Color(0xFFD94333)
    val darkBeam = Color(0xFF1E1916)
    val gold = Color(0xFFE5B959)

    // Two pillars
    drawLine(vermilion, Offset(c.x - r * 0.40f, c.y - r * 0.32f), Offset(c.x - r * 0.44f, c.y + r * 0.68f), strokeWidth = r * 0.15f, cap = StrokeCap.Round)
    drawLine(vermilion, Offset(c.x + r * 0.40f, c.y - r * 0.32f), Offset(c.x + r * 0.44f, c.y + r * 0.68f), strokeWidth = r * 0.15f, cap = StrokeCap.Round)
    // Base stones
    drawRoundRect(darkBeam, Offset(c.x - r * 0.54f, c.y + r * 0.56f), Size(r * 0.22f, r * 0.16f), CornerRadius(r * 0.04f))
    drawRoundRect(darkBeam, Offset(c.x + r * 0.32f, c.y + r * 0.56f), Size(r * 0.22f, r * 0.16f), CornerRadius(r * 0.04f))
    // Lower tie beam (nuki)
    drawLine(vermilion, Offset(c.x - r * 0.68f, c.y - r * 0.08f), Offset(c.x + r * 0.68f, c.y - r * 0.08f), strokeWidth = r * 0.11f, cap = StrokeCap.Round)
    // Curved top lintel (kasagi)
    val kasagi = Path().apply {
        moveTo(c.x - r * 0.80f, c.y - r * 0.42f)
        quadraticTo(c.x, c.y - r * 0.26f, c.x + r * 0.80f, c.y - r * 0.42f)
    }
    drawPath(kasagi, color = vermilion, style = Stroke(width = r * 0.16f, cap = StrokeCap.Round))
    drawPath(
        Path().apply {
            moveTo(c.x - r * 0.83f, c.y - r * 0.48f)
            quadraticTo(c.x, c.y - r * 0.33f, c.x + r * 0.83f, c.y - r * 0.48f)
        },
        color = darkBeam,
        style = Stroke(width = r * 0.07f, cap = StrokeCap.Round)
    )
    // Center tablet (gakuzuka)
    drawRoundRect(darkBeam, Offset(c.x - r * 0.10f, c.y - r * 0.30f), Size(r * 0.20f, r * 0.22f), CornerRadius(r * 0.03f))
    drawCircle(gold, radius = r * 0.04f, center = Offset(c.x, c.y - r * 0.19f))
}

private fun DrawScope.drawNazar(c: Offset, r: Float) {
    drawCircle(color = Color(0xFF14468E), radius = r, center = c)
    drawCircle(color = Color(0xFFF6F2EA), radius = r * 0.68f, center = c)
    drawCircle(color = Color(0xFF2FB4D6), radius = r * 0.44f, center = c)
    drawCircle(color = Color(0xFF12161D), radius = r * 0.22f, center = c)
    // Glass glint highlight
    drawCircle(color = Color.White.copy(alpha = 0.85f), radius = r * 0.08f, center = Offset(c.x - r * 0.18f, c.y - r * 0.18f))
    drawCircle(color = Color(0xFFE5B959).copy(alpha = 0.55f), radius = r, center = c, style = Stroke(width = r * 0.05f))
}

private fun DrawScope.drawHamsa(c: Offset, r: Float) {
    val teal = Color(0xFF2FA3A0)
    val gold = Color(0xFFE5B959)
    // Palm
    drawRoundRect(
        color = teal,
        topLeft = Offset(c.x - r * 0.34f, c.y - r * 0.08f),
        size = Size(r * 0.68f, r * 0.64f),
        cornerRadius = CornerRadius(r * 0.26f)
    )
    // Center 3 fingers
    val fingerSpecs = listOf(
        Triple(-0.22f, -0.58f, 0.56f),
        Triple(0f, -0.72f, 0.68f),
        Triple(0.22f, -0.58f, 0.56f)
    )
    fingerSpecs.forEach { (dx, topY, height) ->
        drawRoundRect(
            color = teal,
            topLeft = Offset(c.x + r * dx - r * 0.085f, c.y + r * topY),
            size = Size(r * 0.17f, r * height),
            cornerRadius = CornerRadius(r * 0.09f)
        )
    }
    // Symmetrical side thumbs
    for (dir in listOf(-1f, 1f)) {
        rotate(dir * 38f, pivot = Offset(c.x + dir * r * 0.34f, c.y + r * 0.16f)) {
            drawRoundRect(
                color = teal,
                topLeft = Offset(c.x + dir * r * 0.34f - r * 0.08f, c.y - r * 0.22f),
                size = Size(r * 0.16f, r * 0.42f),
                cornerRadius = CornerRadius(r * 0.08f)
            )
        }
    }
    // Gold outline accent & inner eye
    val eye = Path().apply {
        moveTo(c.x - r * 0.22f, c.y + r * 0.22f)
        quadraticTo(c.x, c.y + r * 0.02f, c.x + r * 0.22f, c.y + r * 0.22f)
        quadraticTo(c.x, c.y + r * 0.42f, c.x - r * 0.22f, c.y + r * 0.22f)
        close()
    }
    drawPath(eye, color = Color(0xFFF7F2E8))
    drawCircle(color = Color(0xFF1A4678), radius = r * 0.10f, center = Offset(c.x, c.y + r * 0.22f))
    drawCircle(color = gold, radius = r * 0.04f, center = Offset(c.x, c.y + r * 0.22f))
}

private fun DrawScope.drawSankofa(c: Offset, r: Float) {
    val gold = Color(0xFFE5B34A)
    val stroke = r * 0.11f

    // Stylized iconic Adinkra heart-spiral Sankofa
    val path = Path().apply {
        moveTo(c.x, c.y + r * 0.62f)
        cubicTo(c.x - r * 0.65f, c.y + r * 0.18f, c.x - r * 0.72f, c.y - r * 0.56f, c.x - r * 0.30f, c.y - r * 0.58f)
        cubicTo(c.x - r * 0.04f, c.y - r * 0.60f, c.x - r * 0.02f, c.y - r * 0.22f, c.x - r * 0.22f, c.y - r * 0.18f)
        moveTo(c.x, c.y + r * 0.62f)
        cubicTo(c.x + r * 0.65f, c.y + r * 0.18f, c.x + r * 0.72f, c.y - r * 0.56f, c.x + r * 0.30f, c.y - r * 0.58f)
        cubicTo(c.x + r * 0.04f, c.y - r * 0.60f, c.x + r * 0.02f, c.y - r * 0.22f, c.x + r * 0.22f, c.y - r * 0.18f)
    }
    drawPath(path, color = gold, style = Stroke(width = stroke, cap = StrokeCap.Round, join = StrokeJoin.Round))
    drawCircle(color = gold, radius = r * 0.10f, center = Offset(c.x - r * 0.26f, c.y - r * 0.24f))
    drawCircle(color = gold, radius = r * 0.10f, center = Offset(c.x + r * 0.26f, c.y - r * 0.24f))
    // Inner ancestral spine
    drawLine(Color(0xFFFAF1DF), Offset(c.x, c.y + r * 0.52f), Offset(c.x, c.y - r * 0.16f), strokeWidth = stroke * 0.55f, cap = StrokeCap.Round)
    drawCircle(Color(0xFFFAF1DF), radius = r * 0.08f, center = Offset(c.x, c.y - r * 0.24f))
}

private fun DrawScope.drawTriquetra(c: Offset, r: Float) {
    val emerald = Color(0xFF5DA889)
    val gold = Color(0xFFE5B959)
    val stroke = r * 0.12f

    // Center infinity circle
    drawCircle(color = gold.copy(alpha = 0.85f), radius = r * 0.52f, center = c, style = Stroke(width = stroke * 0.65f))
    for (angle in listOf(0f, 120f, 240f)) {
        rotate(angle, pivot = c) {
            val petal = Path().apply {
                moveTo(c.x, c.y - r * 0.90f)
                quadraticTo(c.x + r * 0.44f, c.y - r * 0.12f, c.x, c.y + r * 0.34f)
                quadraticTo(c.x - r * 0.44f, c.y - r * 0.12f, c.x, c.y - r * 0.90f)
                close()
            }
            drawPath(petal, color = emerald, style = Stroke(width = stroke, join = StrokeJoin.Round))
        }
    }
}

private fun DrawScope.drawKoru(c: Offset, r: Float) {
    val jade = Color(0xFF4BB894)
    val ivory = Color(0xFFF3ECE1)
    val spiral = Path()
    val steps = 110
    for (i in 0..steps) {
        val t = i.toFloat() / steps
        val angle = t * 2.95f * PI.toFloat() - PI.toFloat() * 0.65f
        val rad = r * (0.06f + 0.84f * t)
        val x = c.x + cos(angle) * rad * 0.95f
        val y = c.y + sin(angle) * rad * 0.95f
        if (i == 0) spiral.moveTo(x, y) else spiral.lineTo(x, y)
    }
    drawPath(spiral, color = jade, style = Stroke(width = r * 0.16f, cap = StrokeCap.Round))
    drawPath(spiral, color = ivory.copy(alpha = 0.5f), style = Stroke(width = r * 0.04f, cap = StrokeCap.Round))
    drawCircle(color = ivory, radius = r * 0.14f, center = Offset(c.x - r * 0.02f, c.y - r * 0.06f))
}

private fun DrawScope.drawDreamcatcher(c: Offset, r: Float) {
    val wood = Color(0xFFC9915A)
    val web = Color(0xFFF2E8D8).copy(alpha = 0.85f)
    val hoopCenter = Offset(c.x, c.y - r * 0.14f)
    val hr = r * 0.58f

    // Hanging feathers
    for (dx in listOf(-0.34f, 0f, 0.34f)) {
        val topY = hoopCenter.y + hr * (if (dx == 0f) 1.0f else 0.88f)
        val bottomY = c.y + r * (if (dx == 0f) 0.92f else 0.78f)
        drawLine(wood, Offset(c.x + r * dx, topY), Offset(c.x + r * dx, bottomY), strokeWidth = r * 0.03f)
        val feather = Path().apply {
            moveTo(c.x + r * dx, topY + r * 0.12f)
            quadraticTo(c.x + r * (dx - 0.10f), (topY + bottomY) * 0.55f, c.x + r * dx, bottomY)
            quadraticTo(c.x + r * (dx + 0.10f), (topY + bottomY) * 0.55f, c.x + r * dx, topY + r * 0.12f)
        }
        drawPath(feather, color = if (dx == 0f) Color(0xFF9E3E2A) else Color(0xFFD9B88C))
    }

    // Hoop
    drawCircle(color = wood, radius = hr, center = hoopCenter, style = Stroke(width = r * 0.09f))
    // Woven web star
    val points = (0 until 8).map { i ->
        val a = i * PI.toFloat() / 4f
        Offset(hoopCenter.x + cos(a) * hr, hoopCenter.y + sin(a) * hr)
    }
    for (i in 0 until 8) {
        drawLine(web, points[i], points[(i + 3) % 8], strokeWidth = r * 0.022f)
    }
    drawCircle(color = Color(0xFFE5B959), radius = r * 0.09f, center = hoopCenter)
}

private fun DrawScope.drawChakana(c: Offset, r: Float) {
    val gold = Color(0xFFE5B03B)
    val plum = Color(0xFF9C4B68)
    val step = r * 0.28f
    val path = Path().apply {
        moveTo(c.x - step, c.y - step * 3)
        lineTo(c.x + step, c.y - step * 3)
        lineTo(c.x + step, c.y - step * 2)
        lineTo(c.x + step * 2, c.y - step * 2)
        lineTo(c.x + step * 2, c.y - step)
        lineTo(c.x + step * 3, c.y - step)
        lineTo(c.x + step * 3, c.y + step)
        lineTo(c.x + step * 2, c.y + step)
        lineTo(c.x + step * 2, c.y + step * 2)
        lineTo(c.x + step, c.y + step * 2)
        lineTo(c.x + step, c.y + step * 3)
        lineTo(c.x - step, c.y + step * 3)
        lineTo(c.x - step, c.y + step * 2)
        lineTo(c.x - step * 2, c.y + step * 2)
        lineTo(c.x - step * 2, c.y + step)
        lineTo(c.x - step * 3, c.y + step)
        lineTo(c.x - step * 3, c.y - step)
        lineTo(c.x - step * 2, c.y - step)
        lineTo(c.x - step * 2, c.y - step * 2)
        lineTo(c.x - step, c.y - step * 2)
        close()
    }
    drawPath(path, color = plum)
    drawPath(path, color = gold, style = Stroke(width = r * 0.06f, join = StrokeJoin.Round))
    drawCircle(color = Color(0xFF1F1916), radius = step * 0.72f, center = c)
    drawCircle(color = gold, radius = step * 0.72f, center = c, style = Stroke(width = r * 0.05f))
}

private fun DrawScope.drawOuroboros(c: Offset, r: Float) {
    val jade = Color(0xFF56A18E)
    val gold = Color(0xFFE5B959)
    drawArc(
        color = jade,
        startAngle = -75f,
        sweepAngle = 335f,
        useCenter = false,
        topLeft = Offset(c.x - r * 0.72f, c.y - r * 0.72f),
        size = Size(r * 1.44f, r * 1.44f),
        style = Stroke(width = r * 0.22f, cap = StrokeCap.Round)
    )
    // Scale ticks around body
    for (i in 0 until 12) {
        val a = (i * 30f - 60f) * PI.toFloat() / 180f
        drawCircle(
            color = gold.copy(alpha = 0.8f),
            radius = r * 0.04f,
            center = Offset(c.x + cos(a) * r * 0.72f, c.y + sin(a) * r * 0.72f)
        )
    }
    // Head meeting tail
    drawCircle(color = gold, radius = r * 0.14f, center = Offset(c.x + r * 0.06f, c.y - r * 0.71f))
    drawCircle(color = Color(0xFF1E1916), radius = r * 0.04f, center = Offset(c.x + r * 0.02f, c.y - r * 0.74f))
}

private fun DrawScope.drawKolamStar(c: Offset, r: Float) {
    val marigold = Color(0xFFEB9A2A)
    val cream = Color(0xFFFAF2E4)
    val rose = Color(0xFFD9534F)

    for (i in 0 until 8) {
        rotate(i * 45f, pivot = c) {
            val petal = Path().apply {
                moveTo(c.x, c.y - r * 0.86f)
                quadraticTo(c.x + r * 0.24f, c.y - r * 0.30f, c.x, c.y)
                quadraticTo(c.x - r * 0.24f, c.y - r * 0.30f, c.x, c.y - r * 0.86f)
            }
            drawPath(petal, color = if (i % 2 == 0) marigold else rose.copy(alpha = 0.9f))
            drawPath(petal, color = cream, style = Stroke(width = r * 0.03f))
            // Kolam pulli dot
            drawCircle(cream, radius = r * 0.045f, center = Offset(c.x, c.y - r * 0.56f))
        }
    }
    drawCircle(color = cream, radius = r * 0.16f, center = c)
    drawCircle(color = rose, radius = r * 0.09f, center = c)
}

private fun DrawScope.drawDaruma(c: Offset, r: Float) {
    val crimson = Color(0xFFCC332E)
    val cream = Color(0xFFF6E8D2)
    val gold = Color(0xFFE5B959)
    val ink = Color(0xFF1F1A17)

    // Round body
    drawCircle(color = crimson, radius = r * 0.82f, center = c)
    // Gold belly bands
    drawArc(gold, 40f, 100f, false, Offset(c.x - r * 0.62f, c.y + r * 0.06f), Size(r * 1.24f, r * 0.72f), style = Stroke(r * 0.07f, cap = StrokeCap.Round))
    // Face oval
    drawOval(color = cream, topLeft = Offset(c.x - r * 0.52f, c.y - r * 0.54f), size = Size(r * 1.04f, r * 0.66f))
    // Bold crane eyebrows
    drawLine(ink, Offset(c.x - r * 0.40f, c.y - r * 0.34f), Offset(c.x - r * 0.10f, c.y - r * 0.40f), strokeWidth = r * 0.08f, cap = StrokeCap.Round)
    drawLine(ink, Offset(c.x + r * 0.40f, c.y - r * 0.34f), Offset(c.x + r * 0.10f, c.y - r * 0.40f), strokeWidth = r * 0.08f, cap = StrokeCap.Round)
    // One painted eye (pledge made!), one open white eye
    drawCircle(color = ink, radius = r * 0.12f, center = Offset(c.x - r * 0.23f, c.y - r * 0.18f))
    drawCircle(color = Color.White, radius = r * 0.12f, center = Offset(c.x + r * 0.23f, c.y - r * 0.18f))
    drawCircle(color = ink, radius = r * 0.12f, center = Offset(c.x + r * 0.23f, c.y - r * 0.18f), style = Stroke(r * 0.03f))
    // Determined mouth
    drawArc(ink, 200f, 140f, false, Offset(c.x - r * 0.18f, c.y - r * 0.05f), Size(r * 0.36f, r * 0.18f), style = Stroke(r * 0.045f, cap = StrokeCap.Round))
}

private fun DrawScope.drawEyeOfHorus(c: Offset, r: Float) {
    val gold = Color(0xFFE5B959)
    val teal = Color(0xFF39A2A6)
    val ink = Color(0xFFF6EFE2)

    // Eyebrow arch
    drawPath(
        Path().apply {
            moveTo(c.x - r * 0.68f, c.y - r * 0.26f)
            quadraticTo(c.x, c.y - r * 0.68f, c.x + r * 0.72f, c.y - r * 0.22f)
        },
        color = gold,
        style = Stroke(width = r * 0.10f, cap = StrokeCap.Round)
    )
    // Eye almond
    val eye = Path().apply {
        moveTo(c.x - r * 0.62f, c.y - r * 0.04f)
        quadraticTo(c.x, c.y - r * 0.44f, c.x + r * 0.68f, c.y - r * 0.04f)
        quadraticTo(c.x, c.y + r * 0.30f, c.x - r * 0.62f, c.y - r * 0.04f)
        close()
    }
    drawPath(eye, color = ink)
    drawPath(eye, color = gold, style = Stroke(width = r * 0.06f))
    drawCircle(color = teal, radius = r * 0.17f, center = Offset(c.x, c.y - r * 0.04f))
    drawCircle(color = Color(0xFF1A1614), radius = r * 0.09f, center = Offset(c.x, c.y - r * 0.04f))
    // Falcon vertical teardrop
    drawLine(gold, Offset(c.x - r * 0.08f, c.y + r * 0.16f), Offset(c.x - r * 0.14f, c.y + r * 0.64f), strokeWidth = r * 0.08f, cap = StrokeCap.Round)
    // Falcon spiral curl
    drawPath(
        Path().apply {
            moveTo(c.x + r * 0.14f, c.y + r * 0.16f)
            quadraticTo(c.x + r * 0.48f, c.y + r * 0.38f, c.x + r * 0.26f, c.y + r * 0.58f)
            quadraticTo(c.x + r * 0.08f, c.y + r * 0.64f, c.x + r * 0.10f, c.y + r * 0.48f)
        },
        color = gold,
        style = Stroke(width = r * 0.07f, cap = StrokeCap.Round)
    )
}

private fun DrawScope.drawFleurDeLis(c: Offset, r: Float) {
    val gold = Color(0xFFE5B959)
    // Center spear petal
    val centerPetal = Path().apply {
        moveTo(c.x, c.y - r * 0.86f)
        cubicTo(c.x + r * 0.28f, c.y - r * 0.32f, c.x + r * 0.22f, c.y + r * 0.08f, c.x, c.y + r * 0.22f)
        cubicTo(c.x - r * 0.22f, c.y + r * 0.08f, c.x - r * 0.28f, c.y - r * 0.32f, c.x, c.y - r * 0.86f)
        close()
    }
    drawPath(centerPetal, color = gold)
    // Side curling petals
    for (dir in listOf(-1f, 1f)) {
        val side = Path().apply {
            moveTo(c.x, c.y + r * 0.18f)
            cubicTo(c.x + dir * r * 0.18f, c.y - r * 0.34f, c.x + dir * r * 0.72f, c.y - r * 0.44f, c.x + dir * r * 0.60f, c.y + r * 0.06f)
            cubicTo(c.x + dir * r * 0.54f, c.y + r * 0.24f, c.x + dir * r * 0.22f, c.y + r * 0.14f, c.x, c.y + r * 0.18f)
            close()
        }
        drawPath(side, color = gold)
    }
    // Horizontal clasp & lower base
    drawRoundRect(color = Color(0xFFFAF1DF), topLeft = Offset(c.x - r * 0.42f, c.y + r * 0.14f), size = Size(r * 0.84f, r * 0.14f), cornerRadius = CornerRadius(r * 0.06f))
    val base = Path().apply {
        moveTo(c.x - r * 0.16f, c.y + r * 0.28f)
        lineTo(c.x + r * 0.16f, c.y + r * 0.28f)
        lineTo(c.x, c.y + r * 0.78f)
        close()
    }
    drawPath(base, color = gold)
}

private fun DrawScope.drawEnso(c: Offset, r: Float) {
    val brushInk = Color(0xFFF3ECE1)
    drawArc(
        color = brushInk,
        startAngle = 38f,
        sweepAngle = 315f,
        useCenter = false,
        topLeft = Offset(c.x - r * 0.78f, c.y - r * 0.78f),
        size = Size(r * 1.56f, r * 1.56f),
        style = Stroke(width = r * 0.24f, cap = StrokeCap.Round)
    )
    // Secondary dry-brush trail
    drawArc(
        color = brushInk.copy(alpha = 0.35f),
        startAngle = 22f,
        sweepAngle = 335f,
        useCenter = false,
        topLeft = Offset(c.x - r * 0.82f, c.y - r * 0.82f),
        size = Size(r * 1.64f, r * 1.64f),
        style = Stroke(width = r * 0.05f, cap = StrokeCap.Round)
    )
    // Red hanko artist seal
    drawRoundRect(
        color = Color(0xFFCE4135),
        topLeft = Offset(c.x + r * 0.38f, c.y + r * 0.36f),
        size = Size(r * 0.22f, r * 0.22f),
        cornerRadius = CornerRadius(r * 0.03f)
    )
}

private fun DrawScope.drawMandala(c: Offset, r: Float) {
    val gold = Color(0xFFE5B959)
    val blue = Color(0xFF4F88C6)
    val crimson = Color(0xFFC94B43)
    val cream = Color(0xFFF7EFE2)

    drawCircle(color = blue.copy(alpha = 0.55f), radius = r * 0.88f, center = c)
    for (i in 0 until 12) {
        rotate(i * 30f, pivot = c) {
            val petal = Path().apply {
                moveTo(c.x, c.y - r * 0.84f)
                quadraticTo(c.x + r * 0.20f, c.y - r * 0.50f, c.x, c.y - r * 0.24f)
                quadraticTo(c.x - r * 0.20f, c.y - r * 0.50f, c.x, c.y - r * 0.84f)
            }
            drawPath(petal, color = if (i % 2 == 0) gold else crimson)
            drawPath(petal, color = cream.copy(alpha = 0.7f), style = Stroke(width = r * 0.02f))
        }
    }
    drawCircle(color = cream, radius = r * 0.36f, center = c, style = Stroke(width = r * 0.035f))
    drawCircle(color = crimson, radius = r * 0.24f, center = c)
    drawCircle(color = gold, radius = r * 0.11f, center = c)
}

private fun DrawScope.drawTreeOfLife(c: Offset, r: Float) {
    val canopy = Color(0xFF56A874)
    val bark = Color(0xFFD0A06A)
    val gold = Color(0xFFE5B959)

    // Outer circle
    drawCircle(color = gold.copy(alpha = 0.85f), radius = r * 0.84f, center = c, style = Stroke(width = r * 0.06f))
    // Trunk
    drawLine(bark, Offset(c.x, c.y + r * 0.44f), Offset(c.x, c.y - r * 0.22f), strokeWidth = r * 0.13f, cap = StrokeCap.Round)
    // Branches
    for (angle in listOf(-52f, -26f, 0f, 26f, 52f)) {
        val rad = (angle - 90f) * PI.toFloat() / 180f
        val end = Offset(c.x + cos(rad) * r * 0.56f, c.y - r * 0.06f + sin(rad) * r * 0.56f)
        drawLine(bark, Offset(c.x, c.y - r * 0.08f), end, strokeWidth = r * 0.055f, cap = StrokeCap.Round)
        drawCircle(color = canopy, radius = r * 0.16f, center = end)
    }
    // Roots
    for (angle in listOf(45f, 90f, 135f)) {
        val rad = angle * PI.toFloat() / 180f
        drawLine(bark, Offset(c.x, c.y + r * 0.34f), Offset(c.x + cos(rad) * r * 0.42f, c.y + r * 0.34f + sin(rad) * r * 0.38f), strokeWidth = r * 0.05f, cap = StrokeCap.Round)
    }
}

private fun DrawScope.drawGyeNyame(c: Offset, r: Float) {
    val gold = Color(0xFFE5B34A)
    val stroke = r * 0.12f

    // Iconic symmetrical twin-horn curved emblem
    for (dir in listOf(-1f, 1f)) {
        val curve = Path().apply {
            moveTo(c.x, c.y + dir * r * 0.10f)
            cubicTo(c.x - dir * r * 0.68f, c.y + dir * r * 0.08f, c.x - dir * r * 0.68f, c.y + dir * r * 0.72f, c.x, c.y + dir * r * 0.72f)
            cubicTo(c.x + dir * r * 0.58f, c.y + dir * r * 0.72f, c.x + dir * r * 0.58f, c.y + dir * r * 0.24f, c.x + dir * r * 0.24f, c.y + dir * r * 0.28f)
        }
        drawPath(curve, color = gold, style = Stroke(width = stroke, cap = StrokeCap.Round))
    }
    drawCircle(color = Color(0xFFFAF1DF), radius = r * 0.11f, center = c)
}

private fun DrawScope.drawScarab(c: Offset, r: Float) {
    val gold = Color(0xFFE5B959)
    val teal = Color(0xFF39A2A6)

    // Spread falcon wings
    for (dir in listOf(-1f, 1f)) {
        val wing = Path().apply {
            moveTo(c.x + dir * r * 0.16f, c.y - r * 0.06f)
            quadraticTo(c.x + dir * r * 0.72f, c.y - r * 0.34f, c.x + dir * r * 0.88f, c.y - r * 0.04f)
            quadraticTo(c.x + dir * r * 0.62f, c.y + r * 0.22f, c.x + dir * r * 0.16f, c.y + r * 0.16f)
            close()
        }
        drawPath(wing, color = teal)
        drawPath(wing, color = gold, style = Stroke(width = r * 0.04f))
    }
    // Solar disc above
    drawCircle(color = Color(0xFFE07B5F), radius = r * 0.18f, center = Offset(c.x, c.y - r * 0.52f))
    // Golden beetle body
    drawOval(color = gold, topLeft = Offset(c.x - r * 0.20f, c.y - r * 0.26f), size = Size(r * 0.40f, r * 0.64f))
    drawLine(Color(0xFF1F1916), Offset(c.x, c.y - r * 0.04f), Offset(c.x, c.y + r * 0.34f), strokeWidth = r * 0.04f)
}

private fun DrawScope.drawKente(c: Offset, r: Float) {
    val colors = listOf(Color(0xFFD99E26), Color(0xFF2B6F4B), Color(0xFFA62F2B), Color(0xFF1E4273))
    val left = c.x - r * 0.76f
    val top = c.y - r * 0.76f
    val cell = r * 1.52f / 4f
    for (row in 0 until 4) {
        for (col in 0 until 4) {
            drawRect(
                color = colors[(row + col) % colors.size],
                topLeft = Offset(left + col * cell, top + row * cell),
                size = Size(cell, cell)
            )
            // Alternating weave bars
            drawLine(
                color = Color(0xFF1A1614).copy(alpha = 0.55f),
                start = Offset(left + col * cell, top + row * cell + cell * 0.5f),
                end = Offset(left + (col + 1) * cell, top + row * cell + cell * 0.5f),
                strokeWidth = cell * 0.12f
            )
        }
    }
    drawRect(color = Color(0xFFE5B959), topLeft = Offset(left, top), size = Size(r * 1.52f, r * 1.52f), style = Stroke(r * 0.06f))
}

private fun DrawScope.drawKintsugi(c: Offset, r: Float) {
    val glaze = Color(0xFF6B8A82)
    val gold = Color(0xFFE6B84C)
    drawCircle(color = glaze, radius = r * 0.80f, center = c)
    // Golden seam network
    val crack = Path().apply {
        moveTo(c.x - r * 0.72f, c.y - r * 0.34f)
        lineTo(c.x - r * 0.18f, c.y - r * 0.08f)
        lineTo(c.x + r * 0.14f, c.y + r * 0.18f)
        lineTo(c.x + r * 0.68f, c.y + r * 0.42f)
        moveTo(c.x - r * 0.18f, c.y - r * 0.08f)
        lineTo(c.x + r * 0.28f, c.y - r * 0.68f)
        moveTo(c.x + r * 0.14f, c.y + r * 0.18f)
        lineTo(c.x - r * 0.22f, c.y + r * 0.74f)
    }
    drawPath(crack, color = gold, style = Stroke(width = r * 0.09f, cap = StrokeCap.Round, join = StrokeJoin.Round))
    drawPath(crack, color = Color(0xFFFFF2C8).copy(alpha = 0.7f), style = Stroke(width = r * 0.025f, cap = StrokeCap.Round, join = StrokeJoin.Round))
}

private fun DrawScope.drawEndlessKnot(c: Offset, r: Float) {
    val gold = Color(0xFFE5B34A)
    val crimson = Color(0xFFB84336)
    rotate(45f, pivot = c) {
        val w = r * 0.82f
        val stroke = r * 0.10f
        drawRoundRect(crimson, Offset(c.x - w, c.y - w * 0.42f), Size(w * 2, w * 0.84f), CornerRadius(r * 0.20f), style = Stroke(stroke))
        drawRoundRect(gold, Offset(c.x - w * 0.42f, c.y - w), Size(w * 0.84f, w * 2), CornerRadius(r * 0.20f), style = Stroke(stroke))
        drawRoundRect(Color(0xFFFAF1DF), Offset(c.x - w * 0.34f, c.y - w * 0.34f), Size(w * 0.68f, w * 0.68f), CornerRadius(r * 0.14f), style = Stroke(stroke * 0.6f))
    }
}

// --- Traditions & Living Heritage bespoke motifs ---

private fun DrawScope.drawDiyaLamp(c: Offset, r: Float) {
    val flameOuter = Color(0xFFF39C12)
    val flameCore = Color(0xFFFFF2B2)
    val clay = Color(0xFFC0512D)
    val gold = Color(0xFFE5B959)

    // Radiance rings
    drawCircle(flameOuter.copy(alpha = 0.20f), radius = r * 0.68f, center = Offset(c.x, c.y - r * 0.18f))
    // Flame
    val flame = Path().apply {
        moveTo(c.x, c.y - r * 0.68f)
        cubicTo(c.x + r * 0.28f, c.y - r * 0.24f, c.x + r * 0.22f, c.y + r * 0.08f, c.x, c.y + r * 0.12f)
        cubicTo(c.x - r * 0.22f, c.y + r * 0.08f, c.x - r * 0.28f, c.y - r * 0.24f, c.x, c.y - r * 0.68f)
        close()
    }
    drawPath(flame, color = flameOuter)
    drawCircle(flameCore, radius = r * 0.10f, center = Offset(c.x, c.y - r * 0.08f))
    // Clay vessel
    drawArc(clay, 0f, 180f, true, Offset(c.x - r * 0.62f, c.y - r * 0.02f), Size(r * 1.24f, r * 0.86f))
    drawArc(gold, 10f, 160f, false, Offset(c.x - r * 0.54f, c.y + r * 0.10f), Size(r * 1.08f, r * 0.54f), style = Stroke(r * 0.05f, cap = StrokeCap.Round))
}

private fun DrawScope.drawSakura(c: Offset, r: Float) {
    val pink = Color(0xFFF0B2C2)
    val deep = Color(0xFFD27B93)
    for (i in 0 until 5) {
        rotate(i * 72f, pivot = c) {
            val petal = Path().apply {
                moveTo(c.x, c.y)
                cubicTo(c.x - r * 0.36f, c.y - r * 0.24f, c.x - r * 0.30f, c.y - r * 0.82f, c.x - r * 0.06f, c.y - r * 0.78f)
                lineTo(c.x, c.y - r * 0.66f)
                lineTo(c.x + r * 0.06f, c.y - r * 0.78f)
                cubicTo(c.x + r * 0.30f, c.y - r * 0.82f, c.x + r * 0.36f, c.y - r * 0.24f, c.x, c.y)
                close()
            }
            drawPath(petal, color = pink)
            drawPath(petal, color = deep, style = Stroke(width = r * 0.03f))
        }
    }
    drawCircle(Color(0xFFE5B959), radius = r * 0.14f, center = c)
}

private fun DrawScope.drawMarigoldSun(c: Offset, r: Float, primary: Color, secondary: Color) {
    for (i in 0 until 16) {
        rotate(i * 22.5f, pivot = c) {
            drawOval(
                color = if (i % 2 == 0) primary else secondary,
                topLeft = Offset(c.x - r * 0.12f, c.y - r * 0.82f),
                size = Size(r * 0.24f, r * 0.52f)
            )
        }
    }
    drawCircle(Color(0xFFFFD875), radius = r * 0.30f, center = c)
    drawCircle(secondary, radius = r * 0.15f, center = c)
}

private fun DrawScope.drawLantern(c: Offset, r: Float, body: Color, gold: Color) {
    drawLine(gold, Offset(c.x, c.y - r * 0.84f), Offset(c.x, c.y - r * 0.52f), strokeWidth = r * 0.05f)
    drawOval(body, Offset(c.x - r * 0.54f, c.y - r * 0.52f), Size(r * 1.08f, r * 0.94f))
    drawOval(gold, Offset(c.x - r * 0.28f, c.y - r * 0.52f), Size(r * 0.56f, r * 0.94f), style = Stroke(r * 0.04f))
    drawRoundRect(gold, Offset(c.x - r * 0.28f, c.y - r * 0.58f), Size(r * 0.56f, r * 0.12f), CornerRadius(r * 0.04f))
    drawRoundRect(gold, Offset(c.x - r * 0.28f, c.y + r * 0.36f), Size(r * 0.56f, r * 0.12f), CornerRadius(r * 0.04f))
    drawLine(gold, Offset(c.x, c.y + r * 0.48f), Offset(c.x, c.y + r * 0.84f), strokeWidth = r * 0.08f, cap = StrokeCap.Round)
}

private fun DrawScope.drawSunburst(c: Offset, r: Float, sunColor: Color, rayAccent: Color) {
    for (i in 0 until 12) {
        rotate(i * 30f, pivot = c) {
            val ray = Path().apply {
                moveTo(c.x - r * 0.09f, c.y - r * 0.34f)
                lineTo(c.x, c.y - r * 0.84f)
                lineTo(c.x + r * 0.09f, c.y - r * 0.34f)
                close()
            }
            drawPath(ray, color = if (i % 2 == 0) sunColor else rayAccent)
        }
    }
    drawCircle(sunColor, radius = r * 0.34f, center = c)
    drawCircle(Color(0xFFFAF2E4), radius = r * 0.14f, center = c)
}

private fun DrawScope.drawEthiopianCross(c: Offset, r: Float) {
    val gold = Color(0xFFE5B959)
    val stroke = r * 0.10f
    for (angle in listOf(0f, 90f, 180f, 270f)) {
        rotate(angle, pivot = c) {
            drawLine(gold, c, Offset(c.x, c.y - r * 0.72f), strokeWidth = stroke, cap = StrokeCap.Round)
            drawRoundRect(gold, Offset(c.x - r * 0.22f, c.y - r * 0.72f), Size(r * 0.44f, r * 0.24f), CornerRadius(r * 0.05f), style = Stroke(stroke * 0.65f))
        }
    }
    drawCircle(Color(0xFF9F2C2A), radius = r * 0.18f, center = c)
    drawCircle(gold, radius = r * 0.09f, center = c)
}

private fun DrawScope.drawHoliSplashes(c: Offset, r: Float) {
    val palette = listOf(Color(0xFFD64072), Color(0xFFE8B92E), Color(0xFF28969E), Color(0xFFE56F24))
    val offsets = listOf(Offset(-0.28f, -0.22f), Offset(0.30f, -0.18f), Offset(-0.18f, 0.26f), Offset(0.24f, 0.24f))
    offsets.forEachIndexed { idx, o ->
        drawCircle(palette[idx].copy(alpha = 0.82f), radius = r * (0.36f - idx * 0.03f), center = Offset(c.x + o.x * r, c.y + o.y * r))
    }
    drawCircle(Color(0xFFFAF2E4), radius = r * 0.12f, center = c)
}

private fun DrawScope.drawFloatingLantern(c: Offset, r: Float) {
    val amber = Color(0xFFF2B649)
    val glow = Color(0xFFFFF0C2)
    // Water ripples
    for (dy in listOf(0.40f, 0.56f)) {
        drawLine(Color(0xFF6DA6C9).copy(alpha = 0.65f), Offset(c.x - r * 0.66f, c.y + r * dy), Offset(c.x + r * 0.66f, c.y + r * dy), strokeWidth = r * 0.05f, cap = StrokeCap.Round)
    }
    // Wooden tray & paper lantern
    drawRoundRect(Color(0xFF6B4226), Offset(c.x - r * 0.52f, c.y + r * 0.22f), Size(r * 1.04f, r * 0.14f), CornerRadius(r * 0.04f))
    drawRoundRect(amber, Offset(c.x - r * 0.34f, c.y - r * 0.52f), Size(r * 0.68f, r * 0.74f), CornerRadius(r * 0.08f))
    drawCircle(glow, radius = r * 0.18f, center = Offset(c.x, c.y - r * 0.14f))
}

private fun DrawScope.drawMoonFestival(c: Offset, r: Float) {
    val moon = Color(0xFFF2C95C)
    drawCircle(moon, radius = r * 0.64f, center = Offset(c.x, c.y - r * 0.08f))
    // Drifting clouds
    drawRoundRect(Color(0xFF28436A).copy(alpha = 0.88f), Offset(c.x - r * 0.74f, c.y + r * 0.14f), Size(r * 0.96f, r * 0.22f), CornerRadius(r * 0.12f))
    drawRoundRect(Color(0xFF3E618E).copy(alpha = 0.82f), Offset(c.x - r * 0.18f, c.y - r * 0.30f), Size(r * 0.88f, r * 0.18f), CornerRadius(r * 0.10f))
}

private fun DrawScope.drawWaveSpiral(c: Offset, r: Float, primary: Color, secondary: Color) {
    for (i in 0 until 3) {
        drawArc(
            color = if (i % 2 == 0) primary else secondary,
            startAngle = i * 40f,
            sweepAngle = 220f,
            useCenter = false,
            topLeft = Offset(c.x - r * (0.78f - i * 0.20f), c.y - r * (0.78f - i * 0.20f)),
            size = Size(r * (1.56f - i * 0.40f), r * (1.56f - i * 0.40f)),
            style = Stroke(width = r * 0.12f, cap = StrokeCap.Round)
        )
    }
}

private fun DrawScope.drawWaterRipple(c: Offset, r: Float, aqua: Color, foam: Color) {
    drawCircle(aqua.copy(alpha = 0.35f), radius = r * 0.78f, center = c, style = Stroke(width = r * 0.06f))
    drawCircle(aqua.copy(alpha = 0.65f), radius = r * 0.54f, center = c, style = Stroke(width = r * 0.06f))
    val drop = Path().apply {
        moveTo(c.x, c.y - r * 0.44f)
        cubicTo(c.x + r * 0.34f, c.y, c.x + r * 0.28f, c.y + r * 0.34f, c.x, c.y + r * 0.34f)
        cubicTo(c.x - r * 0.28f, c.y + r * 0.34f, c.x - r * 0.34f, c.y, c.x, c.y - r * 0.44f)
        close()
    }
    drawPath(drop, color = aqua)
    drawCircle(foam, radius = r * 0.07f, center = Offset(c.x - r * 0.08f, c.y + r * 0.08f))
}

private fun DrawScope.drawZelligeTile(c: Offset, r: Float) {
    val cobalt = Color(0xFF2872BA)
    val emerald = Color(0xFF2A9D8F)
    val cream = Color(0xFFF5EFE4)
    val side = r * 1.10f
    drawRect(cobalt, Offset(c.x - side / 2, c.y - side / 2), Size(side, side))
    rotate(45f, pivot = c) {
        drawRect(emerald, Offset(c.x - side / 2, c.y - side / 2), Size(side, side))
        drawRect(cream, Offset(c.x - side / 2, c.y - side / 2), Size(side, side), style = Stroke(r * 0.04f))
    }
    drawRect(cream, Offset(c.x - side / 2, c.y - side / 2), Size(side, side), style = Stroke(r * 0.04f))
    drawCircle(Color(0xFFE5B959), radius = r * 0.16f, center = c)
}

private fun DrawScope.drawBlockPrintMotif(c: Offset, r: Float) {
    val indigo = Color(0xFF3964A1)
    val madder = Color(0xFFC44D3D)
    val cream = Color(0xFFF5EFE4)
    for (angle in listOf(0f, 90f, 180f, 270f)) {
        rotate(angle, pivot = c) {
            drawOval(madder, Offset(c.x - r * 0.18f, c.y - r * 0.78f), Size(r * 0.36f, r * 0.56f))
            drawCircle(cream, radius = r * 0.05f, center = Offset(c.x, c.y - r * 0.52f))
        }
    }
    drawCircle(indigo, radius = r * 0.28f, center = c)
    drawCircle(cream, radius = r * 0.12f, center = c)
}

private fun DrawScope.drawTalaveraRosette(c: Offset, r: Float) {
    val cobalt = Color(0xFF2266AC)
    val marigold = Color(0xFFE5A42A)
    val cream = Color(0xFFF7F2E8)
    drawCircle(cream, radius = r * 0.80f, center = c)
    drawCircle(cobalt, radius = r * 0.80f, center = c, style = Stroke(r * 0.08f))
    for (i in 0 until 8) {
        rotate(i * 45f, pivot = c) {
            drawOval(if (i % 2 == 0) cobalt else marigold, Offset(c.x - r * 0.12f, c.y - r * 0.64f), Size(r * 0.24f, r * 0.42f))
        }
    }
    drawCircle(marigold, radius = r * 0.18f, center = c)
}

private fun DrawScope.drawTartanWeave(c: Offset, r: Float) {
    val s = r * 1.48f
    val left = c.x - s / 2
    val top = c.y - s / 2
    drawRect(Color(0xFF285943), Offset(left, top), Size(s, s))
    // Cross bands
    drawRect(Color(0xFF1F3859).copy(alpha = 0.72f), Offset(left + s * 0.24f, top), Size(s * 0.22f, s))
    drawRect(Color(0xFF1F3859).copy(alpha = 0.72f), Offset(left, top + s * 0.24f), Size(s, s * 0.22f))
    drawRect(Color(0xFF9F2C32).copy(alpha = 0.85f), Offset(left + s * 0.68f, top), Size(s * 0.10f, s))
    drawRect(Color(0xFF9F2C32).copy(alpha = 0.85f), Offset(left, top + s * 0.68f), Size(s, s * 0.10f))
    drawLine(Color(0xFFE5B959), Offset(left + s * 0.35f, top), Offset(left + s * 0.35f, top + s), strokeWidth = s * 0.025f)
    drawLine(Color(0xFFE5B959), Offset(left, top + s * 0.35f), Offset(left + s, top + s * 0.35f), strokeWidth = s * 0.025f)
    drawRect(Color(0xFFE5B959).copy(alpha = 0.6f), Offset(left, top), Size(s, s), style = Stroke(r * 0.05f))
}

private fun DrawScope.drawTeaBowl(c: Offset, r: Float) {
    val ceramic = Color(0xFFD8CBB8)
    val matcha = Color(0xFF5D8A4D)
    drawArc(ceramic, 0f, 180f, true, Offset(c.x - r * 0.68f, c.y - r * 0.16f), Size(r * 1.36f, r * 0.96f))
    drawOval(matcha, Offset(c.x - r * 0.64f, c.y - r * 0.28f), Size(r * 1.28f, r * 0.32f))
    // Steam wisps
    for (dx in listOf(-0.22f, 0f, 0.22f)) {
        drawLine(Color(0xFFF6EFE2).copy(alpha = 0.65f), Offset(c.x + r * dx, c.y - r * 0.42f), Offset(c.x + r * (dx + 0.04f), c.y - r * 0.72f), strokeWidth = r * 0.045f, cap = StrokeCap.Round)
    }
}

private fun DrawScope.drawTerraces(c: Offset, r: Float) {
    val shades = listOf(Color(0xFF2D6E46), Color(0xFF428A52), Color(0xFF5EA364), Color(0xFF2E8B96))
    for (i in 0 until 4) {
        val y = c.y - r * 0.42f + i * r * 0.30f
        drawArc(
            color = shades[i],
            startAngle = 180f,
            sweepAngle = 180f,
            useCenter = true,
            topLeft = Offset(c.x - r * (0.48f + i * 0.14f), y),
            size = Size(r * (0.96f + i * 0.28f), r * 0.62f)
        )
    }
}

private fun DrawScope.drawKoraMotif(c: Offset, r: Float) {
    val wood = Color(0xFFD08C3E)
    val gold = Color(0xFFF2C86B)
    drawLine(wood, Offset(c.x, c.y - r * 0.80f), Offset(c.x, c.y + r * 0.64f), strokeWidth = r * 0.08f, cap = StrokeCap.Round)
    drawCircle(wood, radius = r * 0.42f, center = Offset(c.x, c.y + r * 0.22f))
    for (dx in listOf(-0.20f, -0.07f, 0.07f, 0.20f)) {
        drawLine(gold, Offset(c.x + r * dx, c.y - r * 0.64f), Offset(c.x + r * dx * 0.6f, c.y + r * 0.48f), strokeWidth = r * 0.025f)
    }
}

private fun DrawScope.drawHarmonyArcs(c: Offset, r: Float) {
    val wine = Color(0xFFC25468)
    val gold = Color(0xFFE5B959)
    val slate = Color(0xFF7CA4C4)
    val colors = listOf(wine, gold, slate)
    colors.forEachIndexed { idx, col ->
        val dy = (idx - 1) * r * 0.26f
        val path = Path().apply {
            moveTo(c.x - r * 0.72f, c.y + dy)
            cubicTo(c.x - r * 0.24f, c.y + dy - r * 0.36f, c.x + r * 0.24f, c.y + dy + r * 0.36f, c.x + r * 0.72f, c.y + dy)
        }
        drawPath(path, color = col, style = Stroke(width = r * 0.10f, cap = StrokeCap.Round))
    }
}

private fun DrawScope.drawCarpetMedallion(c: Offset, r: Float) {
    val madder = Color(0xFF9F332B)
    val gold = Color(0xFFE0B04A)
    val indigo = Color(0xFF1F3C63)
    drawRoundRect(madder, Offset(c.x - r * 0.62f, c.y - r * 0.78f), Size(r * 1.24f, r * 1.56f), CornerRadius(r * 0.08f))
    drawRoundRect(gold, Offset(c.x - r * 0.50f, c.y - r * 0.66f), Size(r * 1.00f, r * 1.32f), CornerRadius(r * 0.05f), style = Stroke(r * 0.05f))
    val diamond = Path().apply {
        moveTo(c.x, c.y - r * 0.44f)
        lineTo(c.x + r * 0.34f, c.y)
        lineTo(c.x, c.y + r * 0.44f)
        lineTo(c.x - r * 0.34f, c.y)
        close()
    }
    drawPath(diamond, color = indigo)
    drawPath(diamond, color = gold, style = Stroke(r * 0.04f))
    drawCircle(gold, radius = r * 0.10f, center = c)
}

private fun DrawScope.drawLatticeScreen(c: Offset, r: Float) {
    val cedar = Color(0xFFD2A474)
    val s = r * 1.44f
    val left = c.x - s / 2
    val top = c.y - s / 2
    drawRect(Color(0xFFF5EFE4).copy(alpha = 0.22f), Offset(left, top), Size(s, s))
    drawRect(cedar, Offset(left, top), Size(s, s), style = Stroke(r * 0.08f))
    for (i in 1..4) {
        val x = left + s * (i / 5f)
        drawLine(cedar, Offset(x, top), Offset(x, top + s), strokeWidth = r * 0.05f)
    }
    drawLine(cedar, Offset(left, c.y), Offset(left + s, c.y), strokeWidth = r * 0.06f)
}

// --- Expanded Encyclopedia Custom Vector Artwork ---

private fun DrawScope.drawVilakku(c: Offset, r: Float) {
    val brass = Color(0xFFE5B34A)
    val warm = Color(0xFFFFD875)
    val flame = Color(0xFFF39C12)
    drawCircle(flame.copy(alpha = 0.24f), radius = r * 0.34f, center = Offset(c.x, c.y - r * 0.44f))
    val fPath = Path().apply {
        moveTo(c.x, c.y - r * 0.76f)
        cubicTo(c.x + r * 0.20f, c.y - r * 0.42f, c.x + r * 0.14f, c.y - r * 0.20f, c.x, c.y - r * 0.18f)
        cubicTo(c.x - r * 0.14f, c.y - r * 0.20f, c.x - r * 0.20f, c.y - r * 0.42f, c.x, c.y - r * 0.76f)
        close()
    }
    drawPath(fPath, color = flame)
    drawCircle(warm, radius = r * 0.06f, center = Offset(c.x, c.y - r * 0.34f))
    drawArc(brass, 0f, 180f, true, Offset(c.x - r * 0.42f, c.y - r * 0.24f), Size(r * 0.84f, r * 0.38f))
    drawLine(brass, Offset(c.x, c.y - r * 0.02f), Offset(c.x, c.y + r * 0.56f), strokeWidth = r * 0.11f, cap = StrokeCap.Round)
    drawRoundRect(brass, Offset(c.x - r * 0.36f, c.y + r * 0.52f), Size(r * 0.72f, r * 0.14f), CornerRadius(r * 0.06f))
    drawRoundRect(warm, Offset(c.x - r * 0.48f, c.y + r * 0.64f), Size(r * 0.96f, r * 0.11f), CornerRadius(r * 0.05f))
}

private fun DrawScope.drawYazhiEmblem(c: Offset, r: Float) {
    val gold = Color(0xFFE5B34A)
    val terracotta = Color(0xFFD96444)
    drawArc(gold, 180f, 180f, false, Offset(c.x - r * 0.72f, c.y - r * 0.72f), Size(r * 1.44f, r * 1.44f), style = Stroke(r * 0.10f, cap = StrokeCap.Round))
    drawCircle(terracotta, radius = r * 0.42f, center = Offset(c.x, c.y - r * 0.06f))
    for (i in 0 until 8) {
        rotate(i * 45f, pivot = Offset(c.x, c.y - r * 0.06f)) {
            drawOval(gold, Offset(c.x - r * 0.07f, c.y - r * 0.62f), Size(r * 0.14f, r * 0.24f))
        }
    }
    drawCircle(Color(0xFFFAF1DF), radius = r * 0.14f, center = Offset(c.x, c.y - r * 0.06f))
    drawRoundRect(gold, Offset(c.x - r * 0.58f, c.y + r * 0.48f), Size(r * 1.16f, r * 0.18f), CornerRadius(r * 0.05f))
}

private fun DrawScope.drawMudraBloom(c: Offset, r: Float) {
    val maroon = Color(0xFFCE4C60)
    val gold = Color(0xFFE5B959)
    val cream = Color(0xFFF7E7DA)
    val angles = listOf(-48f, -24f, 0f, 24f, 48f)
    angles.forEachIndexed { idx, a ->
        rotate(a, pivot = Offset(c.x, c.y + r * 0.42f)) {
            val len = if (idx == 2) r * 0.94f else if (idx == 1 || idx == 3) r * 0.84f else r * 0.68f
            drawLine(cream, Offset(c.x, c.y + r * 0.42f), Offset(c.x, c.y + r * 0.42f - len), strokeWidth = r * 0.11f, cap = StrokeCap.Round)
            drawCircle(maroon, radius = r * 0.065f, center = Offset(c.x, c.y + r * 0.42f - len))
        }
    }
    drawCircle(cream, radius = r * 0.26f, center = Offset(c.x, c.y + r * 0.34f))
    drawCircle(maroon, radius = r * 0.11f, center = Offset(c.x, c.y + r * 0.34f))
    drawCircle(gold, radius = r * 0.26f, center = Offset(c.x, c.y + r * 0.34f), style = Stroke(r * 0.04f))
}

private fun DrawScope.drawPalmLeaf(c: Offset, r: Float) {
    val leaf = Color(0xFFD9B273)
    val ink = Color(0xFF2B2118)
    val gold = Color(0xFFE5B959)
    drawRoundRect(leaf.copy(alpha = 0.72f), Offset(c.x - r * 0.82f, c.y - r * 0.26f), Size(r * 1.64f, r * 0.46f), CornerRadius(r * 0.08f))
    drawRoundRect(leaf, Offset(c.x - r * 0.82f, c.y - r * 0.12f), Size(r * 1.64f, r * 0.48f), CornerRadius(r * 0.08f))
    drawCircle(ink, radius = r * 0.07f, center = Offset(c.x - r * 0.56f, c.y + r * 0.12f))
    drawCircle(ink, radius = r * 0.07f, center = Offset(c.x + r * 0.56f, c.y + r * 0.12f))
    for (dy in listOf(-0.01f, 0.12f, 0.25f)) {
        drawLine(ink.copy(alpha = 0.75f), Offset(c.x - r * 0.36f, c.y + r * dy), Offset(c.x + r * 0.36f, c.y + r * dy), strokeWidth = r * 0.035f, cap = StrokeCap.Round)
    }
    drawLine(gold, Offset(c.x - r * 0.62f, c.y - r * 0.56f), Offset(c.x + r * 0.44f, c.y + r * 0.56f), strokeWidth = r * 0.07f, cap = StrokeCap.Round)
}

private fun DrawScope.drawPeacockFeather(c: Offset, r: Float) {
    val teal = Color(0xFF28969E)
    val emerald = Color(0xFF39A875)
    val indigo = Color(0xFF1E3F73)
    val gold = Color(0xFFE5B34A)
    drawLine(gold, Offset(c.x, c.y + r * 0.80f), Offset(c.x, c.y - r * 0.36f), strokeWidth = r * 0.06f, cap = StrokeCap.Round)
    drawOval(emerald.copy(alpha = 0.85f), Offset(c.x - r * 0.44f, c.y - r * 0.78f), Size(r * 0.88f, r * 1.12f))
    drawOval(gold, Offset(c.x - r * 0.30f, c.y - r * 0.62f), Size(r * 0.60f, r * 0.76f))
    drawOval(teal, Offset(c.x - r * 0.20f, c.y - r * 0.52f), Size(r * 0.40f, r * 0.52f))
    drawCircle(indigo, radius = r * 0.14f, center = Offset(c.x, c.y - r * 0.28f))
    drawCircle(Color(0xFFFAF2E4).copy(alpha = 0.75f), radius = r * 0.045f, center = Offset(c.x - r * 0.05f, c.y - r * 0.33f))
}

private fun DrawScope.drawDharmaWheel(c: Offset, r: Float) {
    val navy = Color(0xFF6690D9)
    val gold = Color(0xFFE5B959)
    drawCircle(color = navy, radius = r * 0.82f, center = c, style = Stroke(width = r * 0.11f))
    drawCircle(color = gold, radius = r * 0.20f, center = c)
    for (i in 0 until 24) {
        val a = (i * 15f) * PI.toFloat() / 180f
        drawLine(
            color = if (i % 2 == 0) gold else navy,
            start = Offset(c.x + cos(a) * r * 0.20f, c.y + sin(a) * r * 0.20f),
            end = Offset(c.x + cos(a) * r * 0.78f, c.y + sin(a) * r * 0.78f),
            strokeWidth = r * 0.032f
        )
    }
}

private fun DrawScope.drawOrigamiCrane(c: Offset, r: Float) {
    val crimson = Color(0xFFE05344)
    val cream = Color(0xFFFAF2E4)
    val gold = Color(0xFFE5B959)
    val wingL = Path().apply {
        moveTo(c.x - r * 0.08f, c.y + r * 0.08f)
        lineTo(c.x - r * 0.78f, c.y - r * 0.44f)
        lineTo(c.x + r * 0.06f, c.y - r * 0.18f)
        close()
    }
    drawPath(wingL, color = cream.copy(alpha = 0.88f))
    val body = Path().apply {
        moveTo(c.x - r * 0.34f, c.y + r * 0.18f)
        lineTo(c.x + r * 0.12f, c.y - r * 0.14f)
        lineTo(c.x + r * 0.36f, c.y + r * 0.26f)
        close()
    }
    drawPath(body, color = crimson)
    val wingR = Path().apply {
        moveTo(c.x - r * 0.06f, c.y + r * 0.12f)
        lineTo(c.x + r * 0.56f, c.y - r * 0.62f)
        lineTo(c.x + r * 0.22f, c.y + r * 0.18f)
        close()
    }
    drawPath(wingR, color = cream)
    drawLine(crimson, Offset(c.x - r * 0.28f, c.y + r * 0.14f), Offset(c.x - r * 0.52f, c.y - r * 0.58f), strokeWidth = r * 0.08f, cap = StrokeCap.Round)
    drawLine(gold, Offset(c.x - r * 0.52f, c.y - r * 0.58f), Offset(c.x - r * 0.70f, c.y - r * 0.48f), strokeWidth = r * 0.07f, cap = StrokeCap.Round)
    drawLine(crimson, Offset(c.x + r * 0.32f, c.y + r * 0.24f), Offset(c.x + r * 0.78f, c.y - r * 0.16f), strokeWidth = r * 0.07f, cap = StrokeCap.Round)
}

private fun DrawScope.drawCloudDragonEmblem(c: Offset, r: Float) {
    val jade = Color(0xFF42B38D)
    val gold = Color(0xFFE5B34A)
    val crimson = Color(0xFFD94A38)
    val body = Path().apply {
        moveTo(c.x - r * 0.68f, c.y + r * 0.36f)
        cubicTo(c.x - r * 0.34f, c.y - r * 0.76f, c.x + r * 0.22f, c.y + r * 0.72f, c.x + r * 0.62f, c.y - r * 0.28f)
    }
    drawPath(body, color = crimson, style = Stroke(width = r * 0.22f, cap = StrokeCap.Round))
    drawPath(body, color = gold, style = Stroke(width = r * 0.06f, cap = StrokeCap.Round))
    drawCircle(gold, radius = r * 0.16f, center = Offset(c.x + r * 0.22f, c.y - r * 0.42f))
    drawCircle(jade, radius = r * 0.08f, center = Offset(c.x + r * 0.22f, c.y - r * 0.42f))
}

private fun DrawScope.drawDwennimmen(c: Offset, r: Float) {
    val gold = Color(0xFFE5B34A)
    val stroke = r * 0.12f
    drawLine(gold, Offset(c.x, c.y - r * 0.72f), Offset(c.x, c.y + r * 0.72f), strokeWidth = stroke, cap = StrokeCap.Round)
    drawLine(gold, Offset(c.x - r * 0.72f, c.y), Offset(c.x + r * 0.72f, c.y), strokeWidth = stroke, cap = StrokeCap.Round)
    for (dx in listOf(-1f, 1f)) {
        for (dy in listOf(-1f, 1f)) {
            drawCircle(
                color = gold,
                radius = r * 0.24f,
                center = Offset(c.x + dx * r * 0.38f, c.y + dy * r * 0.38f),
                style = Stroke(width = stroke * 0.85f)
            )
        }
    }
}

private fun DrawScope.drawLaurelWreath(c: Offset, r: Float) {
    val olive = Color(0xFF6BB074)
    val gold = Color(0xFFE5B959)
    for (dir in listOf(-1f, 1f)) {
        for (i in 0 until 6) {
            val rad = (if (dir > 0) (-55f + i * 22f) else (235f - i * 22f)) * PI.toFloat() / 180f
            val lx = c.x + cos(rad) * r * 0.64f
            val ly = c.y + sin(rad) * r * 0.64f
            rotate(rad * 180f / PI.toFloat() + 90f, pivot = Offset(lx, ly)) {
                drawOval(if (i % 2 == 0) olive else gold, Offset(lx - r * 0.13f, ly - r * 0.08f), Size(r * 0.26f, r * 0.16f))
            }
        }
    }
    drawCircle(gold, radius = r * 0.09f, center = Offset(c.x, c.y + r * 0.68f))
}

private fun DrawScope.drawCompassStar(c: Offset, r: Float) {
    val gold = Color(0xFFF2C86B)
    val aqua = Color(0xFF39B5C0)
    drawCircle(aqua.copy(alpha = 0.55f), radius = r * 0.78f, center = c, style = Stroke(r * 0.05f))
    for (i in 0 until 8) {
        rotate(i * 45f, pivot = c) {
            val len = if (i % 2 == 0) r * 0.88f else r * 0.54f
            val starRay = Path().apply {
                moveTo(c.x - r * 0.10f, c.y)
                lineTo(c.x, c.y - len)
                lineTo(c.x + r * 0.10f, c.y)
                close()
            }
            drawPath(starRay, color = if (i % 2 == 0) gold else aqua)
        }
    }
    drawCircle(Color(0xFFFAF2E4), radius = r * 0.14f, center = c)
}

private fun DrawScope.drawQuetzalPlume(c: Offset, r: Float) {
    val emerald = Color(0xFF2FA87C)
    val crimson = Color(0xFFD94343)
    val gold = Color(0xFFE5B959)
    for (dx in listOf(-0.26f, 0f, 0.26f)) {
        val path = Path().apply {
            moveTo(c.x + r * dx * 0.2f, c.y + r * 0.76f)
            cubicTo(
                c.x + r * (dx - 0.18f),
                c.y + r * 0.12f,
                c.x + r * (dx + 0.18f),
                c.y - r * 0.34f,
                c.x + r * dx * 1.1f,
                c.y - r * (0.76f - kotlin.math.abs(dx) * 0.45f)
            )
        }
        drawPath(path, color = if (dx == 0f) gold else emerald, style = Stroke(width = r * 0.15f, cap = StrokeCap.Round))
    }
    drawCircle(crimson, radius = r * 0.16f, center = Offset(c.x, c.y + r * 0.34f))
    drawCircle(gold, radius = r * 0.08f, center = Offset(c.x, c.y + r * 0.34f))
}

// --- Tamil Nadu Heritage Bespoke Vector Artwork ---

private fun DrawScope.drawCholaVimana(c: Offset, r: Float) {
    val granite = Color(0xFFC49B66)
    val shadow = Color(0xFF8C6239)
    val gold = Color(0xFFE5B959)
    // Stepped monumental pyramidal Chola Vimana
    val tiers = listOf(0.84f to 0.56f, 0.70f to 0.36f, 0.56f to 0.16f, 0.42f to -0.04f, 0.30f to -0.22f)
    tiers.forEachIndexed { idx, (widthFactor, yOffset) ->
        val w = r * widthFactor * 1.45f
        val h = r * 0.21f
        drawRoundRect(
            color = if (idx % 2 == 0) granite else shadow,
            topLeft = Offset(c.x - w / 2, c.y + r * yOffset),
            size = Size(w, h),
            cornerRadius = CornerRadius(r * 0.03f)
        )
        drawLine(gold.copy(alpha = 0.65f), Offset(c.x - w / 2, c.y + r * yOffset), Offset(c.x + w / 2, c.y + r * yOffset), strokeWidth = r * 0.025f)
    }
    // Massive octagonal cupola (shikharam) & golden kalasam spire
    drawOval(granite, Offset(c.x - r * 0.28f, c.y - r * 0.46f), Size(r * 0.56f, r * 0.28f))
    drawLine(gold, Offset(c.x, c.y - r * 0.46f), Offset(c.x, c.y - r * 0.78f), strokeWidth = r * 0.08f, cap = StrokeCap.Round)
    drawCircle(gold, radius = r * 0.09f, center = Offset(c.x, c.y - r * 0.62f))
    // Sanctuary doorway
    drawRoundRect(Color(0xFF231814), Offset(c.x - r * 0.12f, c.y + r * 0.56f), Size(r * 0.24f, r * 0.22f), CornerRadius(r * 0.04f))
}

private fun DrawScope.drawMaduraiGopuram(c: Offset, r: Float) {
    val tierColors = listOf(Color(0xFFA63458), Color(0xFF1F7A82), Color(0xFFE59528), Color(0xFF3E7D44), Color(0xFF9E3E2A))
    val gold = Color(0xFFE5B959)
    for (i in 0 until 5) {
        val w = r * (1.36f - i * 0.19f)
        val h = r * 0.21f
        val y = c.y + r * (0.52f - i * 0.23f)
        drawRoundRect(tierColors[i], Offset(c.x - w / 2, y), Size(w, h), CornerRadius(r * 0.03f))
        // Miniature painted sculpture accents
        val dots = 5 - (i / 2)
        for (d in 0 until dots) {
            val dx = if (dots == 1) 0f else (d.toFloat() / (dots - 1) - 0.5f) * w * 0.70f
            drawCircle(gold, radius = r * 0.032f, center = Offset(c.x + dx, y + h / 2))
        }
    }
    // Barrel-vaulted top & row of golden kalasams
    drawOval(gold, Offset(c.x - r * 0.30f, c.y - r * 0.62f), Size(r * 0.60f, r * 0.18f))
    for (dx in listOf(-0.18f, 0f, 0.18f)) {
        drawLine(gold, Offset(c.x + r * dx, c.y - r * 0.62f), Offset(c.x + r * dx, c.y - r * 0.78f), strokeWidth = r * 0.055f, cap = StrokeCap.Round)
    }
    // Gateway portal
    drawRoundRect(Color(0xFF1E1714), Offset(c.x - r * 0.14f, c.y + r * 0.54f), Size(r * 0.28f, r * 0.22f), CornerRadius(r * 0.04f))
}

private fun DrawScope.drawPongalPot(c: Offset, r: Float) {
    val clay = Color(0xFFC45B32)
    val gold = Color(0xFFE5B34A)
    val foam = Color(0xFFFAF4EA)
    val cane = Color(0xFF4A9454)
    val sun = Color(0xFFF2B649)
    // Rising radiant sun behind pot
    drawCircle(sun.copy(alpha = 0.28f), radius = r * 0.56f, center = Offset(c.x, c.y - r * 0.32f))
    drawCircle(sun, radius = r * 0.24f, center = Offset(c.x, c.y - r * 0.44f))
    // Twin sugarcane stalks
    drawLine(cane, Offset(c.x - r * 0.68f, c.y - r * 0.70f), Offset(c.x - r * 0.30f, c.y + r * 0.68f), strokeWidth = r * 0.09f, cap = StrokeCap.Round)
    drawLine(cane, Offset(c.x + r * 0.68f, c.y - r * 0.70f), Offset(c.x + r * 0.30f, c.y + r * 0.68f), strokeWidth = r * 0.09f, cap = StrokeCap.Round)
    // Terracotta pot belly
    drawCircle(clay, radius = r * 0.48f, center = Offset(c.x, c.y + r * 0.28f))
    drawRoundRect(clay, Offset(c.x - r * 0.34f, c.y - r * 0.18f), Size(r * 0.68f, r * 0.24f), CornerRadius(r * 0.08f))
    // Overflowing white sweet rice milk foam
    drawCircle(foam, radius = r * 0.18f, center = Offset(c.x - r * 0.14f, c.y - r * 0.14f))
    drawCircle(foam, radius = r * 0.16f, center = Offset(c.x + r * 0.14f, c.y - r * 0.14f))
    drawCircle(foam, radius = r * 0.20f, center = Offset(c.x, c.y - r * 0.18f))
    drawLine(foam, Offset(c.x + r * 0.22f, c.y - r * 0.10f), Offset(c.x + r * 0.32f, c.y + r * 0.22f), strokeWidth = r * 0.09f, cap = StrokeCap.Round)
    // Decorative turmeric stripe band
    drawLine(gold, Offset(c.x - r * 0.40f, c.y + r * 0.28f), Offset(c.x + r * 0.40f, c.y + r * 0.28f), strokeWidth = r * 0.055f, cap = StrokeCap.Round)
}

private fun DrawScope.drawTempleChariot(c: Offset, r: Float) {
    val red = Color(0xFFC43B32)
    val gold = Color(0xFFE5B959)
    val wood = Color(0xFF70462C)
    // Massive wooden wheels
    for (dx in listOf(-0.38f, 0.38f)) {
        drawCircle(wood, radius = r * 0.22f, center = Offset(c.x + r * dx, c.y + r * 0.50f), style = Stroke(r * 0.08f))
        drawCircle(gold, radius = r * 0.06f, center = Offset(c.x + r * dx, c.y + r * 0.50f))
    }
    // Tiered decorated silk chariot canopy
    drawRoundRect(gold, Offset(c.x - r * 0.56f, c.y + r * 0.26f), Size(r * 1.12f, r * 0.20f), CornerRadius(r * 0.05f))
    val canopy = Path().apply {
        moveTo(c.x - r * 0.48f, c.y + r * 0.26f)
        lineTo(c.x - r * 0.28f, c.y - r * 0.32f)
        lineTo(c.x, c.y - r * 0.72f)
        lineTo(c.x + r * 0.28f, c.y - r * 0.32f)
        lineTo(c.x + r * 0.48f, c.y + r * 0.26f)
        close()
    }
    drawPath(canopy, color = red)
    drawPath(canopy, color = gold, style = Stroke(r * 0.05f, join = StrokeJoin.Round))
    drawCircle(gold, radius = r * 0.09f, center = Offset(c.x, c.y - r * 0.72f))
    // Garlands
    drawArc(Color(0xFFFAF2E4), 0f, 180f, false, Offset(c.x - r * 0.36f, c.y - r * 0.06f), Size(r * 0.72f, r * 0.28f), style = Stroke(r * 0.06f, cap = StrokeCap.Round))
}

private fun DrawScope.drawTanjoreArch(c: Offset, r: Float) {
    val gold = Color(0xFFE5B959)
    val crimson = Color(0xFF9E2B25)
    val emerald = Color(0xFF288C68)
    // Rich gilded frame
    drawRoundRect(crimson, Offset(c.x - r * 0.64f, c.y - r * 0.76f), Size(r * 1.28f, r * 1.52f), CornerRadius(r * 0.12f))
    drawRoundRect(gold, Offset(c.x - r * 0.64f, c.y - r * 0.76f), Size(r * 1.28f, r * 1.52f), CornerRadius(r * 0.12f), style = Stroke(r * 0.10f))
    // Inner scalloped arch
    drawArc(gold, 180f, 180f, false, Offset(c.x - r * 0.46f, c.y - r * 0.56f), Size(r * 0.92f, r * 0.86f), style = Stroke(r * 0.08f))
    // Luminous central gemstone medallion
    drawCircle(gold, radius = r * 0.28f, center = Offset(c.x, c.y + r * 0.10f))
    drawCircle(emerald, radius = r * 0.17f, center = Offset(c.x, c.y + r * 0.10f))
    drawCircle(Color(0xFFFAF2E4), radius = r * 0.06f, center = Offset(c.x - r * 0.05f, c.y + r * 0.05f))
    // Top crown gem
    drawCircle(emerald, radius = r * 0.08f, center = Offset(c.x, c.y - r * 0.60f))
}

private fun DrawScope.drawKanjeevaramZari(c: Offset, r: Float) {
    val maroon = Color(0xFF8C2032)
    val teal = Color(0xFF1A6B73)
    val gold = Color(0xFFE5B34A)
    val s = r * 1.54f
    val left = c.x - s / 2
    val top = c.y - s / 2
    drawRect(maroon, Offset(left, top), Size(s, s))
    // Classic korvai contrasting silk border
    drawRect(teal, Offset(left, top + s * 0.68f), Size(s, s * 0.32f))
    drawRect(teal, Offset(left, top), Size(s, s * 0.18f))
    // Repeating woven gold temple triangles (rekku)
    for (i in 0 until 4) {
        val x0 = left + i * (s / 4f)
        val tri = Path().apply {
            moveTo(x0, top + s * 0.68f)
            lineTo(x0 + s / 8f, top + s * 0.44f)
            lineTo(x0 + s / 4f, top + s * 0.68f)
            close()
        }
        drawPath(tri, color = gold)
    }
    drawLine(gold, Offset(left, top + s * 0.68f), Offset(left + s, top + s * 0.68f), strokeWidth = r * 0.05f)
    drawLine(gold, Offset(left, top + s * 0.18f), Offset(left + s, top + s * 0.18f), strokeWidth = r * 0.05f)
    drawRect(gold, Offset(left, top), Size(s, s), style = Stroke(r * 0.06f))
}

private fun DrawScope.drawShoreTemple(c: Offset, r: Float) {
    val stone = Color(0xFFD2AE7E)
    val ocean = Color(0xFF287FA3)
    val foam = Color(0xFFF2ECE1)
    // Smaller western spire
    val sSpire = Path().apply {
        moveTo(c.x - r * 0.56f, c.y + r * 0.24f)
        lineTo(c.x - r * 0.38f, c.y - r * 0.30f)
        lineTo(c.x - r * 0.20f, c.y + r * 0.24f)
        close()
    }
    drawPath(sSpire, color = stone.copy(alpha = 0.85f))
    // Tall main seaside spire
    val mSpire = Path().apply {
        moveTo(c.x - r * 0.18f, c.y + r * 0.24f)
        lineTo(c.x + r * 0.22f, c.y - r * 0.68f)
        lineTo(c.x + r * 0.62f, c.y + r * 0.24f)
        close()
    }
    drawPath(mSpire, color = stone)
    // Rolling Bay of Bengal waves
    for (dy in listOf(0.32f, 0.50f, 0.66f)) {
        val wave = Path().apply {
            moveTo(c.x - r * 0.82f, c.y + r * dy)
            quadraticTo(c.x - r * 0.40f, c.y + r * (dy - 0.10f), c.x, c.y + r * dy)
            quadraticTo(c.x + r * 0.40f, c.y + r * (dy + 0.10f), c.x + r * 0.82f, c.y + r * dy)
        }
        drawPath(wave, color = if (dy == 0.32f) foam else ocean, style = Stroke(r * 0.08f, cap = StrokeCap.Round))
    }
}

private fun DrawScope.drawAthangudiTile(c: Offset, r: Float) {
    val terracotta = Color(0xFFB84734)
    val cream = Color(0xFFF5EFE4)
    val ochre = Color(0xFFD9A33A)
    val slate = Color(0xFF3E5263)
    val s = r * 1.48f
    val left = c.x - s / 2
    val top = c.y - s / 2
    drawRect(cream, Offset(left, top), Size(s, s))
    // Outer frame
    drawRect(slate, Offset(left, top), Size(s, s), style = Stroke(r * 0.10f))
    // Four symmetrical floral corner petals
    for (angle in listOf(0f, 90f, 180f, 270f)) {
        rotate(angle, pivot = c) {
            drawOval(terracotta, Offset(c.x - r * 0.16f, c.y - r * 0.62f), Size(r * 0.32f, r * 0.46f))
        }
    }
    rotate(45f, pivot = c) {
        drawRect(ochre, Offset(c.x - r * 0.24f, c.y - r * 0.24f), Size(r * 0.48f, r * 0.48f))
    }
    drawCircle(slate, radius = r * 0.13f, center = c)
}

private fun DrawScope.drawAnnapakshi(c: Offset, r: Float) {
    val ivory = Color(0xFFFAF2E4)
    val gold = Color(0xFFE5B34A)
    // Flowing ornate foliate tail plume
    val tail = Path().apply {
        moveTo(c.x - r * 0.08f, c.y + r * 0.14f)
        cubicTo(c.x - r * 0.68f, c.y + r * 0.22f, c.x - r * 0.78f, c.y - r * 0.36f, c.x - r * 0.36f, c.y - r * 0.56f)
    }
    drawPath(tail, color = gold, style = Stroke(r * 0.13f, cap = StrokeCap.Round))
    drawCircle(gold, radius = r * 0.09f, center = Offset(c.x - r * 0.36f, c.y - r * 0.56f))
    // Graceful swan body
    drawOval(ivory, Offset(c.x - r * 0.30f, c.y - r * 0.06f), Size(r * 0.68f, r * 0.44f))
    // Arched neck & head
    val neck = Path().apply {
        moveTo(c.x + r * 0.22f, c.y + r * 0.02f)
        cubicTo(c.x + r * 0.44f, c.y - r * 0.34f, c.x + r * 0.18f, c.y - r * 0.66f, c.x + r * 0.46f, c.y - r * 0.54f)
    }
    drawPath(neck, color = ivory, style = Stroke(r * 0.12f, cap = StrokeCap.Round))
    drawCircle(ivory, radius = r * 0.11f, center = Offset(c.x + r * 0.44f, c.y - r * 0.54f))
    // Golden pearl beak
    drawCircle(gold, radius = r * 0.06f, center = Offset(c.x + r * 0.62f, c.y - r * 0.50f))
    // Decorative lotus wing line
    drawArc(gold, 10f, 150f, false, Offset(c.x - r * 0.22f, c.y + r * 0.02f), Size(r * 0.52f, r * 0.24f), style = Stroke(r * 0.05f, cap = StrokeCap.Round))
}

// --- Indian Culture Categories Bespoke Vector Artwork ---

private fun DrawScope.drawBengalTiger(c: Offset, r: Float) {
    val ochre = Color(0xFFE38228)
    val ink = Color(0xFF1E1714)
    val cream = Color(0xFFFAF2E4)
    // Ears
    drawCircle(ochre, radius = r * 0.22f, center = Offset(c.x - r * 0.44f, c.y - r * 0.44f))
    drawCircle(ochre, radius = r * 0.22f, center = Offset(c.x + r * 0.44f, c.y - r * 0.44f))
    drawCircle(ink, radius = r * 0.10f, center = Offset(c.x - r * 0.44f, c.y - r * 0.44f))
    drawCircle(ink, radius = r * 0.10f, center = Offset(c.x + r * 0.44f, c.y - r * 0.44f))
    // Stylized head shield
    drawCircle(ochre, radius = r * 0.58f, center = Offset(c.x, c.y + r * 0.04f))
    // Bold tiger forehead stripes
    drawLine(ink, Offset(c.x, c.y - r * 0.48f), Offset(c.x, c.y - r * 0.14f), strokeWidth = r * 0.09f, cap = StrokeCap.Round)
    drawLine(ink, Offset(c.x - r * 0.28f, c.y - r * 0.36f), Offset(c.x - r * 0.10f, c.y - r * 0.22f), strokeWidth = r * 0.08f, cap = StrokeCap.Round)
    drawLine(ink, Offset(c.x + r * 0.28f, c.y - r * 0.36f), Offset(c.x + r * 0.10f, c.y - r * 0.22f), strokeWidth = r * 0.08f, cap = StrokeCap.Round)
    // Cheek stripes
    drawLine(ink, Offset(c.x - r * 0.52f, c.y + r * 0.06f), Offset(c.x - r * 0.28f, c.y + r * 0.12f), strokeWidth = r * 0.07f, cap = StrokeCap.Round)
    drawLine(ink, Offset(c.x + r * 0.52f, c.y + r * 0.06f), Offset(c.x + r * 0.28f, c.y + r * 0.12f), strokeWidth = r * 0.07f, cap = StrokeCap.Round)
    // Glowing eyes & nose
    drawCircle(cream, radius = r * 0.09f, center = Offset(c.x - r * 0.20f, c.y + r * 0.02f))
    drawCircle(cream, radius = r * 0.09f, center = Offset(c.x + r * 0.20f, c.y + r * 0.02f))
    drawCircle(ink, radius = r * 0.045f, center = Offset(c.x - r * 0.20f, c.y + r * 0.02f))
    drawCircle(ink, radius = r * 0.045f, center = Offset(c.x + r * 0.20f, c.y + r * 0.02f))
    drawOval(ink, Offset(c.x - r * 0.10f, c.y + r * 0.20f), Size(r * 0.20f, r * 0.14f))
}

private fun DrawScope.drawBanyanTree(c: Offset, r: Float) {
    val canopy = Color(0xFF3E8C56)
    val deep = Color(0xFF28633B)
    val bark = Color(0xFF9C6639)
    // Aerial prop roots
    for (dx in listOf(-0.46f, -0.22f, 0.22f, 0.46f)) {
        drawLine(bark.copy(alpha = 0.85f), Offset(c.x + r * dx, c.y - r * 0.06f), Offset(c.x + r * dx, c.y + r * 0.62f), strokeWidth = r * 0.055f, cap = StrokeCap.Round)
    }
    // Central trunk
    drawRoundRect(bark, Offset(c.x - r * 0.12f, c.y - r * 0.10f), Size(r * 0.24f, r * 0.72f), CornerRadius(r * 0.05f))
    // Broad sheltering banyan canopy
    drawOval(deep, Offset(c.x - r * 0.82f, c.y - r * 0.44f), Size(r * 1.64f, r * 0.56f))
    drawCircle(canopy, radius = r * 0.36f, center = Offset(c.x - r * 0.38f, c.y - r * 0.28f))
    drawCircle(canopy, radius = r * 0.42f, center = Offset(c.x, c.y - r * 0.36f))
    drawCircle(canopy, radius = r * 0.36f, center = Offset(c.x + r * 0.38f, c.y - r * 0.28f))
    // Ground horizon line
    drawLine(Color(0xFFE5B959), Offset(c.x - r * 0.68f, c.y + r * 0.62f), Offset(c.x + r * 0.68f, c.y + r * 0.62f), strokeWidth = r * 0.06f, cap = StrokeCap.Round)
}

private fun DrawScope.drawBanarasiBrocade(c: Offset, r: Float) {
    val crimson = Color(0xFF9E222E)
    val gold = Color(0xFFE5B959)
    val s = r * 1.50f
    val left = c.x - s / 2
    val top = c.y - s / 2
    drawRect(crimson, Offset(left, top), Size(s, s))
    // Repeating brocade diamond lattice
    for (row in 0..2) {
        for (col in 0..2) {
            val bx = left + s * (0.20f + col * 0.30f)
            val by = top + s * (0.20f + row * 0.30f)
            val buti = Path().apply {
                moveTo(bx, by - r * 0.14f)
                lineTo(bx + r * 0.11f, by)
                lineTo(bx, by + r * 0.14f)
                lineTo(bx - r * 0.11f, by)
                close()
            }
            drawPath(buti, color = gold)
        }
    }
    drawRect(gold, Offset(left, top), Size(s, s), style = Stroke(r * 0.08f))
}

private fun DrawScope.drawKurtaMotif(c: Offset, r: Float) {
    val navy = Color(0xFF284873)
    val ivory = Color(0xFFFAF4EA)
    val gold = Color(0xFFE5B34A)
    // Stylized tailored sherwani/kurta silhouette
    val tunic = Path().apply {
        moveTo(c.x - r * 0.24f, c.y - r * 0.64f)
        lineTo(c.x + r * 0.24f, c.y - r * 0.64f)
        lineTo(c.x + r * 0.64f, c.y - r * 0.28f)
        lineTo(c.x + r * 0.44f, c.y - r * 0.06f)
        lineTo(c.x + r * 0.34f, c.y - r * 0.18f)
        lineTo(c.x + r * 0.46f, c.y + r * 0.70f)
        lineTo(c.x - r * 0.46f, c.y + r * 0.70f)
        lineTo(c.x - r * 0.34f, c.y - r * 0.18f)
        lineTo(c.x - r * 0.44f, c.y - r * 0.06f)
        lineTo(c.x - r * 0.64f, c.y - r * 0.28f)
        close()
    }
    drawPath(tunic, color = navy)
    drawPath(tunic, color = gold, style = Stroke(r * 0.05f, join = StrokeJoin.Round))
    // Embroidered mandarin collar & placket buttons
    drawLine(ivory, Offset(c.x, c.y - r * 0.62f), Offset(c.x, c.y + r * 0.08f), strokeWidth = r * 0.06f, cap = StrokeCap.Round)
    for (dy in listOf(-0.46f, -0.30f, -0.14f, 0.02f)) {
        drawCircle(gold, radius = r * 0.045f, center = Offset(c.x, c.y + r * dy))
    }
}

private fun DrawScope.drawIndianThali(c: Offset, r: Float) {
    val brass = Color(0xFFD9A63C)
    val plate = Color(0xFFFAF2E4)
    val katoriColors = listOf(Color(0xFFE5A928), Color(0xFFB8472E), Color(0xFF3E8C56), Color(0xFFD97222), Color(0xFFFAF5EA))
    drawCircle(brass, radius = r * 0.82f, center = c)
    drawCircle(plate, radius = r * 0.70f, center = c)
    // Five outer katori bowls around the platter
    for (i in 0 until 5) {
        val a = (i * 72f - 90f) * PI.toFloat() / 180f
        val bx = c.x + cos(a) * r * 0.42f
        val by = c.y + sin(a) * r * 0.42f
        drawCircle(brass, radius = r * 0.19f, center = Offset(bx, by))
        drawCircle(katoriColors[i], radius = r * 0.14f, center = Offset(bx, by))
    }
    // Center rice mound
    drawCircle(Color(0xFFF6EFE2), radius = r * 0.18f, center = c)
    drawCircle(Color(0xFFE5A928), radius = r * 0.06f, center = c)
}

private fun DrawScope.drawChaiKulhad(c: Offset, r: Float) {
    val clay = Color(0xFFC47244)
    val tea = Color(0xFF9E5228)
    val steam = Color(0xFFFAF4EA).copy(alpha = 0.75f)
    // Kulhad tapered clay cup
    val cup = Path().apply {
        moveTo(c.x - r * 0.48f, c.y - r * 0.14f)
        lineTo(c.x + r * 0.48f, c.y - r * 0.14f)
        lineTo(c.x + r * 0.34f, c.y + r * 0.68f)
        lineTo(c.x - r * 0.34f, c.y + r * 0.68f)
        close()
    }
    drawPath(cup, color = clay)
    drawOval(tea, Offset(c.x - r * 0.46f, c.y - r * 0.24f), Size(r * 0.92f, r * 0.22f))
    // Rising steam curls
    for (dx in listOf(-0.20f, 0f, 0.20f)) {
        val sPath = Path().apply {
            moveTo(c.x + r * dx, c.y - r * 0.34f)
            quadraticTo(c.x + r * (dx + 0.12f), c.y - r * 0.56f, c.x + r * (dx - 0.04f), c.y - r * 0.78f)
        }
        drawPath(sPath, color = steam, style = Stroke(r * 0.055f, cap = StrokeCap.Round))
    }
    // Star anise / cardamom gold rim line
    drawLine(Color(0xFFE5B959), Offset(c.x - r * 0.42f, c.y + r * 0.18f), Offset(c.x + r * 0.42f, c.y + r * 0.18f), strokeWidth = r * 0.045f)
}

private fun DrawScope.drawSitar(c: Offset, r: Float) {
    val wood = Color(0xFFB86B32)
    val ivory = Color(0xFFFAF2E4)
    val gold = Color(0xFFE5B959)
    rotate(32f, pivot = c) {
        // Long neck (dandi)
        drawRoundRect(wood, Offset(c.x - r * 0.10f, c.y - r * 0.84f), Size(r * 0.20f, r * 1.18f), CornerRadius(r * 0.06f))
        // Round gourd resonator (tumba)
        drawCircle(wood, radius = r * 0.38f, center = Offset(c.x, c.y + r * 0.42f))
        drawCircle(ivory, radius = r * 0.38f, center = Offset(c.x, c.y + r * 0.42f), style = Stroke(r * 0.05f))
        // Frets & strings
        for (i in 0..5) {
            val fy = c.y - r * 0.64f + i * r * 0.14f
            drawLine(ivory, Offset(c.x - r * 0.12f, fy), Offset(c.x + r * 0.12f, fy), strokeWidth = r * 0.025f)
        }
        drawLine(gold, Offset(c.x - r * 0.03f, c.y - r * 0.80f), Offset(c.x - r * 0.03f, c.y + r * 0.62f), strokeWidth = r * 0.02f)
        drawLine(gold, Offset(c.x + r * 0.03f, c.y - r * 0.80f), Offset(c.x + r * 0.03f, c.y + r * 0.62f), strokeWidth = r * 0.02f)
        // Side tuning pegs
        drawCircle(gold, radius = r * 0.055f, center = Offset(c.x - r * 0.18f, c.y - r * 0.56f))
        drawCircle(gold, radius = r * 0.055f, center = Offset(c.x + r * 0.18f, c.y - r * 0.42f))
    }
}

private fun DrawScope.drawTablaPair(c: Offset, r: Float) {
    val copper = Color(0xFFC47B38)
    val wood = Color(0xFF8C4A26)
    val skin = Color(0xFFFAF2E4)
    val syahi = Color(0xFF1F1A17)
    // Left Bayan (larger bass drum)
    drawCircle(copper, radius = r * 0.42f, center = Offset(c.x - r * 0.34f, c.y + r * 0.10f))
    drawCircle(skin, radius = r * 0.30f, center = Offset(c.x - r * 0.34f, c.y + r * 0.10f))
    drawCircle(syahi, radius = r * 0.13f, center = Offset(c.x - r * 0.28f, c.y + r * 0.06f))
    // Right Dayan (smaller treble drum)
    drawCircle(wood, radius = r * 0.34f, center = Offset(c.x + r * 0.42f, c.y + r * 0.18f))
    drawCircle(skin, radius = r * 0.24f, center = Offset(c.x + r * 0.42f, c.y + r * 0.18f))
    drawCircle(syahi, radius = r * 0.11f, center = Offset(c.x + r * 0.42f, c.y + r * 0.18f))
    // Subtle rhythmic sound-wave arc
    drawArc(Color(0xFFE5B959), 200f, 140f, false, Offset(c.x - r * 0.54f, c.y - r * 0.62f), Size(r * 1.08f, r * 0.44f), style = Stroke(r * 0.045f, cap = StrokeCap.Round))
}

private fun DrawScope.drawGhungrooSwirl(c: Offset, r: Float) {
    val crimson = Color(0xFFD94A6B)
    val gold = Color(0xFFE5B959)
    // Swirling Anarkali skirt arcs
    for (i in 0..2) {
        drawArc(
            color = if (i % 2 == 0) crimson else gold,
            startAngle = i * 42f,
            sweepAngle = 210f,
            useCenter = false,
            topLeft = Offset(c.x - r * (0.76f - i * 0.18f), c.y - r * (0.76f - i * 0.18f)),
            size = Size(r * (1.52f - i * 0.36f), r * (1.52f - i * 0.36f)),
            style = Stroke(r * 0.11f, cap = StrokeCap.Round)
        )
    }
    // Musical ghungroo brass bell dots
    for (i in 0 until 6) {
        val a = (i * 60f) * PI.toFloat() / 180f
        drawCircle(gold, radius = r * 0.08f, center = Offset(c.x + cos(a) * r * 0.46f, c.y + sin(a) * r * 0.46f))
    }
    drawCircle(Color(0xFFFAF2E4), radius = r * 0.12f, center = c)
}

private fun DrawScope.drawKathakaliCrown(c: Offset, r: Float) {
    val emerald = Color(0xFF2FA862)
    val gold = Color(0xFFE5B959)
    val crimson = Color(0xFFC43B32)
    val cream = Color(0xFFFAF4EA)
    // Radiant circular halo behind gilded kireedam crown
    drawCircle(gold, radius = r * 0.66f, center = Offset(c.x, c.y - r * 0.18f))
    drawCircle(crimson, radius = r * 0.50f, center = Offset(c.x, c.y - r * 0.18f))
    // Towering tiered crown peak
    val peak = Path().apply {
        moveTo(c.x - r * 0.24f, c.y - r * 0.28f)
        lineTo(c.x, c.y - r * 0.84f)
        lineTo(c.x + r * 0.24f, c.y - r * 0.28f)
        close()
    }
    drawPath(peak, color = gold)
    // White chutti frame & noble pacha emerald face
    drawOval(cream, Offset(c.x - r * 0.38f, c.y - r * 0.08f), Size(r * 0.76f, r * 0.80f))
    drawOval(emerald, Offset(c.x - r * 0.28f, c.y - r * 0.02f), Size(r * 0.56f, r * 0.64f))
    // Expressive eyes
    drawCircle(cream, radius = r * 0.07f, center = Offset(c.x - r * 0.12f, c.y + r * 0.20f))
    drawCircle(cream, radius = r * 0.07f, center = Offset(c.x + r * 0.12f, c.y + r * 0.20f))
    drawCircle(Color(0xFF1F1A17), radius = r * 0.035f, center = Offset(c.x - r * 0.12f, c.y + r * 0.20f))
    drawCircle(Color(0xFF1F1A17), radius = r * 0.035f, center = Offset(c.x + r * 0.12f, c.y + r * 0.20f))
}

private fun DrawScope.drawPookalam(c: Offset, r: Float) {
    val rings = listOf(
        0.84f to Color(0xFF2D7D4E),
        0.66f to Color(0xFFE59E24),
        0.48f to Color(0xFFC2306E),
        0.30f to Color(0xFFFAF4EA),
        0.15f to Color(0xFFD96428)
    )
    rings.forEach { (factor, col) ->
        drawCircle(col, radius = r * factor, center = c)
    }
    for (i in 0 until 8) {
        rotate(i * 45f, pivot = c) {
            drawOval(Color(0xFFFAF4EA).copy(alpha = 0.78f), Offset(c.x - r * 0.07f, c.y - r * 0.72f), Size(r * 0.14f, r * 0.20f))
        }
    }
}

private fun DrawScope.drawDandiyaGarba(c: Offset, r: Float) {
    val magenta = Color(0xFFD94A82)
    val gold = Color(0xFFE5B34A)
    val teal = Color(0xFF2FA4A8)
    // Glowing concentric Garba lamp ring
    drawCircle(magenta.copy(alpha = 0.35f), radius = r * 0.76f, center = c, style = Stroke(r * 0.08f))
    // Crossed painted wooden Dandiya sticks
    drawLine(gold, Offset(c.x - r * 0.56f, c.y + r * 0.56f), Offset(c.x + r * 0.56f, c.y - r * 0.56f), strokeWidth = r * 0.13f, cap = StrokeCap.Round)
    drawLine(teal, Offset(c.x - r * 0.56f, c.y - r * 0.56f), Offset(c.x + r * 0.56f, c.y + r * 0.56f), strokeWidth = r * 0.13f, cap = StrokeCap.Round)
    // Central glowing spark
    drawCircle(Color(0xFFFFF2B2), radius = r * 0.18f, center = c)
    drawCircle(magenta, radius = r * 0.09f, center = c)
}

// --- Global Culture Country Bespoke Vector Artwork ---

private fun DrawScope.drawHanbok(c: Offset, r: Float) {
    val rose = Color(0xFFD9647E)
    val teal = Color(0xFF1F7A82)
    val gold = Color(0xFFE5B959)
    val cream = Color(0xFFFAF4EA)
    // Flowing bell-shaped Chima skirt
    val skirt = Path().apply {
        moveTo(c.x - r * 0.30f, c.y - r * 0.14f)
        lineTo(c.x + r * 0.30f, c.y - r * 0.14f)
        cubicTo(c.x + r * 0.68f, c.y + r * 0.24f, c.x + r * 0.72f, c.y + r * 0.64f, c.x + r * 0.66f, c.y + r * 0.72f)
        lineTo(c.x - r * 0.66f, c.y + r * 0.72f)
        cubicTo(c.x - r * 0.72f, c.y + r * 0.64f, c.x - r * 0.68f, c.y + r * 0.24f, c.x - r * 0.30f, c.y - r * 0.14f)
        close()
    }
    drawPath(skirt, color = rose)
    // Gold skirt hem trim
    drawLine(gold, Offset(c.x - r * 0.64f, c.y + r * 0.64f), Offset(c.x + r * 0.64f, c.y + r * 0.64f), strokeWidth = r * 0.055f, cap = StrokeCap.Round)
    // Curved Jeogori top jacket
    val jacket = Path().apply {
        moveTo(c.x - r * 0.26f, c.y - r * 0.56f)
        lineTo(c.x + r * 0.26f, c.y - r * 0.56f)
        lineTo(c.x + r * 0.62f, c.y - r * 0.18f)
        lineTo(c.x + r * 0.34f, c.y - r * 0.06f)
        lineTo(c.x - r * 0.34f, c.y - r * 0.06f)
        lineTo(c.x - r * 0.62f, c.y - r * 0.18f)
        close()
    }
    drawPath(jacket, color = teal)
    // White collar & flowing goreum bow ribbon
    drawLine(cream, Offset(c.x - r * 0.18f, c.y - r * 0.56f), Offset(c.x, c.y - r * 0.22f), strokeWidth = r * 0.07f, cap = StrokeCap.Round)
    drawLine(cream, Offset(c.x + r * 0.18f, c.y - r * 0.56f), Offset(c.x, c.y - r * 0.22f), strokeWidth = r * 0.07f, cap = StrokeCap.Round)
    drawLine(gold, Offset(c.x, c.y - r * 0.18f), Offset(c.x - r * 0.14f, c.y + r * 0.26f), strokeWidth = r * 0.06f, cap = StrokeCap.Round)
    drawLine(gold, Offset(c.x, c.y - r * 0.18f), Offset(c.x + r * 0.12f, c.y + r * 0.22f), strokeWidth = r * 0.06f, cap = StrokeCap.Round)
}

private fun DrawScope.drawCarnivalPlume(c: Offset, r: Float) {
    val emerald = Color(0xFF28A360)
    val gold = Color(0xFFE8BA38)
    val cobalt = Color(0xFF2869B0)
    // Fan of exuberant samba feathers
    val angles = listOf(-60f, -30f, 0f, 30f, 60f)
    angles.forEachIndexed { idx, angle ->
        rotate(angle, pivot = Offset(c.x, c.y + r * 0.42f)) {
            val col = when (idx % 3) {
                0 -> emerald
                1 -> gold
                else -> cobalt
            }
            val len = if (idx == 2) r * 1.18f else if (idx == 1 || idx == 3) r * 1.04f else r * 0.88f
            drawOval(col, Offset(c.x - r * 0.12f, c.y + r * 0.42f - len), Size(r * 0.24f, len * 0.82f))
        }
    }
    // Jeweled headpiece band
    drawArc(gold, 190f, 160f, false, Offset(c.x - r * 0.42f, c.y + r * 0.22f), Size(r * 0.84f, r * 0.44f), style = Stroke(r * 0.14f, cap = StrokeCap.Round))
    drawCircle(Color(0xFFFAF4EA), radius = r * 0.10f, center = Offset(c.x, c.y + r * 0.24f))
}

private fun DrawScope.drawVenetianMask(c: Offset, r: Float) {
    val ivory = Color(0xFFFAF4EA)
    val gold = Color(0xFFE5B959)
    val crimson = Color(0xFF9E2438)
    // Decorative mask wings & half-face silhouette
    val mask = Path().apply {
        moveTo(c.x - r * 0.78f, c.y - r * 0.16f)
        cubicTo(c.x - r * 0.54f, c.y - r * 0.56f, c.x - r * 0.14f, c.y - r * 0.34f, c.x, c.y - r * 0.18f)
        cubicTo(c.x + r * 0.14f, c.y - r * 0.34f, c.x + r * 0.54f, c.y - r * 0.56f, c.x + r * 0.78f, c.y - r * 0.16f)
        cubicTo(c.x + r * 0.68f, c.y + r * 0.36f, c.x + r * 0.28f, c.y + r * 0.38f, c.x, c.y + r * 0.18f)
        cubicTo(c.x - r * 0.28f, c.y + r * 0.38f, c.x - r * 0.68f, c.y + r * 0.36f, c.x - r * 0.78f, c.y - r * 0.16f)
        close()
    }
    drawPath(mask, color = ivory)
    drawPath(mask, color = gold, style = Stroke(r * 0.08f, join = StrokeJoin.Round))
    // Expressive eye openings
    drawOval(Color(0xFF1F1714), Offset(c.x - r * 0.44f, c.y - r * 0.14f), Size(r * 0.28f, r * 0.17f))
    drawOval(Color(0xFF1F1714), Offset(c.x + r * 0.16f, c.y - r * 0.14f), Size(r * 0.28f, r * 0.17f))
    // Forehead ruby jewel & golden crest
    drawCircle(crimson, radius = r * 0.10f, center = Offset(c.x, c.y - r * 0.26f))
    // Elegant stick handle
    drawLine(gold, Offset(c.x + r * 0.58f, c.y + r * 0.24f), Offset(c.x + r * 0.80f, c.y + r * 0.74f), strokeWidth = r * 0.08f, cap = StrokeCap.Round)
}

private fun DrawScope.drawDotArtSongline(c: Offset, r: Float) {
    val ochre = Color(0xFFD96E32)
    val gold = Color(0xFFE8B43C)
    val cream = Color(0xFFFAF2E4)
    val dark = Color(0xFF281E18)
    // Earth backdrop
    drawCircle(dark, radius = r * 0.84f, center = c)
    // Concentric ochre waterhole rings
    drawCircle(ochre, radius = r * 0.52f, center = c, style = Stroke(r * 0.07f))
    drawCircle(gold, radius = r * 0.30f, center = c, style = Stroke(r * 0.06f))
    drawCircle(cream, radius = r * 0.12f, center = c)
    // Radiating dot rings honoring Songline storytelling
    for (i in 0 until 16) {
        val a = (i * 22.5f) * PI.toFloat() / 180f
        drawCircle(cream, radius = r * 0.045f, center = Offset(c.x + cos(a) * r * 0.70f, c.y + sin(a) * r * 0.70f))
    }
    for (i in 0 until 10) {
        val a = (i * 36f + 18f) * PI.toFloat() / 180f
        drawCircle(gold, radius = r * 0.04f, center = Offset(c.x + cos(a) * r * 0.41f, c.y + sin(a) * r * 0.41f))
    }
}

private fun DrawScope.drawSemaSkirt(c: Offset, r: Float) {
    val ivory = Color(0xFFFAF4EA)
    val ochre = Color(0xFFC99658)
    val teal = Color(0xFF26828C)
    // Billowing conical white Tennure skirt
    val skirt = Path().apply {
        moveTo(c.x - r * 0.16f, c.y - r * 0.16f)
        lineTo(c.x + r * 0.16f, c.y - r * 0.16f)
        lineTo(c.x + r * 0.74f, c.y + r * 0.54f)
        quadraticTo(c.x, c.y + r * 0.76f, c.x - r * 0.74f, c.y + r * 0.54f)
        close()
    }
    drawPath(skirt, color = ivory)
    // Inner teal swirling motion arcs
    drawArc(teal.copy(alpha = 0.55f), 20f, 140f, false, Offset(c.x - r * 0.56f, c.y + r * 0.18f), Size(r * 1.12f, r * 0.42f), style = Stroke(r * 0.05f, cap = StrokeCap.Round))
    // Outstretched arms (one skyward, one earthward)
    drawLine(ivory, Offset(c.x, c.y - r * 0.16f), Offset(c.x - r * 0.56f, c.y - r * 0.48f), strokeWidth = r * 0.08f, cap = StrokeCap.Round)
    drawLine(ivory, Offset(c.x, c.y - r * 0.16f), Offset(c.x + r * 0.56f, c.y + r * 0.02f), strokeWidth = r * 0.08f, cap = StrokeCap.Round)
    // Tall felt Sikke hat
    drawRoundRect(ochre, Offset(c.x - r * 0.11f, c.y - r * 0.74f), Size(r * 0.22f, r * 0.46f), CornerRadius(r * 0.06f))
    drawCircle(ivory, radius = r * 0.10f, center = Offset(c.x, c.y - r * 0.26f))
}

private fun DrawScope.drawOlympicTorch(c: Offset, r: Float) {
    val flame = Color(0xFFF39C12)
    val core = Color(0xFFFFF2B2)
    val gold = Color(0xFFE5B959)
    val olive = Color(0xFF5FA368)
    // Sweeping flame
    val fPath = Path().apply {
        moveTo(c.x, c.y - r * 0.78f)
        cubicTo(c.x + r * 0.34f, c.y - r * 0.36f, c.x + r * 0.24f, c.y - r * 0.08f, c.x, c.y - r * 0.02f)
        cubicTo(c.x - r * 0.24f, c.y - r * 0.08f, c.x - r * 0.34f, c.y - r * 0.36f, c.x, c.y - r * 0.78f)
        close()
    }
    drawPath(fPath, color = flame)
    drawCircle(core, radius = r * 0.12f, center = Offset(c.x, c.y - r * 0.22f))
    // Golden torch bowl & handle
    val handle = Path().apply {
        moveTo(c.x - r * 0.24f, c.y - r * 0.04f)
        lineTo(c.x + r * 0.24f, c.y - r * 0.04f)
        lineTo(c.x + r * 0.09f, c.y + r * 0.72f)
        lineTo(c.x - r * 0.09f, c.y + r * 0.72f)
        close()
    }
    drawPath(handle, color = gold)
    // Subtle flanking olive leaves
    for (dir in listOf(-1f, 1f)) {
        rotate(dir * 32f, pivot = Offset(c.x + dir * r * 0.38f, c.y + r * 0.30f)) {
            drawOval(olive, Offset(c.x + dir * r * 0.38f - r * 0.16f, c.y + r * 0.22f), Size(r * 0.32f, r * 0.16f))
        }
    }
}

private fun DrawScope.drawGizaPyramids(c: Offset, r: Float) {
    val sunlit = Color(0xFFE0B46E)
    val shaded = Color(0xFFA6783A)
    val sun = Color(0xFFF5CA6B)
    val nile = Color(0xFF2869A3)
    // Solar disc above horizon
    drawCircle(sun, radius = r * 0.22f, center = Offset(c.x + r * 0.42f, c.y - r * 0.44f))
    // Smaller background pyramid
    val smallL = Path().apply {
        moveTo(c.x - r * 0.38f, c.y - r * 0.18f)
        lineTo(c.x - r * 0.78f, c.y + r * 0.42f)
        lineTo(c.x - r * 0.38f, c.y + r * 0.42f)
        close()
    }
    drawPath(smallL, color = sunlit.copy(alpha = 0.85f))
    val smallR = Path().apply {
        moveTo(c.x - r * 0.38f, c.y - r * 0.18f)
        lineTo(c.x + r * 0.02f, c.y + r * 0.42f)
        lineTo(c.x - r * 0.38f, c.y + r * 0.42f)
        close()
    }
    drawPath(smallR, color = shaded.copy(alpha = 0.85f))
    // Great Pyramid foreground
    val mainL = Path().apply {
        moveTo(c.x + r * 0.14f, c.y - r * 0.48f)
        lineTo(c.x - r * 0.42f, c.y + r * 0.44f)
        lineTo(c.x + r * 0.14f, c.y + r * 0.44f)
        close()
    }
    drawPath(mainL, color = sunlit)
    val mainR = Path().apply {
        moveTo(c.x + r * 0.14f, c.y - r * 0.48f)
        lineTo(c.x + r * 0.72f, c.y + r * 0.44f)
        lineTo(c.x + r * 0.14f, c.y + r * 0.44f)
        close()
    }
    drawPath(mainR, color = shaded)
    // Flowing Nile ribbon beneath
    drawLine(nile, Offset(c.x - r * 0.82f, c.y + r * 0.56f), Offset(c.x + r * 0.82f, c.y + r * 0.56f), strokeWidth = r * 0.12f, cap = StrokeCap.Round)
}

private fun DrawScope.drawRunestoneKnot(c: Offset, r: Float) {
    val slate = Color(0xFF4A6B82)
    val ochre = Color(0xFFD9724A)
    val ivory = Color(0xFFFAF2E4)
    // Standing weathered runestone arch
    val stone = Path().apply {
        moveTo(c.x - r * 0.48f, c.y + r * 0.68f)
        lineTo(c.x - r * 0.44f, c.y - r * 0.24f)
        quadraticTo(c.x, c.y - r * 0.90f, c.x + r * 0.44f, c.y - r * 0.24f)
        lineTo(c.x + r * 0.48f, c.y + r * 0.68f)
        close()
    }
    drawPath(stone, color = slate)
    drawPath(stone, color = ochre, style = Stroke(r * 0.08f, join = StrokeJoin.Round))
    // Carved geometric Nordic rune in center
    drawLine(ivory, Offset(c.x, c.y - r * 0.36f), Offset(c.x, c.y + r * 0.42f), strokeWidth = r * 0.08f, cap = StrokeCap.Round)
    drawLine(ivory, Offset(c.x, c.y - r * 0.18f), Offset(c.x + r * 0.22f, c.y - r * 0.36f), strokeWidth = r * 0.07f, cap = StrokeCap.Round)
    drawLine(ivory, Offset(c.x, c.y + r * 0.02f), Offset(c.x - r * 0.22f, c.y - r * 0.16f), strokeWidth = r * 0.07f, cap = StrokeCap.Round)
    drawLine(ivory, Offset(c.x, c.y + r * 0.04f), Offset(c.x + r * 0.20f, c.y + r * 0.26f), strokeWidth = r * 0.07f, cap = StrokeCap.Round)
}
