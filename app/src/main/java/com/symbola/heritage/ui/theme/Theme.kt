package com.symbola.heritage.ui.theme

import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import com.symbola.heritage.data.model.ThemeMode

private val LightColors = lightColorScheme(
    primary = TerracottaPrimary,
    onPrimary = CardWhite,
    primaryContainer = TerracottaSoft,
    onPrimaryContainer = TerracottaDark,
    secondary = PeacockTeal,
    onSecondary = CardWhite,
    secondaryContainer = PeacockSoft,
    onSecondaryContainer = PeacockTeal,
    tertiary = AntiqueGold,
    onTertiary = CardWhite,
    tertiaryContainer = GoldSoft,
    onTertiaryContainer = ColorTokens.GoldInk,
    background = ParchmentBg,
    onBackground = EspressoInk,
    surface = CardWhite,
    onSurface = EspressoInk,
    surfaceVariant = SandstoneSurface,
    onSurfaceVariant = StoneMuted,
    outline = ParchmentDivider,
    outlineVariant = ParchmentDivider,
    error = ErrorCrimson,
    onError = CardWhite,
    errorContainer = ErrorSoft,
    onErrorContainer = ErrorCrimson
)

private val DarkColors = darkColorScheme(
    primary = OchreTerracotta,
    onPrimary = ObsidianBg,
    primaryContainer = OchreContainer,
    onPrimaryContainer = IvoryText,
    secondary = CeladonTeal,
    onSecondary = ObsidianBg,
    secondaryContainer = CeladonContainer,
    onSecondaryContainer = IvoryText,
    tertiary = MuseumGold,
    onTertiary = ObsidianBg,
    tertiaryContainer = GoldContainer,
    onTertiaryContainer = MuseumGold,
    background = ObsidianBg,
    onBackground = IvoryText,
    surface = ObsidianCard,
    onSurface = IvoryText,
    surfaceVariant = ObsidianElevated,
    onSurfaceVariant = WarmTaupe,
    outline = ObsidianDivider,
    outlineVariant = ObsidianDivider,
    error = OchreTerracotta,
    onError = ObsidianBg,
    errorContainer = OchreContainer,
    onErrorContainer = IvoryText
)

private object ColorTokens {
    val GoldInk = androidx.compose.ui.graphics.Color(0xFF5E410A)
}

@Composable
fun SymbolaTheme(
    themeMode: ThemeMode = ThemeMode.SYSTEM,
    content: @Composable () -> Unit
) {
    val darkTheme = when (themeMode) {
        ThemeMode.SYSTEM -> isSystemInDarkTheme()
        ThemeMode.LIGHT -> false
        ThemeMode.DARK -> true
    }

    MaterialTheme(
        colorScheme = if (darkTheme) DarkColors else LightColors,
        typography = SymbolaTypography,
        content = content
    )
}
