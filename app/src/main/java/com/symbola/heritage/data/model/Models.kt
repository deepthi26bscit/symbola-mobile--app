package com.symbola.heritage.data.model

import androidx.compose.ui.graphics.Color

enum class Category(val label: String, val pluralLabel: String) {
    SYMBOL("Symbol", "Symbols"),
    TRADITION("Tradition", "Traditions"),
    HERITAGE("Heritage", "Living Heritage"),
    TRADITIONAL_ART("Traditional Art", "Traditional Arts"),
    RELIGION("Religion", "Religion & Faith"),
    HISTORY("History", "History"),
    MONUMENTS("Monuments", "Monuments")
}

enum class Region(val label: String, val shortLabel: String, val accentHex: Long) {
    ASIA("Asia & Himalayas", "Asia", 0xFF9E3E2A),
    AFRICA("Africa", "Africa", 0xFFB86B22),
    EUROPE("Europe & Celtic", "Europe", 0xFF2F5D62),
    AMERICAS("The Americas", "Americas", 0xFF6B3E52),
    MIDDLE_EAST("Middle East & Med.", "Middle East", 0xFF1D4E6E),
    OCEANIA("Oceania & Pacific", "Oceania", 0xFF2A6F5B)
}

enum class SortOrder(val label: String) {
    ALPHABETICAL("A–Z"),
    REGION("By Region"),
    OLDEST("Oldest First")
}

enum class ThemeMode(val label: String) {
    SYSTEM("System"),
    LIGHT("Light"),
    DARK("Dark")
}

enum class QuizMode(val label: String, val description: String) {
    ALL("All Topics", "Symbols, traditions & global heritage"),
    SYMBOLS("Symbol Meanings", "Decode sacred & historic emblems"),
    ORIGINS("Origins & Regions", "Trace where icons first emerged"),
    TRADITIONS("Traditions & Crafts", "Festivals, rituals & living arts")
}

data class ColorMeaning(
    val name: String,
    val hex: Long,
    val meaning: String
)

data class CulturalNotification(
    val id: String,
    val title: String,
    val message: String,
    val tag: String,
    val timeLabel: String,
    val linkedItemId: String? = null
)

data class HeritageItem(
    val id: String,
    val title: String,
    val nativeOrAltName: String,
    val pronunciation: String,
    val category: Category,
    val region: Region,
    val origin: String,
    val eraLabel: String,
    val sortYear: Int, // Negative for BCE
    val shortTagline: String,
    val coreMeaning: String,
    val historicalContext: String,
    val traditionsAndUsage: String,
    val funFacts: List<String>,
    val colorSymbolism: List<ColorMeaning>,
    val tags: List<String>,
    val relatedIds: List<String>,
    val accentHex: Long,
    val secondaryAccentHex: Long,
    val unescoOrStatus: String? = null,
    val seasonOrTiming: String? = null,
    val culturalNote: String? = null
) {
    val accentColor: Color get() = Color(accentHex)
    val secondaryAccentColor: Color get() = Color(secondaryAccentHex)
}

data class QuizQuestion(
    val id: String,
    val mode: QuizMode,
    val question: String,
    val options: List<String>,
    val correctIndex: Int,
    val explanation: String,
    val visualItemId: String? = null
)

data class TimelineMilestone(
    val id: String,
    val yearLabel: String,
    val title: String,
    val region: Region,
    val summary: String,
    val relatedItemId: String
)

data class AchievementBadge(
    val id: String,
    val title: String,
    val description: String,
    val iconKey: String,
    val requirement: String
)

enum class ReportStatus(val label: String) {
    OPEN("Open"),
    REVIEWED("Reviewed"),
    RESOLVED("Resolved")
}

data class AdminReport(
    val id: String,
    val title: String,
    val category: String,
    val details: String,
    val createdLabel: String,
    val relatedItemId: String? = null,
    val severity: String = "Normal"
)
