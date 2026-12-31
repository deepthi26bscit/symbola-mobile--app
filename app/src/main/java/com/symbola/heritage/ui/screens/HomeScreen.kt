package com.symbola.heritage.ui.screens

import androidx.compose.animation.animateContentSize
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.BoxWithConstraints
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.pager.HorizontalPager
import androidx.compose.foundation.pager.rememberPagerState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.rounded.ArrowForward
import androidx.compose.material.icons.rounded.AutoAwesome
import androidx.compose.material.icons.rounded.Bookmark
import androidx.compose.material.icons.rounded.BookmarkBorder
import androidx.compose.material.icons.rounded.DarkMode
import androidx.compose.material.icons.rounded.Dashboard
import androidx.compose.material.icons.rounded.Explore
import androidx.compose.material.icons.rounded.Notifications
import androidx.compose.material3.Badge
import androidx.compose.material3.BadgedBox
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.ModalBottomSheet
import androidx.compose.material3.TextButton
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.compose.material.icons.rounded.LightMode
import androidx.compose.material.icons.rounded.Public
import androidx.compose.material.icons.rounded.Quiz
import androidx.compose.material.icons.rounded.Search
import androidx.compose.material.icons.rounded.SwapHoriz
import androidx.compose.material.icons.rounded.TempleHindu
import androidx.compose.material.icons.rounded.Timeline
import androidx.compose.material.icons.rounded.Verified
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.alpha
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.text.font.FontStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.symbola.heritage.data.model.Category
import com.symbola.heritage.data.model.HeritageItem
import com.symbola.heritage.data.model.Region
import com.symbola.heritage.data.model.ThemeMode
import com.symbola.heritage.data.repository.HeritageRepository
import com.symbola.heritage.ui.components.CategoryPill
import com.symbola.heritage.ui.components.CulturalPatternBackdrop
import com.symbola.heritage.ui.components.HeritageArtworkMedallion
import com.symbola.heritage.ui.components.HeritageRowCard
import com.symbola.heritage.ui.components.OrnamentalLotusDivider
import com.symbola.heritage.ui.components.SectionHeader
import com.symbola.heritage.viewmodel.SymbolaUiState

private data class ThemeShortcut(
    val label: String,
    val query: String,
    val colorHex: Long
)

private val culturalThemes = listOf(
    ThemeShortcut("Protection", "protection", 0xFF1A4F8B),
    ThemeShortcut("Renewal", "renewal", 0xFF2E7D5B),
    ThemeShortcut("Balance", "balance", 0xFF9E3E2A),
    ThemeShortcut("Ancestry", "ancest", 0xFF6B3E52),
    ThemeShortcut("Wisdom", "wisdom", 0xFFB86B22),
    ThemeShortcut("Living Craft", "craft", 0xFF1E4D4E)
)

private fun representativeItemForRegion(region: Region): HeritageItem {
    val preferredId = when (region) {
        Region.ASIA -> "lotus"
        Region.AFRICA -> "sankofa"
        Region.EUROPE -> "triquetra"
        Region.AMERICAS -> "chakana"
        Region.MIDDLE_EAST -> "zellige"
        Region.OCEANIA -> "koru"
    }
    return HeritageRepository.getItemById(preferredId)
        ?: HeritageRepository.allItems.first { it.region == region }
}

private data class SpotlightSlide(
    val badge: String,
    val ctaLabel: String,
    val item: HeritageItem
)

@Composable
fun HomeScreen(
    uiState: SymbolaUiState,
    onItemClick: (String) -> Unit,
    onToggleBookmark: (String) -> Unit,
    onOpenExplore: (Category?, Region?) -> Unit,
    onOpenSearchWithQuery: (String) -> Unit,
    onOpenDashboard: () -> Unit,
    onOpenEncyclopedia: () -> Unit,
    onOpenTamilNadu: () -> Unit,
    onOpenIndianCulture: () -> Unit,
    onOpenGlobalCulture: () -> Unit,
    onOpenQuiz: () -> Unit,
    onOpenTimeline: () -> Unit,
    onOpenCompare: () -> Unit,
    onCycleTheme: () -> Unit,
    onMarkNotificationRead: (String) -> Unit,
    onMarkAllNotificationsRead: () -> Unit
) {
    var showNotificationsSheet by remember { mutableStateOf(false) }
    val dailyItem = uiState.symbolOfTheDay
    val featuredFestival = HeritageRepository.getItemById("diwali") ?: HeritageRepository.traditions.first()
    val featuredCraft = HeritageRepository.getItemById("kente") ?: HeritageRepository.livingHeritage.first()
    val spotlightSlides = listOf(
        SpotlightSlide("SYMBOL OF THE DAY", "Explore Meaning", dailyItem),
        SpotlightSlide("FESTIVAL SPOTLIGHT", "View Tradition", featuredFestival),
        SpotlightSlide("UNESCO LIVING CRAFT", "Discover Craft", featuredCraft)
    )
    val symbolsInFocus = listOf("nazar", "kintsugi", "daruma", "eye_of_horus", "enso", "mandala")
        .mapNotNull { HeritageRepository.getItemById(it) }
    val featuredTraditions = HeritageRepository.traditions.take(8)
    val livingHighlights = HeritageRepository.livingHeritage.take(6)

    BoxWithConstraints(
        modifier = Modifier
            .fillMaxSize()
            .background(MaterialTheme.colorScheme.background)
    ) {
        val isWide = maxWidth >= 600.dp
        val horizontalPadding = if (isWide) 28.dp else 18.dp
        val maxContentWidth = if (isWide) 980.dp else 640.dp

        Box(modifier = Modifier.fillMaxSize(), contentAlignment = Alignment.TopCenter) {
            LazyColumn(
                modifier = Modifier
                    .fillMaxSize()
                    .widthIn(max = maxContentWidth),
                contentPadding = PaddingValues(bottom = 32.dp),
                verticalArrangement = Arrangement.spacedBy(24.dp)
            ) {
                // 1. Ornamental Illustrated Masthead Header + Integrated Search Bar
                item {
                    HomeCulturalHeroHeader(
                        themeMode = uiState.themeMode,
                        exploredCount = uiState.exploredIds.size,
                        totalCount = HeritageRepository.allItems.size,
                        unreadNotifications = uiState.unreadNotificationCount,
                        horizontalPadding = horizontalPadding,
                        onSearchTap = { onOpenSearchWithQuery("") },
                        onOpenDashboard = onOpenDashboard,
                        onOpenNotifications = { showNotificationsSheet = true },
                        onCycleTheme = onCycleTheme
                    )
                }

                // 2. Interactive Spotlight Deck (HorizontalPager)
                item {
                    SpotlightCarousel(
                        slides = spotlightSlides,
                        bookmarkedIds = uiState.bookmarkedIds,
                        horizontalPadding = horizontalPadding,
                        onItemClick = onItemClick,
                        onToggleBookmark = onToggleBookmark
                    )
                }

                // 3. Curated Theme Quick Filters
                item {
                    Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
                        SectionHeader(
                            title = "Explore by Meaning",
                            subtitle = "Jump straight to timeless themes",
                            modifier = Modifier.padding(horizontal = horizontalPadding)
                        )
                        LazyRow(
                            contentPadding = PaddingValues(horizontal = horizontalPadding),
                            horizontalArrangement = Arrangement.spacedBy(10.dp)
                        ) {
                            items(culturalThemes) { theme ->
                                ThemeMeaningPill(
                                    theme = theme,
                                    onClick = { onOpenSearchWithQuery(theme.query) }
                                )
                            }
                        }
                    }
                }

                // 4. Quick Navigation Bento Deck (Atlas, Quiz, Timeline)
                item {
                    QuickNavigationBento(
                        totalEntries = HeritageRepository.allItems.size,
                        bestQuizPercent = uiState.bestQuizScorePercent,
                        savedCount = uiState.bookmarkedIds.size,
                        isWide = isWide,
                        horizontalPadding = horizontalPadding,
                        onOpenAtlas = { onOpenExplore(null, null) },
                        onOpenQuiz = onOpenQuiz,
                        onOpenTimeline = onOpenTimeline,
                        onOpenCompare = onOpenCompare
                    )
                }

                // 4b. Featured Tamil Nadu & Indian Culture Spotlight Banners
                item {
                    Column(
                        modifier = Modifier.padding(horizontal = horizontalPadding),
                        verticalArrangement = Arrangement.spacedBy(12.dp)
                    ) {
                        TamilNaduSpotlightBanner(
                            count = HeritageRepository.getTamilNaduItems().size,
                            onClick = onOpenTamilNadu
                        )
                        IndianCultureSpotlightBanner(
                            count = HeritageRepository.getIndianCultureItems().size,
                            onClick = onOpenIndianCulture
                        )
                        GlobalCultureSpotlightBanner(
                            countryCount = HeritageRepository.worldCountries.size,
                            onClick = onOpenGlobalCulture
                        )
                    }
                }

                // 5. Explore by World Region (Illustrated Cultural Watermarks)
                item {
                    Column(verticalArrangement = Arrangement.spacedBy(12.dp)) {
                        SectionHeader(
                            title = "World Heritage Regions",
                            subtitle = "Six interconnected cultural corridors",
                            actionLabel = "View atlas",
                            onActionClick = { onOpenExplore(null, null) },
                            modifier = Modifier.padding(horizontal = horizontalPadding)
                        )
                        if (isWide) {
                            Column(
                                modifier = Modifier.padding(horizontal = horizontalPadding),
                                verticalArrangement = Arrangement.spacedBy(12.dp)
                            ) {
                                Region.entries.chunked(3).forEach { rowRegions ->
                                    Row(
                                        modifier = Modifier.fillMaxWidth(),
                                        horizontalArrangement = Arrangement.spacedBy(12.dp)
                                    ) {
                                        rowRegions.forEach { region ->
                                            IllustratedRegionCard(
                                                region = region,
                                                representative = representativeItemForRegion(region),
                                                itemCount = HeritageRepository.getCountByRegion(region),
                                                onClick = { onOpenExplore(null, region) },
                                                modifier = Modifier.weight(1f)
                                            )
                                        }
                                    }
                                }
                            }
                        } else {
                            LazyRow(
                                contentPadding = PaddingValues(horizontal = horizontalPadding),
                                horizontalArrangement = Arrangement.spacedBy(12.dp)
                            ) {
                                items(Region.entries) { region ->
                                    IllustratedRegionCard(
                                        region = region,
                                        representative = representativeItemForRegion(region),
                                        itemCount = HeritageRepository.getCountByRegion(region),
                                        onClick = { onOpenExplore(null, region) },
                                        modifier = Modifier.width(166.dp)
                                    )
                                }
                            }
                        }
                    }
                }

                // 6. Recently Explored Strip (when user has history)
                if (uiState.recentlyViewedItems.isNotEmpty()) {
                    item {
                        Column(verticalArrangement = Arrangement.spacedBy(12.dp)) {
                            SectionHeader(
                                title = "Continue Reading",
                                subtitle = "Pick up your cultural journey",
                                modifier = Modifier.padding(horizontal = horizontalPadding)
                            )
                            LazyRow(
                                contentPadding = PaddingValues(horizontal = horizontalPadding),
                                horizontalArrangement = Arrangement.spacedBy(14.dp)
                            ) {
                                items(uiState.recentlyViewedItems.take(8), key = { it.id }) { item ->
                                    RecentMedallionItem(
                                        item = item,
                                        onClick = { onItemClick(item.id) }
                                    )
                                }
                            }
                        }
                    }
                }

                // 7. Cultural Symbols in Focus (Illustrated Vertical Medallion Cards)
                item {
                    Column(verticalArrangement = Arrangement.spacedBy(12.dp)) {
                        SectionHeader(
                            title = "Sacred Symbols in Focus",
                            subtitle = "Tamil, Indian & world illustrated icons",
                            actionLabel = "Encyclopedia",
                            onActionClick = onOpenEncyclopedia,
                            modifier = Modifier.padding(horizontal = horizontalPadding)
                        )
                        LazyRow(
                            contentPadding = PaddingValues(horizontal = horizontalPadding),
                            horizontalArrangement = Arrangement.spacedBy(14.dp)
                        ) {
                            items(symbolsInFocus, key = { it.id }) { item ->
                                SymbolFocusCard(
                                    item = item,
                                    isBookmarked = item.id in uiState.bookmarkedIds,
                                    onClick = { onItemClick(item.id) },
                                    onToggleBookmark = { onToggleBookmark(item.id) }
                                )
                            }
                        }
                    }
                }

                // 8. World Traditions & Festivals
                item {
                    Column(verticalArrangement = Arrangement.spacedBy(12.dp)) {
                        SectionHeader(
                            title = "Living Traditions & Festivals",
                            subtitle = "Celebrations of light, seasons & kinship",
                            actionLabel = "All 12",
                            onActionClick = { onOpenExplore(Category.TRADITION, null) },
                            modifier = Modifier.padding(horizontal = horizontalPadding)
                        )
                        LazyRow(
                            contentPadding = PaddingValues(horizontal = horizontalPadding),
                            horizontalArrangement = Arrangement.spacedBy(14.dp)
                        ) {
                            items(featuredTraditions, key = { it.id }) { item ->
                                TraditionEditorialCard(
                                    item = item,
                                    onClick = { onItemClick(item.id) }
                                )
                            }
                        }
                    }
                }

                // 9. Living Heritage & Crafts (Responsive 1-col or 2-col)
                item {
                    SectionHeader(
                        title = "Living Heritage & Crafts",
                        subtitle = "UNESCO-recognized skills & architecture",
                        actionLabel = "Explore",
                        onActionClick = { onOpenExplore(Category.HERITAGE, null) },
                        modifier = Modifier.padding(horizontal = horizontalPadding)
                    )
                }

                if (isWide) {
                    items(livingHighlights.chunked(2)) { pair ->
                        Row(
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(horizontal = horizontalPadding),
                            horizontalArrangement = Arrangement.spacedBy(14.dp)
                        ) {
                            pair.forEach { item ->
                                HeritageRowCard(
                                    item = item,
                                    isBookmarked = item.id in uiState.bookmarkedIds,
                                    onClick = { onItemClick(item.id) },
                                    onToggleBookmark = { onToggleBookmark(item.id) },
                                    modifier = Modifier.weight(1f)
                                )
                            }
                            if (pair.size == 1) Spacer(modifier = Modifier.weight(1f))
                        }
                    }
                } else {
                    items(livingHighlights, key = { it.id }) { item ->
                        HeritageRowCard(
                            item = item,
                            isBookmarked = item.id in uiState.bookmarkedIds,
                            onClick = { onItemClick(item.id) },
                            onToggleBookmark = { onToggleBookmark(item.id) },
                            modifier = Modifier.padding(horizontal = horizontalPadding)
                        )
                    }
                }

                // 10. Proverbs & Ancestral Wisdom Carousel
                item {
                    Column(verticalArrangement = Arrangement.spacedBy(12.dp)) {
                        SectionHeader(
                            title = "Proverbs & Living Wisdom",
                            subtitle = "Timeless voices from around the globe",
                            modifier = Modifier.padding(horizontal = horizontalPadding)
                        )
                        LazyRow(
                            contentPadding = PaddingValues(horizontal = horizontalPadding),
                            horizontalArrangement = Arrangement.spacedBy(12.dp)
                        ) {
                            items(HeritageRepository.proverbs) { proverb ->
                                ProverbCard(
                                    proverb = proverb,
                                    onClick = { onItemClick(proverb.relatedItemId) }
                                )
                            }
                        }
                    }
                }

                // 11. Editorial Heritage Closing Quote
                item {
                    HeritageQuoteCard(
                        modifier = Modifier.padding(horizontal = horizontalPadding)
                    )
                }
            }
        }
    }

    if (showNotificationsSheet) {
        NotificationsModalSheet(
            readIds = uiState.readNotificationIds,
            onDismiss = { showNotificationsSheet = false },
            onMarkAllRead = onMarkAllNotificationsRead,
            onOpenNotification = { notif ->
                onMarkNotificationRead(notif.id)
                showNotificationsSheet = false
                notif.linkedItemId?.let(onItemClick)
            }
        )
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
private fun NotificationsModalSheet(
    readIds: Set<String>,
    onDismiss: () -> Unit,
    onMarkAllRead: () -> Unit,
    onOpenNotification: (com.symbola.heritage.data.model.CulturalNotification) -> Unit
) {
    ModalBottomSheet(onDismissRequest = onDismiss) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 20.dp)
                .padding(bottom = 24.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Column {
                    Text(
                        text = "Notifications & Announcements",
                        style = MaterialTheme.typography.titleLarge
                    )
                    Text(
                        text = "Cultural spotlights, festival alerts & artwork highlights",
                        style = MaterialTheme.typography.bodySmall,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                }
                TextButton(onClick = onMarkAllRead) {
                    Text("Mark all read")
                }
            }

            HeritageRepository.culturalNotifications.forEach { notif ->
                val isRead = notif.id in readIds
                val linkedItem = notif.linkedItemId?.let { HeritageRepository.getItemById(it) }
                Card(
                    onClick = { onOpenNotification(notif) },
                    shape = RoundedCornerShape(16.dp),
                    colors = CardDefaults.cardColors(
                        containerColor = if (isRead) {
                            MaterialTheme.colorScheme.surface
                        } else {
                            MaterialTheme.colorScheme.primaryContainer.copy(alpha = 0.25f)
                        }
                    ),
                    border = BorderStroke(
                        1.dp,
                        if (isRead) MaterialTheme.colorScheme.outline.copy(alpha = 0.5f)
                        else MaterialTheme.colorScheme.primary.copy(alpha = 0.4f)
                    )
                ) {
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(12.dp),
                        horizontalArrangement = Arrangement.spacedBy(12.dp),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        if (linkedItem != null) {
                            HeritageArtworkMedallion(
                                item = linkedItem,
                                circular = true,
                                modifier = Modifier.size(48.dp)
                            )
                        }
                        Column(
                            modifier = Modifier.weight(1f),
                            verticalArrangement = Arrangement.spacedBy(4.dp)
                        ) {
                            Row(
                                modifier = Modifier.fillMaxWidth(),
                                horizontalArrangement = Arrangement.SpaceBetween,
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                Text(
                                    text = "${notif.tag} • ${notif.timeLabel}",
                                    style = MaterialTheme.typography.labelSmall,
                                    color = MaterialTheme.colorScheme.primary,
                                    fontWeight = FontWeight.SemiBold
                                )
                                if (!isRead) {
                                    Box(
                                        modifier = Modifier
                                            .size(8.dp)
                                            .background(MaterialTheme.colorScheme.primary, CircleShape)
                                    )
                                }
                            }
                            Text(
                                text = notif.title,
                                style = MaterialTheme.typography.titleSmall,
                                fontWeight = FontWeight.Bold
                            )
                            Text(
                                text = notif.message,
                                style = MaterialTheme.typography.bodySmall,
                                color = MaterialTheme.colorScheme.onSurfaceVariant
                            )
                        }
                    }
                }
            }
        }
    }
}

@Composable
private fun HomeCulturalHeroHeader(
    themeMode: ThemeMode,
    exploredCount: Int,
    totalCount: Int,
    unreadNotifications: Int,
    horizontalPadding: androidx.compose.ui.unit.Dp,
    onSearchTap: () -> Unit,
    onOpenDashboard: () -> Unit,
    onOpenNotifications: () -> Unit,
    onCycleTheme: () -> Unit
) {
    Box(
        modifier = Modifier
            .fillMaxWidth()
            .clip(RoundedCornerShape(bottomStart = 32.dp, bottomEnd = 32.dp))
            .background(
                Brush.linearGradient(
                    colors = listOf(
                        Color(0xFF231512),
                        Color(0xFF6B281B),
                        Color(0xFF1A4346)
                    )
                )
            )
    ) {
        // Hand-drawn ornamental cultural motif overlay
        CulturalPatternBackdrop(
            modifier = Modifier.matchParentSize(),
            lineColor = Color(0xFFE5B959).copy(alpha = 0.18f),
            accentColor = Color(0xFFFAF2E4).copy(alpha = 0.09f)
        )

        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = horizontalPadding, vertical = 20.dp)
        ) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.Top
            ) {
                Column(modifier = Modifier.weight(1f)) {
                    Surface(
                        shape = RoundedCornerShape(50),
                        color = Color(0xFFE5B959).copy(alpha = 0.18f),
                        border = BorderStroke(1.dp, Color(0xFFE5B959).copy(alpha = 0.35f))
                    ) {
                        Text(
                            text = "CULTURAL & HERITAGE ATLAS",
                            style = MaterialTheme.typography.labelSmall,
                            color = Color(0xFFF7E0A3),
                            letterSpacing = 1.2.sp,
                            fontWeight = FontWeight.Bold,
                            modifier = Modifier.padding(horizontal = 10.dp, vertical = 4.dp)
                        )
                    }
                    Spacer(modifier = Modifier.height(10.dp))
                    Text(
                        text = "Symbola",
                        style = MaterialTheme.typography.displayLarge.copy(
                            fontSize = 38.sp,
                            letterSpacing = (-0.5).sp
                        ),
                        color = Color(0xFFFAF4EA)
                    )
                    Spacer(modifier = Modifier.height(4.dp))
                    Text(
                        text = "Stories woven in symbols, rituals & living craft.",
                        style = MaterialTheme.typography.bodyMedium,
                        color = Color(0xFFEDE2D2).copy(alpha = 0.9f)
                    )
                }

                Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                    IconButton(
                        onClick = onOpenNotifications,
                        modifier = Modifier
                            .size(44.dp)
                            .background(Color.White.copy(alpha = 0.14f), CircleShape)
                    ) {
                        BadgedBox(
                            badge = {
                                if (unreadNotifications > 0) {
                                    Badge { Text("$unreadNotifications") }
                                }
                            }
                        ) {
                            Icon(
                                imageVector = Icons.Rounded.Notifications,
                                contentDescription = "Notifications & Announcements",
                                tint = Color(0xFFFAF4EA)
                            )
                        }
                    }
                    IconButton(
                        onClick = onOpenDashboard,
                        modifier = Modifier
                            .size(44.dp)
                            .background(Color.White.copy(alpha = 0.14f), CircleShape)
                    ) {
                        Icon(
                            imageVector = Icons.Rounded.Dashboard,
                            contentDescription = "User Dashboard",
                            tint = Color(0xFFFAF4EA)
                        )
                    }
                    IconButton(
                        onClick = onCycleTheme,
                        modifier = Modifier
                            .size(44.dp)
                            .background(Color.White.copy(alpha = 0.14f), CircleShape)
                    ) {
                        Icon(
                            imageVector = if (themeMode == ThemeMode.DARK)
                                Icons.Rounded.LightMode else Icons.Rounded.DarkMode,
                            contentDescription = "Toggle theme",
                            tint = Color(0xFFF7E0A3)
                        )
                    }
                }
            }

            Spacer(modifier = Modifier.height(18.dp))

            // Frosted interactive search trigger bar
            Surface(
                modifier = Modifier
                    .fillMaxWidth()
                    .clickable(onClick = onSearchTap),
                shape = RoundedCornerShape(18.dp),
                color = Color.White.copy(alpha = 0.14f),
                border = BorderStroke(1.dp, Color.White.copy(alpha = 0.22f))
            ) {
                Row(
                    modifier = Modifier.padding(horizontal = 14.dp, vertical = 13.dp),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(10.dp)
                ) {
                    Icon(
                        imageVector = Icons.Rounded.Search,
                        contentDescription = null,
                        tint = Color(0xFFF7E0A3),
                        modifier = Modifier.size(20.dp)
                    )
                    Text(
                        text = "Search lotus, Egypt, Diwali, Kente, weaving...",
                        style = MaterialTheme.typography.bodyMedium,
                        color = Color(0xFFFAF4EA).copy(alpha = 0.85f),
                        maxLines = 1,
                        overflow = TextOverflow.Ellipsis,
                        modifier = Modifier.weight(1f)
                    )
                }
            }

            Spacer(modifier = Modifier.height(14.dp))

            // Compact museum progress strip
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(10.dp)
            ) {
                HeroMiniChip("${HeritageRepository.symbols.size} Symbols", Modifier.weight(1f))
                HeroMiniChip("${HeritageRepository.traditions.size} Traditions", Modifier.weight(1f))
                HeroMiniChip("$exploredCount/$totalCount Explored", Modifier.weight(1f))
            }
        }
    }
}

@Composable
private fun HeroMiniChip(text: String, modifier: Modifier = Modifier) {
    Surface(
        modifier = modifier,
        shape = RoundedCornerShape(12.dp),
        color = Color.Black.copy(alpha = 0.22f),
        border = BorderStroke(1.dp, Color.White.copy(alpha = 0.12f))
    ) {
        Text(
            text = text,
            style = MaterialTheme.typography.labelMedium,
            color = Color(0xFFF7E8CE),
            textAlign = TextAlign.Center,
            maxLines = 1,
            modifier = Modifier.padding(vertical = 7.dp, horizontal = 6.dp)
        )
    }
}

@Composable
private fun SpotlightCarousel(
    slides: List<SpotlightSlide>,
    bookmarkedIds: Set<String>,
    horizontalPadding: androidx.compose.ui.unit.Dp,
    onItemClick: (String) -> Unit,
    onToggleBookmark: (String) -> Unit
) {
    val pagerState = rememberPagerState(pageCount = { slides.size })

    Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
        HorizontalPager(
            state = pagerState,
            contentPadding = PaddingValues(horizontal = horizontalPadding),
            pageSpacing = 12.dp
        ) { index ->
            val slide = slides[index]
            val item = slide.item
            val isBookmarked = item.id in bookmarkedIds

            Card(
                modifier = Modifier
                    .fillMaxWidth()
                    .clickable { onItemClick(item.id) },
                shape = RoundedCornerShape(26.dp),
                elevation = CardDefaults.cardElevation(defaultElevation = 4.dp)
            ) {
                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .background(
                            Brush.linearGradient(
                                colors = listOf(
                                    Color(0xFF1F1714),
                                    item.accentColor.copy(alpha = 0.90f),
                                    item.secondaryAccentColor.copy(alpha = 0.80f)
                                )
                            )
                        )
                ) {
                    CulturalPatternBackdrop(
                        modifier = Modifier.matchParentSize(),
                        lineColor = Color(0xFFFFF0C8).copy(alpha = 0.11f),
                        accentColor = Color.White.copy(alpha = 0.05f)
                    )
                    Column(modifier = Modifier.padding(20.dp)) {
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.SpaceBetween,
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Surface(
                                shape = RoundedCornerShape(50),
                                color = Color.White.copy(alpha = 0.18f)
                            ) {
                                Row(
                                    modifier = Modifier.padding(horizontal = 10.dp, vertical = 5.dp),
                                    verticalAlignment = Alignment.CenterVertically,
                                    horizontalArrangement = Arrangement.spacedBy(5.dp)
                                ) {
                                    Icon(
                                        imageVector = if (item.unescoOrStatus != null)
                                            Icons.Rounded.Verified else Icons.Rounded.AutoAwesome,
                                        contentDescription = null,
                                        tint = Color(0xFFF5CA6B),
                                        modifier = Modifier.size(14.dp)
                                    )
                                    Text(
                                        text = slide.badge,
                                        style = MaterialTheme.typography.labelSmall,
                                        color = Color(0xFFFAF2E4),
                                        fontWeight = FontWeight.Bold,
                                        letterSpacing = 0.8.sp
                                    )
                                }
                            }
                            IconButton(
                                onClick = { onToggleBookmark(item.id) },
                                modifier = Modifier
                                    .size(36.dp)
                                    .background(Color.Black.copy(alpha = 0.25f), CircleShape)
                            ) {
                                Icon(
                                    imageVector = if (isBookmarked)
                                        Icons.Rounded.Bookmark else Icons.Rounded.BookmarkBorder,
                                    contentDescription = "Save",
                                    tint = if (isBookmarked) Color(0xFFF5CA6B) else Color.White,
                                    modifier = Modifier.size(18.dp)
                                )
                            }
                        }

                        Spacer(modifier = Modifier.height(14.dp))

                        Row(
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.spacedBy(16.dp)
                        ) {
                            HeritageArtworkMedallion(
                                item = item,
                                circular = true,
                                modifier = Modifier.size(104.dp)
                            )
                            Column(modifier = Modifier.weight(1f)) {
                                Text(
                                    text = item.title,
                                    style = MaterialTheme.typography.headlineMedium,
                                    color = Color(0xFFFAF4EA),
                                    maxLines = 2,
                                    overflow = TextOverflow.Ellipsis
                                )
                                Text(
                                    text = item.nativeOrAltName,
                                    style = MaterialTheme.typography.bodySmall,
                                    fontStyle = FontStyle.Italic,
                                    color = Color(0xFFF5E6C8).copy(alpha = 0.88f),
                                    maxLines = 1,
                                    overflow = TextOverflow.Ellipsis
                                )
                                Spacer(modifier = Modifier.height(7.dp))
                                Text(
                                    text = item.shortTagline,
                                    style = MaterialTheme.typography.bodyMedium,
                                    color = Color.White.copy(alpha = 0.92f),
                                    maxLines = 2,
                                    overflow = TextOverflow.Ellipsis
                                )
                            }
                        }

                        Spacer(modifier = Modifier.height(18.dp))

                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.SpaceBetween,
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Column(modifier = Modifier.weight(1f)) {
                                Text(
                                    text = item.origin,
                                    style = MaterialTheme.typography.labelLarge,
                                    color = Color(0xFFFAF4EA),
                                    maxLines = 1,
                                    overflow = TextOverflow.Ellipsis
                                )
                                Text(
                                    text = "${item.eraLabel} • ${item.pronunciation}",
                                    style = MaterialTheme.typography.labelSmall,
                                    color = Color.White.copy(alpha = 0.8f),
                                    maxLines = 1,
                                    overflow = TextOverflow.Ellipsis
                                )
                            }
                            Spacer(modifier = Modifier.width(8.dp))
                            Button(
                                onClick = { onItemClick(item.id) },
                                shape = RoundedCornerShape(14.dp),
                                colors = ButtonDefaults.buttonColors(
                                    containerColor = Color(0xFFFAF4EA),
                                    contentColor = Color(0xFF231915)
                                ),
                                contentPadding = PaddingValues(horizontal = 14.dp, vertical = 8.dp)
                            ) {
                                Text(
                                    text = slide.ctaLabel,
                                    style = MaterialTheme.typography.labelLarge,
                                    fontWeight = FontWeight.Bold
                                )
                                Spacer(modifier = Modifier.width(4.dp))
                                Icon(
                                    imageVector = Icons.AutoMirrored.Rounded.ArrowForward,
                                    contentDescription = null,
                                    modifier = Modifier.size(15.dp)
                                )
                            }
                        }
                    }
                }
            }
        }

        // Animated indicator pills
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .animateContentSize(),
            horizontalArrangement = Arrangement.Center,
            verticalAlignment = Alignment.CenterVertically
        ) {
            repeat(slides.size) { index ->
                val active = pagerState.currentPage == index
                Box(
                    modifier = Modifier
                        .padding(horizontal = 3.dp)
                        .height(6.dp)
                        .width(if (active) 24.dp else 7.dp)
                        .clip(CircleShape)
                        .background(
                            if (active) MaterialTheme.colorScheme.primary
                            else MaterialTheme.colorScheme.outline
                        )
                )
            }
        }
    }
}

@Composable
private fun ThemeMeaningPill(
    theme: ThemeShortcut,
    onClick: () -> Unit
) {
    val tint = Color(theme.colorHex)
    Surface(
        modifier = Modifier.clickable(onClick = onClick),
        shape = RoundedCornerShape(50),
        color = tint.copy(alpha = 0.12f),
        border = BorderStroke(1.dp, tint.copy(alpha = 0.30f))
    ) {
        Row(
            modifier = Modifier.padding(horizontal = 14.dp, vertical = 9.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(7.dp)
        ) {
            Box(
                modifier = Modifier
                    .size(8.dp)
                    .background(tint, CircleShape)
            )
            Text(
                text = theme.label,
                style = MaterialTheme.typography.labelLarge,
                color = MaterialTheme.colorScheme.onBackground,
                fontWeight = FontWeight.SemiBold
            )
        }
    }
}

@Composable
private fun QuickNavigationBento(
    totalEntries: Int,
    bestQuizPercent: Int,
    savedCount: Int,
    isWide: Boolean,
    horizontalPadding: androidx.compose.ui.unit.Dp,
    onOpenAtlas: () -> Unit,
    onOpenQuiz: () -> Unit,
    onOpenTimeline: () -> Unit,
    onOpenCompare: () -> Unit
) {
    if (isWide) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = horizontalPadding),
            horizontalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            BentoNavTile(
                icon = Icons.Rounded.Explore,
                title = "Cultural Atlas",
                subtitle = "$totalEntries curated entries",
                containerColor = MaterialTheme.colorScheme.tertiaryContainer,
                contentColor = MaterialTheme.colorScheme.onTertiaryContainer,
                onClick = onOpenAtlas,
                modifier = Modifier.weight(1f)
            )
            BentoNavTile(
                icon = Icons.Rounded.SwapHoriz,
                title = "Compare Cultures",
                subtitle = "Side-by-side stories",
                containerColor = MaterialTheme.colorScheme.surfaceVariant,
                contentColor = MaterialTheme.colorScheme.onSurface,
                onClick = onOpenCompare,
                modifier = Modifier.weight(1f)
            )
            BentoNavTile(
                icon = Icons.Rounded.Quiz,
                title = "Quiz & Cards",
                subtitle = if (bestQuizPercent > 0) "Best score: $bestQuizPercent%" else "4 modes + flip cards",
                containerColor = MaterialTheme.colorScheme.primaryContainer,
                contentColor = MaterialTheme.colorScheme.onPrimaryContainer,
                onClick = onOpenQuiz,
                modifier = Modifier.weight(1f)
            )
            BentoNavTile(
                icon = Icons.Rounded.Timeline,
                title = "Timeline",
                subtitle = "3000 BCE → Today",
                containerColor = MaterialTheme.colorScheme.secondaryContainer,
                contentColor = MaterialTheme.colorScheme.onSecondaryContainer,
                onClick = onOpenTimeline,
                modifier = Modifier.weight(1f)
            )
        }
    } else {
        Column(
            modifier = Modifier.padding(horizontal = horizontalPadding),
            verticalArrangement = Arrangement.spacedBy(10.dp)
        ) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(10.dp)
            ) {
                BentoNavTile(
                    icon = Icons.Rounded.Quiz,
                    title = "Quiz & Cards",
                    subtitle = if (bestQuizPercent > 0) "Best: $bestQuizPercent%" else "Test & study",
                    containerColor = MaterialTheme.colorScheme.primaryContainer,
                    contentColor = MaterialTheme.colorScheme.onPrimaryContainer,
                    onClick = onOpenQuiz,
                    modifier = Modifier.weight(1f)
                )
                BentoNavTile(
                    icon = Icons.Rounded.SwapHoriz,
                    title = "Compare",
                    subtitle = "Side-by-side",
                    containerColor = MaterialTheme.colorScheme.secondaryContainer,
                    contentColor = MaterialTheme.colorScheme.onSecondaryContainer,
                    onClick = onOpenCompare,
                    modifier = Modifier.weight(1f)
                )
            }
            BentoBannerAtlasTile(
                totalEntries = totalEntries,
                savedCount = savedCount,
                onClick = onOpenAtlas
            )
        }
    }
}

@Composable
private fun BentoNavTile(
    icon: ImageVector,
    title: String,
    subtitle: String,
    containerColor: Color,
    contentColor: Color,
    onClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    Card(
        modifier = modifier.clickable(onClick = onClick),
        shape = RoundedCornerShape(20.dp),
        colors = CardDefaults.cardColors(containerColor = containerColor)
    ) {
        Column(modifier = Modifier.padding(15.dp)) {
            Box(
                modifier = Modifier
                    .size(38.dp)
                    .background(contentColor.copy(alpha = 0.14f), CircleShape),
                contentAlignment = Alignment.Center
            ) {
                Icon(
                    imageVector = icon,
                    contentDescription = null,
                    tint = contentColor,
                    modifier = Modifier.size(20.dp)
                )
            }
            Spacer(modifier = Modifier.height(10.dp))
            Text(
                text = title,
                style = MaterialTheme.typography.titleSmall,
                color = contentColor,
                fontWeight = FontWeight.Bold
            )
            Text(
                text = subtitle,
                style = MaterialTheme.typography.bodySmall,
                color = contentColor.copy(alpha = 0.82f),
                maxLines = 1,
                overflow = TextOverflow.Ellipsis
            )
        }
    }
}

@Composable
private fun BentoBannerAtlasTile(
    totalEntries: Int,
    savedCount: Int,
    onClick: () -> Unit
) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .clickable(onClick = onClick),
        shape = RoundedCornerShape(20.dp),
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.tertiaryContainer)
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 16.dp, vertical = 14.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            Box(
                modifier = Modifier
                    .size(40.dp)
                    .background(MaterialTheme.colorScheme.tertiary.copy(alpha = 0.18f), CircleShape),
                contentAlignment = Alignment.Center
            ) {
                Icon(
                    imageVector = Icons.Rounded.Explore,
                    contentDescription = null,
                    tint = MaterialTheme.colorScheme.tertiary,
                    modifier = Modifier.size(22.dp)
                )
            }
            Column(modifier = Modifier.weight(1f)) {
                Text(
                    text = "Browse Full Cultural Atlas",
                    style = MaterialTheme.typography.titleSmall,
                    color = MaterialTheme.colorScheme.onTertiaryContainer,
                    fontWeight = FontWeight.Bold
                )
                Text(
                    text = "$totalEntries illustrated stories • $savedCount bookmarked",
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.onTertiaryContainer.copy(alpha = 0.82f)
                )
            }
            Icon(
                imageVector = Icons.AutoMirrored.Rounded.ArrowForward,
                contentDescription = null,
                tint = MaterialTheme.colorScheme.onTertiaryContainer
            )
        }
    }
}

@Composable
private fun IllustratedRegionCard(
    region: Region,
    representative: HeritageItem,
    itemCount: Int,
    onClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    val accent = Color(region.accentHex)
    Card(
        modifier = modifier
            .height(132.dp)
            .clickable(onClick = onClick),
        shape = RoundedCornerShape(22.dp),
        elevation = CardDefaults.cardElevation(defaultElevation = 2.dp)
    ) {
        Box(
            modifier = Modifier
                .fillMaxSize()
                .background(
                    Brush.linearGradient(
                        colors = listOf(
                            Color(0xFF211A16),
                            accent.copy(alpha = 0.90f)
                        )
                    )
                )
        ) {
            // Subtle illustrated regional emblem watermark
            HeritageArtworkMedallion(
                item = representative,
                circular = true,
                showOrnamentalRing = false,
                modifier = Modifier
                    .size(92.dp)
                    .align(Alignment.BottomEnd)
                    .padding(end = 6.dp, bottom = 4.dp)
                    .alpha(0.32f)
            )
            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(14.dp),
                verticalArrangement = Arrangement.SpaceBetween
            ) {
                Surface(
                    shape = RoundedCornerShape(50),
                    color = Color.White.copy(alpha = 0.16f)
                ) {
                    Text(
                        text = "$itemCount stories",
                        style = MaterialTheme.typography.labelSmall,
                        color = Color(0xFFFAF2E4),
                        fontWeight = FontWeight.SemiBold,
                        modifier = Modifier.padding(horizontal = 8.dp, vertical = 3.dp)
                    )
                }
                Column {
                    Text(
                        text = region.shortLabel,
                        style = MaterialTheme.typography.titleLarge,
                        color = Color(0xFFFAF4EA),
                        maxLines = 1,
                        overflow = TextOverflow.Ellipsis
                    )
                    Text(
                        text = region.label,
                        style = MaterialTheme.typography.labelSmall,
                        color = Color(0xFFF5E6C8).copy(alpha = 0.85f),
                        maxLines = 1,
                        overflow = TextOverflow.Ellipsis
                    )
                }
            }
        }
    }
}

@Composable
private fun RecentMedallionItem(
    item: HeritageItem,
    onClick: () -> Unit
) {
    Column(
        modifier = Modifier
            .width(90.dp)
            .clickable(onClick = onClick),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        HeritageArtworkMedallion(
            item = item,
            circular = true,
            modifier = Modifier.size(76.dp)
        )
        Spacer(modifier = Modifier.height(6.dp))
        Text(
            text = item.title,
            style = MaterialTheme.typography.labelMedium,
            color = MaterialTheme.colorScheme.onBackground,
            textAlign = TextAlign.Center,
            maxLines = 1,
            overflow = TextOverflow.Ellipsis
        )
    }
}

@Composable
private fun SymbolFocusCard(
    item: HeritageItem,
    isBookmarked: Boolean,
    onClick: () -> Unit,
    onToggleBookmark: () -> Unit
) {
    Card(
        modifier = Modifier
            .width(172.dp)
            .clickable(onClick = onClick),
        shape = RoundedCornerShape(22.dp),
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
        border = BorderStroke(1.dp, MaterialTheme.colorScheme.outline.copy(alpha = 0.6f)),
        elevation = CardDefaults.cardElevation(defaultElevation = 1.dp)
    ) {
        Column(modifier = Modifier.padding(11.dp)) {
            Box {
                HeritageArtworkMedallion(
                    item = item,
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(130.dp),
                    cornerRadius = 16.dp
                )
                Box(
                    modifier = Modifier
                        .align(Alignment.TopEnd)
                        .padding(6.dp)
                        .size(28.dp)
                        .background(Color.Black.copy(alpha = 0.42f), CircleShape)
                        .clickable(onClick = onToggleBookmark),
                    contentAlignment = Alignment.Center
                ) {
                    Icon(
                        imageVector = if (isBookmarked)
                            Icons.Rounded.Bookmark else Icons.Rounded.BookmarkBorder,
                        contentDescription = "Save symbol",
                        tint = if (isBookmarked) Color(0xFFF5CA6B) else Color.White,
                        modifier = Modifier.size(15.dp)
                    )
                }
            }
            Spacer(modifier = Modifier.height(10.dp))
            Text(
                text = item.region.shortLabel.uppercase(),
                style = MaterialTheme.typography.labelSmall,
                color = MaterialTheme.colorScheme.primary,
                fontWeight = FontWeight.Bold
            )
            Text(
                text = item.title,
                style = MaterialTheme.typography.titleMedium,
                color = MaterialTheme.colorScheme.onSurface,
                maxLines = 1,
                overflow = TextOverflow.Ellipsis
            )
            Text(
                text = item.eraLabel,
                style = MaterialTheme.typography.bodySmall,
                color = MaterialTheme.colorScheme.onSurfaceVariant,
                maxLines = 1
            )
        }
    }
}

@Composable
private fun TraditionEditorialCard(
    item: HeritageItem,
    onClick: () -> Unit
) {
    Card(
        modifier = Modifier
            .width(244.dp)
            .clickable(onClick = onClick),
        shape = RoundedCornerShape(22.dp),
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
        border = BorderStroke(1.dp, MaterialTheme.colorScheme.outline.copy(alpha = 0.6f)),
        elevation = CardDefaults.cardElevation(defaultElevation = 1.dp)
    ) {
        Column(modifier = Modifier.padding(12.dp)) {
            HeritageArtworkMedallion(
                item = item,
                modifier = Modifier
                    .fillMaxWidth()
                    .height(118.dp),
                cornerRadius = 15.dp
            )
            Spacer(modifier = Modifier.height(10.dp))
            Row(
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(6.dp)
            ) {
                CategoryPill(category = item.category)
                if (!item.seasonOrTiming.isNullOrBlank()) {
                    Text(
                        text = item.seasonOrTiming.split(" ").first(),
                        style = MaterialTheme.typography.labelSmall,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                }
            }
            Spacer(modifier = Modifier.height(6.dp))
            Text(
                text = item.title,
                style = MaterialTheme.typography.titleMedium,
                color = MaterialTheme.colorScheme.onSurface,
                maxLines = 1,
                overflow = TextOverflow.Ellipsis
            )
            Text(
                text = item.origin,
                style = MaterialTheme.typography.bodySmall,
                color = MaterialTheme.colorScheme.primary,
                fontWeight = FontWeight.Medium
            )
            Spacer(modifier = Modifier.height(3.dp))
            Text(
                text = item.shortTagline,
                style = MaterialTheme.typography.bodySmall,
                color = MaterialTheme.colorScheme.onSurfaceVariant,
                maxLines = 2,
                overflow = TextOverflow.Ellipsis
            )
        }
    }
}

@Composable
private fun ProverbCard(
    proverb: HeritageRepository.CulturalProverb,
    onClick: () -> Unit
) {
    Card(
        modifier = Modifier
            .width(268.dp)
            .clickable(onClick = onClick),
        shape = RoundedCornerShape(20.dp),
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
        border = BorderStroke(1.dp, MaterialTheme.colorScheme.outline.copy(alpha = 0.65f))
    ) {
        Column(modifier = Modifier.padding(16.dp)) {
            Text(
                text = "“${proverb.quote}”",
                style = MaterialTheme.typography.titleSmall.copy(
                    fontStyle = FontStyle.Italic,
                    lineHeight = 20.sp
                ),
                color = MaterialTheme.colorScheme.onSurface,
                maxLines = 3,
                overflow = TextOverflow.Ellipsis
            )
            Spacer(modifier = Modifier.height(10.dp))
            Text(
                text = proverb.origin,
                style = MaterialTheme.typography.labelSmall,
                color = MaterialTheme.colorScheme.primary,
                fontWeight = FontWeight.Bold
            )
        }
    }
}

@Composable
private fun TamilNaduSpotlightBanner(
    count: Int,
    onClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    val sample = remember { HeritageRepository.getItemById("brihadeeswarar") ?: HeritageRepository.allItems.first() }
    Card(
        modifier = modifier
            .fillMaxWidth()
            .clickable(onClick = onClick),
        shape = RoundedCornerShape(24.dp),
        elevation = CardDefaults.cardElevation(defaultElevation = 3.dp)
    ) {
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .background(
                    Brush.linearGradient(
                        colors = listOf(Color(0xFF281216), Color(0xFF8C2032), Color(0xFF9C662C))
                    )
                )
        ) {
            CulturalPatternBackdrop(
                modifier = Modifier.matchParentSize(),
                lineColor = Color(0xFFE5B959).copy(alpha = 0.16f),
                accentColor = Color.White.copy(alpha = 0.06f)
            )
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(16.dp),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(14.dp)
            ) {
                HeritageArtworkMedallion(
                    item = sample,
                    circular = true,
                    modifier = Modifier.size(72.dp)
                )
                Column(modifier = Modifier.weight(1f)) {
                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(5.dp)
                    ) {
                        Icon(
                            imageVector = Icons.Rounded.TempleHindu,
                            contentDescription = null,
                            tint = Color(0xFFF5CA6B),
                            modifier = Modifier.size(13.dp)
                        )
                        Text(
                            text = "தமிழ்நாடு • SPECIAL COLLECTION",
                            style = MaterialTheme.typography.labelSmall,
                            color = Color(0xFFF5CA6B),
                            fontWeight = FontWeight.Bold
                        )
                    }
                    Spacer(modifier = Modifier.height(2.dp))
                    Text(
                        text = "Tamil Nadu Heritage",
                        style = MaterialTheme.typography.titleLarge,
                        color = Color(0xFFFAF4EA)
                    )
                    Text(
                        text = "$count stories • Temples, Pongal, silk, arts & symbols",
                        style = MaterialTheme.typography.bodySmall,
                        color = Color(0xFFF4E6D3).copy(alpha = 0.9f),
                        maxLines = 2
                    )
                }
                Icon(
                    imageVector = Icons.AutoMirrored.Rounded.ArrowForward,
                    contentDescription = "Open Tamil Nadu Heritage",
                    tint = Color(0xFFF5CA6B)
                )
            }
        }
    }
}

@Composable
private fun IndianCultureSpotlightBanner(
    count: Int,
    onClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    val sample = remember { HeritageRepository.getItemById("ashoka_chakra") ?: HeritageRepository.allItems.first() }
    Card(
        modifier = modifier
            .fillMaxWidth()
            .clickable(onClick = onClick),
        shape = RoundedCornerShape(24.dp),
        elevation = CardDefaults.cardElevation(defaultElevation = 3.dp)
    ) {
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .background(
                    Brush.linearGradient(
                        colors = listOf(Color(0xFF183068), Color(0xFF9E3E2A), Color(0xFF28633B))
                    )
                )
        ) {
            CulturalPatternBackdrop(
                modifier = Modifier.matchParentSize(),
                lineColor = Color(0xFFE5B959).copy(alpha = 0.16f),
                accentColor = Color.White.copy(alpha = 0.06f)
            )
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(16.dp),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(14.dp)
            ) {
                HeritageArtworkMedallion(
                    item = sample,
                    circular = true,
                    modifier = Modifier.size(72.dp)
                )
                Column(modifier = Modifier.weight(1f)) {
                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(5.dp)
                    ) {
                        Icon(
                            imageVector = Icons.Rounded.AutoAwesome,
                            contentDescription = null,
                            tint = Color(0xFFF5CA6B),
                            modifier = Modifier.size(13.dp)
                        )
                        Text(
                            text = "भारत • 6 CULTURAL CATEGORIES",
                            style = MaterialTheme.typography.labelSmall,
                            color = Color(0xFFF5CA6B),
                            fontWeight = FontWeight.Bold
                        )
                    }
                    Spacer(modifier = Modifier.height(2.dp))
                    Text(
                        text = "Indian Cultural Heritage",
                        style = MaterialTheme.typography.titleLarge,
                        color = Color(0xFFFAF4EA)
                    )
                    Text(
                        text = "$count entries • Symbols, clothing, food, music, dance & festivals",
                        style = MaterialTheme.typography.bodySmall,
                        color = Color(0xFFF4E6D3).copy(alpha = 0.9f),
                        maxLines = 2
                    )
                }
                Icon(
                    imageVector = Icons.AutoMirrored.Rounded.ArrowForward,
                    contentDescription = "Open Indian Cultural Heritage",
                    tint = Color(0xFFF5CA6B)
                )
            }
        }
    }
}

@Composable
private fun GlobalCultureSpotlightBanner(
    countryCount: Int,
    onClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    val sample = remember { HeritageRepository.getItemById("pyramids_giza") ?: HeritageRepository.allItems.first() }
    Card(
        modifier = modifier
            .fillMaxWidth()
            .clickable(onClick = onClick),
        shape = RoundedCornerShape(24.dp),
        elevation = CardDefaults.cardElevation(defaultElevation = 3.dp)
    ) {
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .background(
                    Brush.linearGradient(
                        colors = listOf(Color(0xFF13293D), Color(0xFF1D4E6E), Color(0xFF2A6F5B))
                    )
                )
        ) {
            CulturalPatternBackdrop(
                modifier = Modifier.matchParentSize(),
                lineColor = Color(0xFFE5B959).copy(alpha = 0.16f),
                accentColor = Color.White.copy(alpha = 0.06f)
            )
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(16.dp),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(14.dp)
            ) {
                HeritageArtworkMedallion(
                    item = sample,
                    circular = true,
                    modifier = Modifier.size(72.dp)
                )
                Column(modifier = Modifier.weight(1f)) {
                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(5.dp)
                    ) {
                        Icon(
                            imageVector = Icons.Rounded.Public,
                            contentDescription = null,
                            tint = Color(0xFFF5CA6B),
                            modifier = Modifier.size(13.dp)
                        )
                        Text(
                            text = "WORLD ATLAS • $countryCount COUNTRIES",
                            style = MaterialTheme.typography.labelSmall,
                            color = Color(0xFFF5CA6B),
                            fontWeight = FontWeight.Bold
                        )
                    }
                    Spacer(modifier = Modifier.height(2.dp))
                    Text(
                        text = "Global Culture Explorer",
                        style = MaterialTheme.typography.titleLarge,
                        color = Color(0xFFFAF4EA)
                    )
                    Text(
                        text = "India, Japan, Egypt, Ghana, Greece, Brazil, Australia & more",
                        style = MaterialTheme.typography.bodySmall,
                        color = Color(0xFFE6F0F2).copy(alpha = 0.9f),
                        maxLines = 2
                    )
                }
                Icon(
                    imageVector = Icons.AutoMirrored.Rounded.ArrowForward,
                    contentDescription = "Open Global Culture",
                    tint = Color(0xFFF5CA6B)
                )
            }
        }
    }
}

@Composable
private fun HeritageQuoteCard(modifier: Modifier = Modifier) {
    Card(
        modifier = modifier.fillMaxWidth(),
        shape = RoundedCornerShape(24.dp),
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surfaceVariant),
        border = BorderStroke(1.dp, MaterialTheme.colorScheme.outline.copy(alpha = 0.7f))
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 24.dp, vertical = 22.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            OrnamentalLotusDivider(
                modifier = Modifier
                    .fillMaxWidth(0.75f)
                    .height(18.dp),
                color = MaterialTheme.colorScheme.tertiary
            )
            Spacer(modifier = Modifier.height(12.dp))
            Text(
                text = "“Every symbol is a bridge between generations — carved in stone, woven in thread, remembered in light.”",
                style = MaterialTheme.typography.titleMedium.copy(
                    fontStyle = FontStyle.Italic,
                    lineHeight = 24.sp
                ),
                color = MaterialTheme.colorScheme.onSurface,
                textAlign = TextAlign.Center
            )
            Spacer(modifier = Modifier.height(8.dp))
            Text(
                text = "SYMBOLA ARCHIVAL NOTE",
                style = MaterialTheme.typography.labelSmall,
                color = MaterialTheme.colorScheme.primary,
                letterSpacing = 1.2.sp,
                fontWeight = FontWeight.Bold
            )
        }
    }
}
