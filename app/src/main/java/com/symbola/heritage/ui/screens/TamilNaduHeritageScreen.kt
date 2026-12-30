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
import androidx.compose.material.icons.rounded.LocationOn
import androidx.compose.material.icons.rounded.TempleHindu
import androidx.compose.material.icons.rounded.Verified
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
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
import com.symbola.heritage.data.model.HeritageItem
import com.symbola.heritage.data.repository.HeritageRepository
import com.symbola.heritage.data.repository.HeritageRepository.TamilNaduPillar
import com.symbola.heritage.ui.components.CulturalPatternBackdrop
import com.symbola.heritage.ui.components.HeritageArtworkMedallion
import com.symbola.heritage.ui.components.OrnamentalLotusDivider

@Composable
fun TamilNaduHeritageScreen(
    bookmarkedIds: Set<String>,
    onBack: () -> Unit,
    onItemClick: (String) -> Unit,
    onToggleBookmark: (String) -> Unit
) {
    var selectedPillar by remember { mutableStateOf(TamilNaduPillar.ALL) }
    val items = remember(selectedPillar) {
        HeritageRepository.getTamilNaduItems(selectedPillar)
    }
    val allTnCount = remember { HeritageRepository.getTamilNaduItems(TamilNaduPillar.ALL).size }
    val unescoTnCount = remember {
        HeritageRepository.getTamilNaduItems(TamilNaduPillar.ALL).count { it.unescoOrStatus != null }
    }
    val activeAccent = Color(selectedPillar.accentHex)
    val goldAccent = Color(0xFFE5B959)

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(MaterialTheme.colorScheme.background)
            .navigationBarsPadding()
    ) {
        // Kanchipuram Maroon, Temple Ochre & Antique Gold Masthead
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .clip(RoundedCornerShape(bottomStart = 32.dp, bottomEnd = 32.dp))
                .background(
                    Brush.linearGradient(
                        colors = listOf(
                            Color(0xFF281216),
                            Color(0xFF8C2032),
                            Color(0xFF7D5224)
                        )
                    )
                )
                .statusBarsPadding()
        ) {
            CulturalPatternBackdrop(
                modifier = Modifier.matchParentSize(),
                lineColor = goldAccent.copy(alpha = 0.20f),
                accentColor = Color.White.copy(alpha = 0.08f)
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
                                imageVector = Icons.Rounded.TempleHindu,
                                contentDescription = null,
                                tint = goldAccent,
                                modifier = Modifier.size(14.dp)
                            )
                            Text(
                                text = "தமிழ்நாடு பாரம்பரியம்",
                                style = MaterialTheme.typography.labelSmall,
                                color = Color(0xFFF9E5B4),
                                fontWeight = FontWeight.Bold
                            )
                        }
                    }
                }

                Spacer(modifier = Modifier.height(14.dp))

                Text(
                    text = "Tamil Nadu Heritage",
                    style = MaterialTheme.typography.displaySmall.copy(fontSize = 30.sp),
                    color = Color(0xFFFAF4EA)
                )
                Spacer(modifier = Modifier.height(4.dp))
                Text(
                    text = "Living Chola temples, harvest festivals, silk weaving, Dravidian architecture & Sangam-era symbols.",
                    style = MaterialTheme.typography.bodySmall,
                    color = Color(0xFFF4E6D3).copy(alpha = 0.90f)
                )

                Spacer(modifier = Modifier.height(14.dp))

                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    TnStatPill("$allTnCount Entries", Modifier.weight(1f))
                    TnStatPill("$unescoTnCount UNESCO", Modifier.weight(1f))
                    TnStatPill("5 Pillars", Modifier.weight(1f))
                }
            }
        }

        Spacer(modifier = Modifier.height(12.dp))

        // Pillar Filter Chips: All, Temples, Festivals, Traditional Arts, Architecture, Symbols
        LazyRow(
            contentPadding = PaddingValues(horizontal = 18.dp),
            horizontalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            items(TamilNaduPillar.entries) { pillar ->
                val count = HeritageRepository.getTamilNaduItems(pillar).size
                val selected = selectedPillar == pillar
                val pColor = Color(pillar.accentHex)
                Surface(
                    modifier = Modifier.clickable { selectedPillar = pillar },
                    shape = RoundedCornerShape(50),
                    color = if (selected) pColor else MaterialTheme.colorScheme.surfaceVariant,
                    border = if (selected) null else BorderStroke(1.dp, MaterialTheme.colorScheme.outline)
                ) {
                    Text(
                        text = "${pillar.label} ($count)",
                        style = MaterialTheme.typography.labelLarge,
                        color = if (selected) Color.White else MaterialTheme.colorScheme.onSurfaceVariant,
                        fontWeight = if (selected) FontWeight.Bold else FontWeight.Medium,
                        modifier = Modifier.padding(horizontal = 14.dp, vertical = 8.dp)
                    )
                }
            }
        }

        // Subtitle Banner
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 20.dp, vertical = 10.dp),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Text(
                text = selectedPillar.subtitle,
                style = MaterialTheme.typography.bodySmall,
                color = MaterialTheme.colorScheme.onSurfaceVariant,
                maxLines = 1,
                overflow = TextOverflow.Ellipsis,
                modifier = Modifier.weight(1f)
            )
            Spacer(modifier = Modifier.width(8.dp))
            Text(
                text = "${items.size} stories",
                style = MaterialTheme.typography.labelMedium,
                color = activeAccent,
                fontWeight = FontWeight.Bold
            )
        }

        BoxWithConstraints(modifier = Modifier.weight(1f)) {
            val isWide = maxWidth >= 680.dp
            LazyColumn(
                contentPadding = PaddingValues(start = 18.dp, end = 18.dp, top = 4.dp, bottom = 28.dp),
                verticalArrangement = Arrangement.spacedBy(14.dp)
            ) {
                if (isWide) {
                    items(items.chunked(2)) { pair ->
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.spacedBy(14.dp)
                        ) {
                            pair.forEach { item ->
                                TamilNaduFeatureCard(
                                    item = item,
                                    isBookmarked = item.id in bookmarkedIds,
                                    onClick = { onItemClick(item.id) },
                                    onToggleBookmark = { onToggleBookmark(item.id) },
                                    modifier = Modifier.weight(1f)
                                )
                            }
                            if (pair.size == 1) Spacer(modifier = Modifier.weight(1f))
                        }
                    }
                } else {
                    items(items, key = { it.id }) { item ->
                        TamilNaduFeatureCard(
                            item = item,
                            isBookmarked = item.id in bookmarkedIds,
                            onClick = { onItemClick(item.id) },
                            onToggleBookmark = { onToggleBookmark(item.id) }
                        )
                    }
                }

                // Timeless Sangam Poetry Footer
                item {
                    Card(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(top = 6.dp),
                        shape = RoundedCornerShape(22.dp),
                        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surfaceVariant),
                        border = BorderStroke(1.dp, goldAccent.copy(alpha = 0.45f))
                    ) {
                        Column(
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(horizontal = 20.dp, vertical = 18.dp),
                            horizontalAlignment = Alignment.CenterHorizontally
                        ) {
                            OrnamentalLotusDivider(
                                modifier = Modifier
                                    .fillMaxWidth(0.6f)
                                    .height(14.dp),
                                color = goldAccent
                            )
                            Spacer(modifier = Modifier.height(10.dp))
                            Text(
                                text = "யாதும் ஊரே யாவரும் கேளிர்",
                                style = MaterialTheme.typography.titleMedium,
                                color = MaterialTheme.colorScheme.primary,
                                fontWeight = FontWeight.Bold,
                                textAlign = TextAlign.Center
                            )
                            Spacer(modifier = Modifier.height(4.dp))
                            Text(
                                text = "“Every town is my hometown; everyone is my kin.”",
                                style = MaterialTheme.typography.bodyMedium,
                                fontStyle = FontStyle.Italic,
                                color = MaterialTheme.colorScheme.onSurface,
                                textAlign = TextAlign.Center
                            )
                            Spacer(modifier = Modifier.height(4.dp))
                            Text(
                                text = "KANIYAN PUNGUNDRANAR • PURANANURU 192 (SANGAM ERA)",
                                style = MaterialTheme.typography.labelSmall,
                                color = MaterialTheme.colorScheme.onSurfaceVariant,
                                textAlign = TextAlign.Center
                            )
                        }
                    }
                }
            }
        }
    }
}

@Composable
private fun TnStatPill(text: String, modifier: Modifier = Modifier) {
    Surface(
        modifier = modifier,
        shape = RoundedCornerShape(12.dp),
        color = Color.Black.copy(alpha = 0.24f),
        border = BorderStroke(1.dp, Color.White.copy(alpha = 0.14f))
    ) {
        Text(
            text = text,
            style = MaterialTheme.typography.labelMedium,
            color = Color(0xFFF9E8C8),
            textAlign = TextAlign.Center,
            maxLines = 1,
            modifier = Modifier.padding(vertical = 7.dp, horizontal = 4.dp)
        )
    }
}

@Composable
private fun TamilNaduFeatureCard(
    item: HeritageItem,
    isBookmarked: Boolean,
    onClick: () -> Unit,
    onToggleBookmark: () -> Unit,
    modifier: Modifier = Modifier
) {
    Card(
        modifier = modifier
            .fillMaxWidth()
            .clickable(onClick = onClick),
        shape = RoundedCornerShape(22.dp),
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
        border = BorderStroke(1.dp, MaterialTheme.colorScheme.outline.copy(alpha = 0.65f)),
        elevation = CardDefaults.cardElevation(defaultElevation = 2.dp)
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(12.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            HeritageArtworkMedallion(
                item = item,
                modifier = Modifier.size(88.dp),
                cornerRadius = 16.dp
            )
            Column(modifier = Modifier.weight(1f)) {
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(6.dp)
                ) {
                    Surface(
                        shape = RoundedCornerShape(50),
                        color = item.accentColor.copy(alpha = 0.14f)
                    ) {
                        Text(
                            text = item.category.label.uppercase(),
                            style = MaterialTheme.typography.labelSmall,
                            color = item.accentColor,
                            fontWeight = FontWeight.Bold,
                            modifier = Modifier.padding(horizontal = 8.dp, vertical = 2.dp)
                        )
                    }
                    if (item.unescoOrStatus != null) {
                        Icon(
                            imageVector = Icons.Rounded.Verified,
                            contentDescription = "UNESCO",
                            tint = Color(0xFFC48F2A),
                            modifier = Modifier.size(15.dp)
                        )
                    }
                }
                Spacer(modifier = Modifier.height(4.dp))
                Text(
                    text = item.title,
                    style = MaterialTheme.typography.titleMedium,
                    color = MaterialTheme.colorScheme.onSurface,
                    maxLines = 1,
                    overflow = TextOverflow.Ellipsis
                )
                Text(
                    text = item.nativeOrAltName,
                    style = MaterialTheme.typography.bodySmall,
                    fontStyle = FontStyle.Italic,
                    color = MaterialTheme.colorScheme.primary,
                    maxLines = 1,
                    overflow = TextOverflow.Ellipsis
                )
                Spacer(modifier = Modifier.height(3.dp))
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(3.dp)
                ) {
                    Icon(
                        imageVector = Icons.Rounded.LocationOn,
                        contentDescription = null,
                        tint = MaterialTheme.colorScheme.onSurfaceVariant,
                        modifier = Modifier.size(12.dp)
                    )
                    Text(
                        text = "${item.origin} • ${item.eraLabel}",
                        style = MaterialTheme.typography.labelSmall,
                        color = MaterialTheme.colorScheme.onSurfaceVariant,
                        maxLines = 1,
                        overflow = TextOverflow.Ellipsis
                    )
                }
                Spacer(modifier = Modifier.height(3.dp))
                Text(
                    text = item.shortTagline,
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant.copy(alpha = 0.88f),
                    maxLines = 2,
                    overflow = TextOverflow.Ellipsis
                )
            }
            IconButton(onClick = onToggleBookmark) {
                Icon(
                    imageVector = if (isBookmarked) Icons.Rounded.Bookmark else Icons.Rounded.BookmarkBorder,
                    contentDescription = if (isBookmarked) "Remove bookmark" else "Save",
                    tint = if (isBookmarked) MaterialTheme.colorScheme.primary else MaterialTheme.colorScheme.onSurfaceVariant
                )
            }
        }
    }
}
