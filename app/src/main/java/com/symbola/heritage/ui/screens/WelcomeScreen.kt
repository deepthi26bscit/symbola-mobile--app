package com.symbola.heritage.ui.screens

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.core.FastOutSlowInEasing
import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.animation.core.tween
import androidx.compose.animation.fadeIn
import androidx.compose.animation.slideInVertically
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.navigationBarsPadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.rounded.ArrowForward
import androidx.compose.material.icons.automirrored.rounded.Login
import androidx.compose.material.icons.rounded.AutoAwesome
import androidx.compose.material.icons.rounded.PersonAdd
import androidx.compose.material.icons.rounded.Public
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.symbola.heritage.data.repository.HeritageRepository
import com.symbola.heritage.ui.components.CulturalPatternBackdrop
import com.symbola.heritage.ui.components.OrnamentalLotusDivider
import com.symbola.heritage.ui.components.SymbolaLogoMark

@Composable
fun WelcomeScreen(
    onLoginClick: () -> Unit,
    onSignUpClick: () -> Unit,
    onContinueAsGuest: () -> Unit,
    onOpenTour: (() -> Unit)? = null
) {
    var visible by remember { mutableStateOf(false) }
    LaunchedEffect(Unit) { visible = true }

    val logoScale by animateFloatAsState(
        targetValue = if (visible) 1f else 0.86f,
        animationSpec = tween(durationMillis = 650, easing = FastOutSlowInEasing),
        label = "welcome_logo_scale"
    )
    val logoAlpha by animateFloatAsState(
        targetValue = if (visible) 1f else 0f,
        animationSpec = tween(durationMillis = 600),
        label = "welcome_logo_alpha"
    )

    val ivory = Color(0xFFFAF4EA)
    val antiqueGold = Color(0xFFE5B959)
    val softGold = Color(0xFFF5D894)
    val mutedIvory = Color(0xFFE6D8C6)
    val espressoInk = Color(0xFF231512)

    val totalEntries = remember { HeritageRepository.allItems.size }
    val totalCountries = remember { HeritageRepository.worldCountries.size }

    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(
                Brush.verticalGradient(
                    colors = listOf(
                        Color(0xFF1D120F),
                        Color(0xFF5D2316),
                        Color(0xFF7B2C1C),
                        Color(0xFF183F40)
                    )
                )
            )
    ) {
        // Ornamental mandala & Zellige geometric motif backdrop
        CulturalPatternBackdrop(
            modifier = Modifier.fillMaxSize(),
            lineColor = antiqueGold.copy(alpha = 0.20f),
            accentColor = ivory.copy(alpha = 0.08f)
        )

        // Subtle dark vignette at bottom for crisp button contrast
        Box(
            modifier = Modifier
                .fillMaxSize()
                .background(
                    Brush.verticalGradient(
                        0.0f to Color.Transparent,
                        0.55f to Color.Transparent,
                        1.0f to Color(0xFF120C0A).copy(alpha = 0.58f)
                    )
                )
        )

        Column(
            modifier = Modifier
                .fillMaxSize()
                .statusBarsPadding()
                .navigationBarsPadding()
                .verticalScroll(rememberScrollState())
                .padding(horizontal = 24.dp, vertical = 18.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.SpaceBetween
        ) {
            // Top subtle heritage bar
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .widthIn(max = 460.dp),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Surface(
                    shape = RoundedCornerShape(50),
                    color = Color.White.copy(alpha = 0.10f),
                    border = BorderStroke(1.dp, antiqueGold.copy(alpha = 0.35f))
                ) {
                    Row(
                        modifier = Modifier.padding(horizontal = 12.dp, vertical = 6.dp),
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(6.dp)
                    ) {
                        Icon(
                            imageVector = Icons.Rounded.Public,
                            contentDescription = null,
                            tint = softGold,
                            modifier = Modifier.size(14.dp)
                        )
                        Text(
                            text = "WORLD HERITAGE ATLAS",
                            style = MaterialTheme.typography.labelSmall,
                            color = softGold,
                            letterSpacing = 1.1.sp,
                            fontWeight = FontWeight.SemiBold
                        )
                    }
                }

                if (onOpenTour != null) {
                    TextButton(onClick = onOpenTour) {
                        Text(
                            text = "Quick Tour",
                            style = MaterialTheme.typography.labelLarge,
                            color = mutedIvory
                        )
                    }
                }
            }

            // Center hero: App Logo + App Name + Tagline
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .widthIn(max = 460.dp)
                    .padding(vertical = 28.dp),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                SymbolaLogoMark(
                    showAuraRing = true,
                    modifier = Modifier
                        .size(176.dp)
                        .graphicsLayer {
                            scaleX = logoScale
                            scaleY = logoScale
                            alpha = logoAlpha
                        }
                )

                Spacer(modifier = Modifier.height(22.dp))

                AnimatedVisibility(
                    visible = visible,
                    enter = fadeIn(tween(600, delayMillis = 120)) +
                        slideInVertically(tween(600, delayMillis = 120)) { it / 4 }
                ) {
                    Column(horizontalAlignment = Alignment.CenterHorizontally) {
                        Text(
                            text = "Symbola",
                            style = MaterialTheme.typography.displayLarge.copy(
                                fontSize = 44.sp,
                                lineHeight = 48.sp,
                                letterSpacing = 0.6.sp
                            ),
                            color = ivory,
                            textAlign = TextAlign.Center
                        )

                        Spacer(modifier = Modifier.height(6.dp))

                        Text(
                            text = "CULTURE & HERITAGE",
                            style = MaterialTheme.typography.titleSmall.copy(
                                letterSpacing = 2.6.sp,
                                fontWeight = FontWeight.Bold
                            ),
                            color = softGold,
                            textAlign = TextAlign.Center
                        )

                        Spacer(modifier = Modifier.height(16.dp))

                        OrnamentalLotusDivider(
                            modifier = Modifier
                                .fillMaxWidth(0.58f)
                                .height(16.dp),
                            color = antiqueGold
                        )

                        Spacer(modifier = Modifier.height(16.dp))

                        Text(
                            text = "Discover the stories, meanings, and living traditions behind cultural symbols from around the world.",
                            style = MaterialTheme.typography.bodyLarge,
                            color = mutedIvory,
                            textAlign = TextAlign.Center,
                            modifier = Modifier.padding(horizontal = 8.dp)
                        )

                        Spacer(modifier = Modifier.height(22.dp))

                        // Compact heritage highlight pills
                        Row(
                            horizontalArrangement = Arrangement.spacedBy(8.dp),
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            WelcomeStatChip(label = "$totalEntries Entries")
                            WelcomeStatChip(label = "$totalCountries Countries")
                            WelcomeStatChip(label = "6 Regions")
                        }
                    }
                }
            }

            // Bottom action buttons: Login, Sign Up, Guest
            AnimatedVisibility(
                visible = visible,
                enter = fadeIn(tween(650, delayMillis = 260)) +
                    slideInVertically(tween(650, delayMillis = 260)) { it / 3 }
            ) {
                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .widthIn(max = 460.dp),
                    horizontalAlignment = Alignment.CenterHorizontally,
                    verticalArrangement = Arrangement.spacedBy(12.dp)
                ) {
                    // Primary Login CTA
                    Button(
                        onClick = onLoginClick,
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(56.dp),
                        shape = RoundedCornerShape(16.dp),
                        colors = ButtonDefaults.buttonColors(
                            containerColor = antiqueGold,
                            contentColor = espressoInk
                        ),
                        elevation = ButtonDefaults.buttonElevation(
                            defaultElevation = 4.dp,
                            pressedElevation = 1.dp
                        )
                    ) {
                        Icon(
                            imageVector = Icons.AutoMirrored.Rounded.Login,
                            contentDescription = null,
                            modifier = Modifier.size(20.dp)
                        )
                        Spacer(modifier = Modifier.width(10.dp))
                        Text(
                            text = "Login",
                            style = MaterialTheme.typography.titleMedium,
                            fontWeight = FontWeight.Bold
                        )
                    }

                    // Secondary Sign Up CTA
                    OutlinedButton(
                        onClick = onSignUpClick,
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(56.dp),
                        shape = RoundedCornerShape(16.dp),
                        border = BorderStroke(1.5.dp, antiqueGold.copy(alpha = 0.78f)),
                        colors = ButtonDefaults.outlinedButtonColors(
                            containerColor = Color.White.copy(alpha = 0.08f),
                            contentColor = ivory
                        )
                    ) {
                        Icon(
                            imageVector = Icons.Rounded.PersonAdd,
                            contentDescription = null,
                            modifier = Modifier.size(20.dp),
                            tint = softGold
                        )
                        Spacer(modifier = Modifier.width(10.dp))
                        Text(
                            text = "Sign Up",
                            style = MaterialTheme.typography.titleMedium,
                            fontWeight = FontWeight.SemiBold,
                            color = ivory
                        )
                    }

                    Spacer(modifier = Modifier.height(2.dp))

                    // Frictionless guest entry
                    TextButton(onClick = onContinueAsGuest) {
                        Text(
                            text = "Continue as Guest",
                            style = MaterialTheme.typography.labelLarge,
                            color = softGold,
                            fontWeight = FontWeight.SemiBold
                        )
                        Spacer(modifier = Modifier.width(4.dp))
                        Icon(
                            imageVector = Icons.AutoMirrored.Rounded.ArrowForward,
                            contentDescription = null,
                            tint = softGold,
                            modifier = Modifier.size(16.dp)
                        )
                    }

                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(5.dp)
                    ) {
                        Icon(
                            imageVector = Icons.Rounded.AutoAwesome,
                            contentDescription = null,
                            tint = antiqueGold.copy(alpha = 0.75f),
                            modifier = Modifier.size(12.dp)
                        )
                        Text(
                            text = "100% Offline • Curated World Heritage",
                            style = MaterialTheme.typography.labelSmall,
                            color = mutedIvory.copy(alpha = 0.72f),
                            textAlign = TextAlign.Center
                        )
                    }
                }
            }
        }
    }
}

@Composable
private fun WelcomeStatChip(label: String) {
    Surface(
        shape = RoundedCornerShape(50),
        color = Color.White.copy(alpha = 0.10f),
        border = BorderStroke(1.dp, Color(0xFFE5B959).copy(alpha = 0.30f))
    ) {
        Text(
            text = label,
            style = MaterialTheme.typography.labelMedium,
            color = Color(0xFFFAF4EA),
            fontWeight = FontWeight.Medium,
            modifier = Modifier.padding(horizontal = 12.dp, vertical = 6.dp)
        )
    }
}
