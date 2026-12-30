package com.symbola.heritage.ui.screens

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
import androidx.compose.foundation.layout.navigationBarsPadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.rounded.ArrowBack
import androidx.compose.material.icons.rounded.Bookmark
import androidx.compose.material.icons.rounded.BookmarkBorder
import androidx.compose.material.icons.rounded.ChevronRight
import androidx.compose.material.icons.rounded.Close
import androidx.compose.material.icons.rounded.Public
import androidx.compose.material.icons.rounded.Search
import androidx.compose.material.icons.rounded.SearchOff
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.ModalBottomSheet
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
import androidx.compose.ui.text.font.FontStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.symbola.heritage.data.model.Region
import com.symbola.heritage.data.repository.HeritageRepository
import com.symbola.heritage.data.repository.HeritageRepository.CountryCulture
import com.symbola.heritage.ui.components.CulturalPatternBackdrop
import com.symbola.heritage.ui.components.HeritageArtworkMedallion
import com.symbola.heritage.ui.components.HeritageRowCard

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun GlobalCultureScreen(
    bookmarkedIds: Set<String>,
    onBack: () -> Unit,
    onItemClick: (String) -> Unit,
    onToggleBookmark: (String) -> Unit
) {
    var selectedRegion by remember { mutableStateOf<Region?>(null) }
    var searchQuery by remember { mutableStateOf("") }
    var activeCountry by remember { mutableStateOf<CountryCulture?>(null) }

    val countries = remember(selectedRegion, searchQuery) {
        HeritageRepository.getCountriesForRegion(region = selectedRegion, query = searchQuery)
    }

    val totalCountries = remember { HeritageRepository.worldCountries.size }
    val goldAccent = Color(0xFFE5B959)

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(MaterialTheme.colorScheme.background)
            .navigationBarsPadding()
    ) {
        // Oceanic Teal, Deep Indigo & Antique Gold Global Masthead
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .clip(RoundedCornerShape(bottomStart = 32.dp, bottomEnd = 32.dp))
                .background(
                    Brush.linearGradient(
                        colors = listOf(
                            Color(0xFF13293D),
                            Color(0xFF1D4E6E),
                            Color(0xFF2A6F5B)
                        )
                    )
                )
                .statusBarsPadding()
        ) {
            CulturalPatternBackdrop(
                modifier = Modifier.matchParentSize(),
                lineColor = goldAccent.copy(alpha = 0.16f),
                accentColor = Color.White.copy(alpha = 0.06f)
            )

            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 18.dp, vertical = 16.dp)
            ) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.SpaceBetween
                ) {
                    IconButton(
                        onClick = onBack,
                        modifier = Modifier
                            .size(40.dp)
                            .background(Color.White.copy(alpha = 0.14f), CircleShape)
                    ) {
                        Icon(
                            imageVector = Icons.AutoMirrored.Rounded.ArrowBack,
                            contentDescription = "Back",
                            tint = Color(0xFFFAF4EA)
                        )
                    }
                    Surface(
                        shape = RoundedCornerShape(50),
                        color = goldAccent.copy(alpha = 0.18f),
                        border = BorderStroke(1.dp, goldAccent.copy(alpha = 0.42f))
                    ) {
                        Row(
                            modifier = Modifier.padding(horizontal = 10.dp, vertical = 4.dp),
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.spacedBy(5.dp)
                        ) {
                            Icon(
                                imageVector = Icons.Rounded.Public,
                                contentDescription = null,
                                tint = goldAccent,
                                modifier = Modifier.size(14.dp)
                            )
                            Text(
                                text = "$totalCountries COUNTRIES • 6 REGIONS",
                                style = MaterialTheme.typography.labelSmall,
                                color = Color(0xFFF9E5B4),
                                fontWeight = FontWeight.Bold
                            )
                        }
                    }
                }

                Spacer(modifier = Modifier.height(12.dp))

                Text(
                    text = "Global Culture",
                    style = MaterialTheme.typography.displaySmall.copy(fontSize = 30.sp),
                    color = Color(0xFFFAF4EA)
                )
                Spacer(modifier = Modifier.height(4.dp))
                Text(
                    text = "Explore traditions, greetings, crafts & symbols country by country around the world.",
                    style = MaterialTheme.typography.bodySmall,
                    color = Color(0xFFE6F0F2).copy(alpha = 0.90f)
                )

                Spacer(modifier = Modifier.height(14.dp))

                OutlinedTextField(
                    value = searchQuery,
                    onValueChange = { searchQuery = it },
                    placeholder = {
                        Text(
                            "Search country, greeting, or symbol...",
                            color = Color(0xFF5E4E43)
                        )
                    },
                    leadingIcon = {
                        Icon(
                            imageVector = Icons.Rounded.Search,
                            contentDescription = null,
                            tint = Color(0xFF1D4E6E)
                        )
                    },
                    trailingIcon = {
                        if (searchQuery.isNotEmpty()) {
                            IconButton(onClick = { searchQuery = "" }) {
                                Icon(
                                    imageVector = Icons.Rounded.Close,
                                    contentDescription = "Clear search",
                                    tint = Color(0xFF5E4E43)
                                )
                            }
                        }
                    },
                    singleLine = true,
                    shape = RoundedCornerShape(16.dp),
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

        Spacer(modifier = Modifier.height(12.dp))

        // Region Filter Pills
        LazyRow(
            contentPadding = PaddingValues(horizontal = 18.dp),
            horizontalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            item {
                RegionFilterChip(
                    label = "All ($totalCountries)",
                    selected = selectedRegion == null,
                    accent = Color(0xFF1D4E6E),
                    onClick = { selectedRegion = null }
                )
            }
            items(Region.entries) { region ->
                val count = HeritageRepository.getCountriesForRegion(region).size
                RegionFilterChip(
                    label = "${region.shortLabel} ($count)",
                    selected = selectedRegion == region,
                    accent = Color(region.accentHex),
                    onClick = { selectedRegion = if (selectedRegion == region) null else region }
                )
            }
        }

        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 20.dp, vertical = 10.dp),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Text(
                text = selectedRegion?.label ?: "All Six World Regions",
                style = MaterialTheme.typography.bodySmall,
                color = MaterialTheme.colorScheme.onSurfaceVariant,
                maxLines = 1,
                overflow = TextOverflow.Ellipsis,
                modifier = Modifier.weight(1f)
            )
            Text(
                text = "${countries.size} countries",
                style = MaterialTheme.typography.labelMedium,
                color = MaterialTheme.colorScheme.primary,
                fontWeight = FontWeight.Bold
            )
        }

        if (countries.isEmpty()) {
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .weight(1f),
                contentAlignment = Alignment.Center
            ) {
                Column(horizontalAlignment = Alignment.CenterHorizontally) {
                    Icon(
                        imageVector = Icons.Rounded.SearchOff,
                        contentDescription = null,
                        tint = MaterialTheme.colorScheme.onSurfaceVariant,
                        modifier = Modifier.size(46.dp)
                    )
                    Spacer(modifier = Modifier.height(8.dp))
                    Text("No countries match \"$searchQuery\"", style = MaterialTheme.typography.titleMedium)
                    TextButton(onClick = { searchQuery = ""; selectedRegion = null }) {
                        Text("Reset filters")
                    }
                }
            }
        } else {
            BoxWithConstraints(modifier = Modifier.weight(1f)) {
                val isWide = maxWidth >= 680.dp
                LazyColumn(
                    contentPadding = PaddingValues(start = 18.dp, end = 18.dp, top = 4.dp, bottom = 28.dp),
                    verticalArrangement = Arrangement.spacedBy(12.dp)
                ) {
                    if (isWide) {
                        items(countries.chunked(2)) { pair ->
                            Row(
                                modifier = Modifier.fillMaxWidth(),
                                horizontalArrangement = Arrangement.spacedBy(12.dp)
                            ) {
                                pair.forEach { country ->
                                    CountryCultureCard(
                                        country = country,
                                        onClick = { activeCountry = country },
                                        modifier = Modifier.weight(1f)
                                    )
                                }
                                if (pair.size == 1) Spacer(modifier = Modifier.weight(1f))
                            }
                        }
                    } else {
                        items(countries, key = { it.id }) { country ->
                            CountryCultureCard(
                                country = country,
                                onClick = { activeCountry = country }
                            )
                        }
                    }
                }
            }
        }
    }

    // Interactive Country Detail Sheet listing all traditions & symbols from that country
    val selected = activeCountry
    if (selected != null) {
        ModalBottomSheet(onDismissRequest = { activeCountry = null }) {
            val countryItems = remember(selected.id) {
                selected.itemIds.mapNotNull { HeritageRepository.getItemById(it) }
            }
            val heroItem = remember(selected.heroItemId) {
                HeritageRepository.getItemById(selected.heroItemId)
            }
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 18.dp)
                    .navigationBarsPadding()
            ) {
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(14.dp),
                    modifier = Modifier.padding(bottom = 12.dp)
                ) {
                    if (heroItem != null) {
                        HeritageArtworkMedallion(
                            item = heroItem,
                            circular = true,
                            modifier = Modifier.size(64.dp)
                        )
                    }
                    Column(modifier = Modifier.weight(1f)) {
                        Text(
                            text = "${selected.region.shortLabel.uppercase()} • ${selected.code}",
                            style = MaterialTheme.typography.labelSmall,
                            color = Color(selected.accentHex),
                            fontWeight = FontWeight.Bold
                        )
                        Text(
                            text = selected.countryName,
                            style = MaterialTheme.typography.headlineSmall,
                            color = MaterialTheme.colorScheme.onSurface
                        )
                        Text(
                            text = "Greeting: ${selected.greeting}",
                            style = MaterialTheme.typography.bodySmall,
                            fontStyle = FontStyle.Italic,
                            color = MaterialTheme.colorScheme.primary
                        )
                    }
                }

                Text(
                    text = selected.summary,
                    style = MaterialTheme.typography.bodyMedium,
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                    modifier = Modifier.padding(bottom = 14.dp)
                )

                Text(
                    text = "Symbols & Traditions (${countryItems.size})",
                    style = MaterialTheme.typography.titleMedium,
                    fontWeight = FontWeight.Bold,
                    modifier = Modifier.padding(bottom = 8.dp)
                )

                LazyColumn(
                    verticalArrangement = Arrangement.spacedBy(10.dp),
                    contentPadding = PaddingValues(bottom = 24.dp),
                    modifier = Modifier.height(340.dp)
                ) {
                    items(countryItems, key = { it.id }) { item ->
                        HeritageRowCard(
                            item = item,
                            isBookmarked = item.id in bookmarkedIds,
                            onClick = {
                                activeCountry = null
                                onItemClick(item.id)
                            },
                            onToggleBookmark = { onToggleBookmark(item.id) }
                        )
                    }
                }
            }
        }
    }
}

@Composable
private fun RegionFilterChip(
    label: String,
    selected: Boolean,
    accent: Color,
    onClick: () -> Unit
) {
    Surface(
        modifier = Modifier.clickable(onClick = onClick),
        shape = RoundedCornerShape(50),
        color = if (selected) accent else MaterialTheme.colorScheme.surfaceVariant,
        border = if (selected) null else BorderStroke(1.dp, MaterialTheme.colorScheme.outline)
    ) {
        Text(
            text = label,
            style = MaterialTheme.typography.labelLarge,
            color = if (selected) Color.White else MaterialTheme.colorScheme.onSurfaceVariant,
            fontWeight = if (selected) FontWeight.Bold else FontWeight.Medium,
            modifier = Modifier.padding(horizontal = 14.dp, vertical = 8.dp)
        )
    }
}

@Composable
private fun CountryCultureCard(
    country: CountryCulture,
    onClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    val accent = Color(country.accentHex)
    val heroItem = remember(country.heroItemId) {
        HeritageRepository.getItemById(country.heroItemId) ?: HeritageRepository.allItems.first()
    }
    Card(
        modifier = modifier
            .fillMaxWidth()
            .clickable(onClick = onClick),
        shape = RoundedCornerShape(22.dp),
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
        border = BorderStroke(1.dp, accent.copy(alpha = 0.28f)),
        elevation = CardDefaults.cardElevation(defaultElevation = 2.dp)
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(14.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            Box(contentAlignment = Alignment.BottomEnd) {
                HeritageArtworkMedallion(
                    item = heroItem,
                    circular = true,
                    modifier = Modifier.size(72.dp)
                )
                Surface(
                    shape = CircleShape,
                    color = accent,
                    border = BorderStroke(1.5.dp, Color.White)
                ) {
                    Text(
                        text = country.code,
                        style = MaterialTheme.typography.labelSmall,
                        color = Color.White,
                        fontWeight = FontWeight.Bold,
                        textAlign = TextAlign.Center,
                        modifier = Modifier.padding(horizontal = 5.dp, vertical = 2.dp)
                    )
                }
            }
            Column(modifier = Modifier.weight(1f)) {
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(6.dp)
                ) {
                    Text(
                        text = country.region.shortLabel.uppercase(),
                        style = MaterialTheme.typography.labelSmall,
                        color = accent,
                        fontWeight = FontWeight.Bold
                    )
                    Text(
                        text = "• ${country.itemIds.size} entries",
                        style = MaterialTheme.typography.labelSmall,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                }
                Text(
                    text = country.countryName,
                    style = MaterialTheme.typography.titleMedium,
                    color = MaterialTheme.colorScheme.onSurface,
                    maxLines = 1,
                    overflow = TextOverflow.Ellipsis
                )
                Text(
                    text = country.greeting,
                    style = MaterialTheme.typography.bodySmall,
                    fontStyle = FontStyle.Italic,
                    color = MaterialTheme.colorScheme.primary,
                    maxLines = 1,
                    overflow = TextOverflow.Ellipsis
                )
                Spacer(modifier = Modifier.height(2.dp))
                Text(
                    text = country.summary,
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                    maxLines = 2,
                    overflow = TextOverflow.Ellipsis
                )
            }
            Icon(
                imageVector = Icons.Rounded.ChevronRight,
                contentDescription = "Open ${country.countryName}",
                tint = MaterialTheme.colorScheme.onSurfaceVariant
            )
        }
    }
}
