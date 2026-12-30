package com.symbola.heritage.ui.screens

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Canvas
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
import androidx.compose.foundation.layout.navigationBarsPadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.rounded.ArrowBack
import androidx.compose.material.icons.automirrored.rounded.MenuBook
import androidx.compose.material.icons.rounded.AutoAwesome
import androidx.compose.material.icons.rounded.Bookmark
import androidx.compose.material.icons.rounded.BookmarkBorder
import androidx.compose.material.icons.rounded.Close
import androidx.compose.material.icons.rounded.DarkMode
import androidx.compose.material.icons.rounded.Explore
import androidx.compose.material.icons.rounded.History
import androidx.compose.material.icons.rounded.LightMode
import androidx.compose.material.icons.rounded.Palette
import androidx.compose.material.icons.rounded.Public
import androidx.compose.material.icons.rounded.Quiz
import androidx.compose.material.icons.rounded.Search
import androidx.compose.material.icons.rounded.SearchOff
import androidx.compose.material.icons.rounded.Shield
import androidx.compose.material.icons.rounded.SwapHoriz
import androidx.compose.material.icons.rounded.TempleHindu
import androidx.compose.material.icons.rounded.Timeline
import androidx.compose.material.icons.rounded.WbSunny
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.OutlinedTextFieldDefaults
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import com.symbola.heritage.data.model.Category
import com.symbola.heritage.data.model.HeritageItem
import com.symbola.heritage.data.model.SortOrder
import com.symbola.heritage.data.model.ThemeMode
import com.symbola.heritage.data.repository.HeritageRepository
import com.symbola.heritage.ui.components.CulturalPatternBackdrop
import com.symbola.heritage.ui.components.HeritageArtworkMedallion
import com.symbola.heritage.ui.components.HeritageRowCard
import com.symbola.heritage.ui.components.SectionHeader
import com.symbola.heritage.viewmodel.SymbolaUiState

@Composable
fun UserDashboardScreen(
    uiState: SymbolaUiState,
    onBack: () -> Unit,
    onItemClick: (String) -> Unit,
    onToggleBookmark: (String) -> Unit,
    onClearRecentlyViewed: () -> Unit,
    onOpenCategory: (Category?) -> Unit,
    onOpenSearchInAtlas: (String) -> Unit,
    onOpenEncyclopedia: () -> Unit,
    onOpenTamilNadu: () -> Unit,
    onOpenIndianCulture: () -> Unit,
    onOpenGlobalCulture: () -> Unit,
    onOpenTimeline: () -> Unit,
    onOpenQuiz: () -> Unit,
    onOpenCompare: () -> Unit,
    onOpenSaved: () -> Unit,
    onCycleTheme: () -> Unit
) {
    var searchQuery by remember { mutableStateOf("") }
    val featuredSymbols = remember { HeritageRepository.getFeaturedSymbols(limit = 7) }
    val popularCategories = remember { HeritageRepository.getPopularTopicCategories() }
    val searchResults = remember(searchQuery) {
        if (searchQuery.isBlank()) emptyList()
        else HeritageRepository.filterItems(
            query = searchQuery,
            category = null,
            region = null,
            sortOrder = SortOrder.ALPHABETICAL
        )
    }

    val totalCatalog = HeritageRepository.allItems.size.coerceAtLeast(1)
    val exploredRatio = (uiState.exploredIds.size.toFloat() / totalCatalog.toFloat()).coerceIn(0f, 1f)
    val exploredPercent = (exploredRatio * 100).toInt()
    val greetingName = if (uiState.isSignedIn && uiState.userDisplayName.isNotBlank()) {
        uiState.userDisplayName.substringBefore(" ")
    } else {
        "Explorer"
    }

    BoxWithConstraints(
        modifier = Modifier
            .fillMaxSize()
            .background(MaterialTheme.colorScheme.background)
    ) {
        val isWide = maxWidth >= 600.dp
        val horizontalPadding = if (isWide) 28.dp else 18.dp
        val maxContentWidth = if (isWide) 960.dp else 640.dp

        Box(modifier = Modifier.fillMaxSize(), contentAlignment = Alignment.TopCenter) {
            LazyColumn(
                modifier = Modifier
                    .fillMaxSize()
                    .widthIn(max = maxContentWidth)
                    .navigationBarsPadding(),
                contentPadding = PaddingValues(bottom = 32.dp),
                verticalArrangement = Arrangement.spacedBy(22.dp)
            ) {
                // 1. Personalized Cultural Dashboard Header + Inline Live Search
                item {
                    UserDashboardHeader(
                        greetingName = greetingName,
                        isSignedIn = uiState.isSignedIn,
                        exploredCount = uiState.exploredIds.size,
                        totalCatalog = HeritageRepository.allItems.size,
                        exploredRatio = exploredRatio,
                        exploredPercent = exploredPercent,
                        themeMode = uiState.themeMode,
                        searchQuery = searchQuery,
                        horizontalPadding = horizontalPadding,
                        onSearchQueryChange = { searchQuery = it },
                        onBack = onBack,
                        onCycleTheme = onCycleTheme
                    )
                }

                // 2. Live Search Results (when user types into dashboard search)
                if (searchQuery.isNotBlank()) {
                    item {
                        SectionHeader(
                            title = "Search Results",
                            subtitle = "${searchResults.size} matches for \"$searchQuery\"",
                            actionLabel = if (searchResults.isNotEmpty()) "Open Atlas" else null,
                            onActionClick = if (searchResults.isNotEmpty()) {
                                { onOpenSearchInAtlas(searchQuery) }
                            } else null,
                            modifier = Modifier.padding(horizontal = horizontalPadding)
                        )
                    }

                    if (searchResults.isEmpty()) {
                        item {
                            Card(
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .padding(horizontal = horizontalPadding),
                                shape = RoundedCornerShape(18.dp),
                                colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
                                border = BorderStroke(1.dp, MaterialTheme.colorScheme.outline.copy(alpha = 0.6f))
                            ) {
                                Column(
                                    modifier = Modifier
                                        .fillMaxWidth()
                                        .padding(24.dp),
                                    horizontalAlignment = Alignment.CenterHorizontally
                                ) {
                                    Icon(
                                        imageVector = Icons.Rounded.SearchOff,
                                        contentDescription = null,
                                        tint = MaterialTheme.colorScheme.onSurfaceVariant,
                                        modifier = Modifier.size(38.dp)
                                    )
                                    Spacer(modifier = Modifier.height(8.dp))
                                    Text(
                                        text = "No matching cultural entries",
                                        style = MaterialTheme.typography.titleSmall
                                    )
                                    TextButton(onClick = { searchQuery = "" }) {
                                        Text("Clear search")
                                    }
                                }
                            }
                        }
                    } else {
                        items(searchResults.take(8), key = { it.id }) { item ->
                            HeritageRowCard(
                                item = item,
                                isBookmarked = item.id in uiState.bookmarkedIds,
                                onClick = { onItemClick(item.id) },
                                onToggleBookmark = { onToggleBookmark(item.id) },
                                modifier = Modifier.padding(horizontal = horizontalPadding)
                            )
                        }
                    }
                } else {
                    // 3. Personal Progress Strip
                    item {
                        Row(
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(horizontal = horizontalPadding),
                            horizontalArrangement = Arrangement.spacedBy(10.dp)
                        ) {
                            DashboardStatPill(
                                value = "${uiState.bookmarkedIds.size}",
                                label = "Saved",
                                onClick = onOpenSaved,
                                modifier = Modifier.weight(1f)
                            )
                            DashboardStatPill(
                                value = "${uiState.exploredIds.size}",
                                label = "Explored",
                                onClick = { onOpenCategory(null) },
                                modifier = Modifier.weight(1f)
                            )
                            DashboardStatPill(
                                value = "${uiState.bestQuizScorePercent}%",
                                label = "Quiz Best",
                                onClick = onOpenQuiz,
                                modifier = Modifier.weight(1f)
                            )
                            DashboardStatPill(
                                value = "${uiState.unlockedBadgeIds.size}/${HeritageRepository.badges.size}",
                                label = "Badges",
                                onClick = onOpenSaved,
                                modifier = Modifier.weight(1f)
                            )
                        }
                    }

                    // 4. Featured Cultural Symbols Carousel
                    item {
                        Column(verticalArrangement = Arrangement.spacedBy(12.dp)) {
                            SectionHeader(
                                title = "Featured Cultural Symbols",
                                subtitle = "Tamil, Indian, Asian, African & world icons",
                                actionLabel = "Encyclopedia",
                                onActionClick = onOpenEncyclopedia,
                                modifier = Modifier.padding(horizontal = horizontalPadding)
                            )
                            LazyRow(
                                contentPadding = PaddingValues(horizontal = horizontalPadding),
                                horizontalArrangement = Arrangement.spacedBy(14.dp)
                            ) {
                                items(featuredSymbols, key = { it.id }) { symbol ->
                                    DashboardFeaturedSymbolCard(
                                        item = symbol,
                                        isBookmarked = symbol.id in uiState.bookmarkedIds,
                                        onClick = { onItemClick(symbol.id) },
                                        onToggleBookmark = { onToggleBookmark(symbol.id) }
                                    )
                                }
                            }
                        }
                    }

                    // 5. Recently Viewed Topics
                    item {
                        val hasRecent = uiState.recentlyViewedItems.isNotEmpty()
                        Column(verticalArrangement = Arrangement.spacedBy(12.dp)) {
                            Row(
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .padding(horizontal = horizontalPadding),
                                horizontalArrangement = Arrangement.SpaceBetween,
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                Column(modifier = Modifier.weight(1f)) {
                                    Text(
                                        text = "Recently Viewed Topics",
                                        style = MaterialTheme.typography.titleLarge,
                                        color = MaterialTheme.colorScheme.onBackground
                                    )
                                    Text(
                                        text = if (hasRecent) "Resume your latest discoveries"
                                        else "Suggested starter topics to begin",
                                        style = MaterialTheme.typography.bodySmall,
                                        color = MaterialTheme.colorScheme.onSurfaceVariant
                                    )
                                }
                                if (hasRecent) {
                                    TextButton(onClick = onClearRecentlyViewed) {
                                        Text("Clear")
                                    }
                                }
                            }

                            val topicItems = if (hasRecent) {
                                uiState.recentlyViewedItems.take(8)
                            } else {
                                listOf("lotus", "diwali", "zellige", "koru")
                                    .mapNotNull { HeritageRepository.getItemById(it) }
                            }

                            LazyRow(
                                contentPadding = PaddingValues(horizontal = horizontalPadding),
                                horizontalArrangement = Arrangement.spacedBy(12.dp)
                            ) {
                                items(topicItems, key = { it.id }) { item ->
                                    RecentlyViewedTopicCard(
                                        item = item,
                                        isStarter = !hasRecent,
                                        onClick = { onItemClick(item.id) }
                                    )
                                }
                            }
                        }
                    }

                    // 6. Popular Categories (Responsive 2-col or 3-col Grid)
                    item {
                        SectionHeader(
                            title = "Popular Categories",
                            subtitle = "Jump directly into curated heritage collections",
                            actionLabel = "Full Atlas",
                            onActionClick = { onOpenCategory(null) },
                            modifier = Modifier.padding(horizontal = horizontalPadding)
                        )
                    }

                    item {
                        val columns = if (isWide) 3 else 2
                        Column(
                            modifier = Modifier.padding(horizontal = horizontalPadding),
                            verticalArrangement = Arrangement.spacedBy(12.dp)
                        ) {
                            popularCategories.chunked(columns).forEach { rowCats ->
                                Row(
                                    modifier = Modifier.fillMaxWidth(),
                                    horizontalArrangement = Arrangement.spacedBy(12.dp)
                                ) {
                                    rowCats.forEach { topic ->
                                        PopularCategoryTile(
                                            topic = topic,
                                            onClick = {
                                                if (topic.filterCategory != null) {
                                                    onOpenCategory(topic.filterCategory)
                                                } else {
                                                    onOpenSearchInAtlas(topic.searchQuery)
                                                }
                                            },
                                            modifier = Modifier.weight(1f)
                                        )
                                    }
                                    repeat(columns - rowCats.size) {
                                        Spacer(modifier = Modifier.weight(1f))
                                    }
                                }
                            }
                        }
                    }

                    // 7. Quick Navigation Shortcuts
                    item {
                        Column(
                            modifier = Modifier.padding(horizontal = horizontalPadding),
                            verticalArrangement = Arrangement.spacedBy(10.dp)
                        ) {
                            SectionHeader(
                                title = "Quick Navigation",
                                subtitle = "Explore more ways to learn"
                            )
                            LazyRow(horizontalArrangement = Arrangement.spacedBy(10.dp)) {
                                item {
                                    QuickNavChip(Icons.Rounded.Search, "Smart Search") { onOpenSearchInAtlas("") }
                                }
                                item {
                                    QuickNavChip(Icons.AutoMirrored.Rounded.MenuBook, "Encyclopedia", onOpenEncyclopedia)
                                }
                                item {
                                    QuickNavChip(Icons.Rounded.TempleHindu, "Tamil Nadu", onOpenTamilNadu)
                                }
                                item {
                                    QuickNavChip(Icons.Rounded.AutoAwesome, "Indian Culture", onOpenIndianCulture)
                                }
                                item {
                                    QuickNavChip(Icons.Rounded.Public, "Global Culture", onOpenGlobalCulture)
                                }
                                item {
                                    QuickNavChip(Icons.Rounded.Explore, "Atlas") { onOpenCategory(null) }
                                }
                                item {
                                    QuickNavChip(Icons.Rounded.Timeline, "Timeline", onOpenTimeline)
                                }
                                item {
                                    QuickNavChip(Icons.Rounded.Quiz, "Quiz & Cards", onOpenQuiz)
                                }
                                item {
                                    QuickNavChip(Icons.Rounded.SwapHoriz, "Compare", onOpenCompare)
                                }
                                item {
                                    QuickNavChip(Icons.Rounded.Bookmark, "Saved", onOpenSaved)
                                }
                            }
                        }
                    }
                }
            }
        }
    }
}

@Composable
private fun UserDashboardHeader(
    greetingName: String,
    isSignedIn: Boolean,
    exploredCount: Int,
    totalCatalog: Int,
    exploredRatio: Float,
    exploredPercent: Int,
    themeMode: ThemeMode,
    searchQuery: String,
    horizontalPadding: androidx.compose.ui.unit.Dp,
    onSearchQueryChange: (String) -> Unit,
    onBack: () -> Unit,
    onCycleTheme: () -> Unit
) {
    val goldAccent = Color(0xFFF5CA6B)

    Box(
        modifier = Modifier
            .fillMaxWidth()
            .clip(RoundedCornerShape(bottomStart = 32.dp, bottomEnd = 32.dp))
            .background(
                Brush.linearGradient(
                    colors = listOf(
                        Color(0xFF231512),
                        Color(0xFF7B2C1C),
                        Color(0xFF1E4D4E)
                    )
                )
            )
            .statusBarsPadding()
    ) {
        CulturalPatternBackdrop(
            modifier = Modifier.matchParentSize(),
            lineColor = goldAccent.copy(alpha = 0.16f),
            accentColor = Color.White.copy(alpha = 0.08f)
        )

        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = horizontalPadding, vertical = 16.dp)
        ) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                IconButton(
                    onClick = onBack,
                    modifier = Modifier
                        .size(40.dp)
                        .background(Color.White.copy(alpha = 0.14f), CircleShape)
                ) {
                    Icon(
                        imageVector = Icons.AutoMirrored.Rounded.ArrowBack,
                        contentDescription = "Back to Discover",
                        tint = Color(0xFFFAF4EA)
                    )
                }

                IconButton(
                    onClick = onCycleTheme,
                    modifier = Modifier
                        .size(40.dp)
                        .background(Color.White.copy(alpha = 0.14f), CircleShape)
                ) {
                    Icon(
                        imageVector = if (themeMode == ThemeMode.DARK)
                            Icons.Rounded.LightMode else Icons.Rounded.DarkMode,
                        contentDescription = "Toggle theme",
                        tint = goldAccent
                    )
                }
            }

            Spacer(modifier = Modifier.height(14.dp))

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Column(modifier = Modifier.weight(1f)) {
                    Text(
                        text = if (isSignedIn) "USER DASHBOARD" else "EXPLORER DASHBOARD",
                        style = MaterialTheme.typography.labelSmall,
                        color = goldAccent,
                        fontWeight = FontWeight.Bold
                    )
                    Spacer(modifier = Modifier.height(2.dp))
                    Text(
                        text = "Hello, $greetingName",
                        style = MaterialTheme.typography.displaySmall,
                        color = Color(0xFFFAF4EA),
                        maxLines = 1,
                        overflow = TextOverflow.Ellipsis
                    )
                    Text(
                        text = "$exploredCount of $totalCatalog cultural stories explored",
                        style = MaterialTheme.typography.bodySmall,
                        color = Color(0xFFEDE2D2).copy(alpha = 0.9f)
                    )
                }

                Spacer(modifier = Modifier.width(12.dp))

                // Progress ring
                Box(
                    modifier = Modifier.size(66.dp),
                    contentAlignment = Alignment.Center
                ) {
                    Canvas(modifier = Modifier.fillMaxSize()) {
                        val stroke = 6.dp.toPx()
                        drawArc(
                            color = Color.White.copy(alpha = 0.18f),
                            startAngle = 0f,
                            sweepAngle = 360f,
                            useCenter = false,
                            style = Stroke(width = stroke)
                        )
                        drawArc(
                            color = goldAccent,
                            startAngle = -90f,
                            sweepAngle = exploredRatio * 360f,
                            useCenter = false,
                            style = Stroke(width = stroke, cap = StrokeCap.Round)
                        )
                    }
                    Text(
                        text = "$exploredPercent%",
                        style = MaterialTheme.typography.labelLarge,
                        color = Color(0xFFFAF4EA),
                        fontWeight = FontWeight.Bold
                    )
                }
            }

            Spacer(modifier = Modifier.height(16.dp))

            // Live inline search bar
            OutlinedTextField(
                value = searchQuery,
                onValueChange = onSearchQueryChange,
                placeholder = {
                    Text(
                        "Search symbols, regions, rituals...",
                        color = Color(0xFF5E4E43)
                    )
                },
                leadingIcon = {
                    Icon(
                        imageVector = Icons.Rounded.Search,
                        contentDescription = null,
                        tint = Color(0xFF7B2C1C)
                    )
                },
                trailingIcon = {
                    if (searchQuery.isNotEmpty()) {
                        IconButton(onClick = { onSearchQueryChange("") }) {
                            Icon(
                                imageVector = Icons.Rounded.Close,
                                contentDescription = "Clear search",
                                tint = Color(0xFF5E4E43)
                            )
                        }
                    }
                },
                singleLine = true,
                shape = RoundedCornerShape(18.dp),
                colors = OutlinedTextFieldDefaults.colors(
                    focusedContainerColor = Color(0xFFFAF6F0),
                    unfocusedContainerColor = Color(0xFFFAF6F0),
                    focusedTextColor = Color(0xFF231B16),
                    unfocusedTextColor = Color(0xFF231B16),
                    focusedBorderColor = goldAccent,
                    unfocusedBorderColor = Color.Transparent
                ),
                modifier = Modifier.fillMaxWidth()
            )
        }
    }
}

@Composable
private fun DashboardStatPill(
    value: String,
    label: String,
    onClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    Surface(
        modifier = modifier.clickable(onClick = onClick),
        shape = RoundedCornerShape(16.dp),
        color = MaterialTheme.colorScheme.surface,
        border = BorderStroke(1.dp, MaterialTheme.colorScheme.outline.copy(alpha = 0.65f))
    ) {
        Column(
            modifier = Modifier.padding(vertical = 11.dp, horizontal = 4.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Text(
                text = value,
                style = MaterialTheme.typography.titleMedium,
                color = MaterialTheme.colorScheme.primary,
                fontWeight = FontWeight.Bold
            )
            Text(
                text = label,
                style = MaterialTheme.typography.labelSmall,
                color = MaterialTheme.colorScheme.onSurfaceVariant,
                maxLines = 1
            )
        }
    }
}

@Composable
private fun DashboardFeaturedSymbolCard(
    item: HeritageItem,
    isBookmarked: Boolean,
    onClick: () -> Unit,
    onToggleBookmark: () -> Unit
) {
    Card(
        modifier = Modifier
            .width(176.dp)
            .clickable(onClick = onClick),
        shape = RoundedCornerShape(22.dp),
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
        border = BorderStroke(1.dp, MaterialTheme.colorScheme.outline.copy(alpha = 0.6f)),
        elevation = CardDefaults.cardElevation(defaultElevation = 2.dp)
    ) {
        Column(modifier = Modifier.padding(11.dp)) {
            Box {
                HeritageArtworkMedallion(
                    item = item,
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(132.dp),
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
                text = "${item.origin} • ${item.eraLabel}",
                style = MaterialTheme.typography.bodySmall,
                color = MaterialTheme.colorScheme.onSurfaceVariant,
                maxLines = 1,
                overflow = TextOverflow.Ellipsis
            )
        }
    }
}

@Composable
private fun RecentlyViewedTopicCard(
    item: HeritageItem,
    isStarter: Boolean,
    onClick: () -> Unit
) {
    Card(
        modifier = Modifier
            .width(214.dp)
            .clickable(onClick = onClick),
        shape = RoundedCornerShape(18.dp),
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
        border = BorderStroke(1.dp, MaterialTheme.colorScheme.outline.copy(alpha = 0.6f))
    ) {
        Row(
            modifier = Modifier.padding(10.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(10.dp)
        ) {
            HeritageArtworkMedallion(
                item = item,
                circular = true,
                showOrnamentalRing = false,
                modifier = Modifier.size(56.dp)
            )
            Column(modifier = Modifier.weight(1f)) {
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(4.dp)
                ) {
                    Icon(
                        imageVector = if (isStarter) Icons.Rounded.AutoAwesome else Icons.Rounded.History,
                        contentDescription = null,
                        tint = MaterialTheme.colorScheme.primary,
                        modifier = Modifier.size(12.dp)
                    )
                    Text(
                        text = if (isStarter) "Suggested" else item.category.label,
                        style = MaterialTheme.typography.labelSmall,
                        color = MaterialTheme.colorScheme.primary,
                        fontWeight = FontWeight.Bold
                    )
                }
                Text(
                    text = item.title,
                    style = MaterialTheme.typography.titleSmall,
                    color = MaterialTheme.colorScheme.onSurface,
                    maxLines = 1,
                    overflow = TextOverflow.Ellipsis
                )
                Text(
                    text = item.origin,
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                    maxLines = 1,
                    overflow = TextOverflow.Ellipsis
                )
            }
        }
    }
}

@Composable
private fun PopularCategoryTile(
    topic: HeritageRepository.PopularTopicCategory,
    onClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    val accent = Color(topic.accentHex)
    val icon: ImageVector = when (topic.id) {
        "cat_symbols" -> Icons.Rounded.AutoAwesome
        "cat_traditions" -> Icons.Rounded.WbSunny
        "cat_heritage" -> Icons.Rounded.Public
        "topic_protection" -> Icons.Rounded.Shield
        "topic_crafts" -> Icons.Rounded.Palette
        else -> Icons.Rounded.AutoAwesome
    }

    Card(
        modifier = modifier.clickable(onClick = onClick),
        shape = RoundedCornerShape(20.dp),
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
        border = BorderStroke(1.dp, accent.copy(alpha = 0.30f))
    ) {
        Column(modifier = Modifier.padding(14.dp)) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Box(
                    modifier = Modifier
                        .size(38.dp)
                        .background(accent.copy(alpha = 0.14f), CircleShape),
                    contentAlignment = Alignment.Center
                ) {
                    Icon(
                        imageVector = icon,
                        contentDescription = null,
                        tint = accent,
                        modifier = Modifier.size(20.dp)
                    )
                }
                Surface(
                    shape = RoundedCornerShape(50),
                    color = accent.copy(alpha = 0.12f)
                ) {
                    Text(
                        text = "${topic.count}",
                        style = MaterialTheme.typography.labelMedium,
                        color = accent,
                        fontWeight = FontWeight.Bold,
                        modifier = Modifier.padding(horizontal = 9.dp, vertical = 3.dp)
                    )
                }
            }
            Spacer(modifier = Modifier.height(10.dp))
            Text(
                text = topic.title,
                style = MaterialTheme.typography.titleSmall,
                color = MaterialTheme.colorScheme.onSurface,
                fontWeight = FontWeight.Bold,
                maxLines = 1,
                overflow = TextOverflow.Ellipsis
            )
            Text(
                text = topic.subtitle,
                style = MaterialTheme.typography.bodySmall,
                color = MaterialTheme.colorScheme.onSurfaceVariant,
                maxLines = 1,
                overflow = TextOverflow.Ellipsis
            )
        }
    }
}

@Composable
private fun QuickNavChip(
    icon: ImageVector,
    label: String,
    onClick: () -> Unit
) {
    Surface(
        modifier = Modifier.clickable(onClick = onClick),
        shape = RoundedCornerShape(50),
        color = MaterialTheme.colorScheme.surfaceVariant,
        border = BorderStroke(1.dp, MaterialTheme.colorScheme.outline.copy(alpha = 0.65f))
    ) {
        Row(
            modifier = Modifier.padding(horizontal = 14.dp, vertical = 9.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(6.dp)
        ) {
            Icon(
                imageVector = icon,
                contentDescription = null,
                tint = MaterialTheme.colorScheme.primary,
                modifier = Modifier.size(16.dp)
            )
            Text(
                text = label,
                style = MaterialTheme.typography.labelLarge,
                color = MaterialTheme.colorScheme.onSurface,
                textAlign = TextAlign.Center
            )
        }
    }
}
