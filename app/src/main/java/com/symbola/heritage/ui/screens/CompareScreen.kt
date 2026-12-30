package com.symbola.heritage.ui.screens

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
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
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.rounded.ArrowBack
import androidx.compose.material.icons.rounded.Shuffle
import androidx.compose.material.icons.rounded.SwapHoriz
import androidx.compose.material.icons.rounded.Verified
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.ModalBottomSheet
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import com.symbola.heritage.data.model.HeritageItem
import com.symbola.heritage.data.repository.HeritageRepository
import com.symbola.heritage.ui.components.CategoryPill
import com.symbola.heritage.ui.components.HeritageArtworkMedallion

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun CompareScreen(
    initialLeftId: String? = null,
    onBack: () -> Unit,
    onOpenDetail: (String) -> Unit
) {
    val defaultPair = remember(initialLeftId) {
        val left = initialLeftId?.let { HeritageRepository.getItemById(it) }
            ?: HeritageRepository.getItemById("lotus")
            ?: HeritageRepository.allItems.first()
        val right = HeritageRepository.allItems.firstOrNull {
            it.id != left.id && it.region != left.region && it.category == left.category
        } ?: HeritageRepository.allItems.first { it.id != left.id }
        left to right
    }

    var leftItem by remember { mutableStateOf(defaultPair.first) }
    var rightItem by remember { mutableStateOf(defaultPair.second) }
    var pickingSide by remember { mutableStateOf<String?>(null) }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(MaterialTheme.colorScheme.background)
            .statusBarsPadding()
            .navigationBarsPadding()
    ) {
        // Header bar
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 12.dp, vertical = 10.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            Row(verticalAlignment = Alignment.CenterVertically) {
                IconButton(onClick = onBack) {
                    Icon(
                        imageVector = Icons.AutoMirrored.Rounded.ArrowBack,
                        contentDescription = "Back"
                    )
                }
                Column {
                    Text(
                        text = "Compare Heritage",
                        style = MaterialTheme.typography.headlineSmall,
                        color = MaterialTheme.colorScheme.onBackground
                    )
                    Text(
                        text = "Discover parallels across cultures",
                        style = MaterialTheme.typography.bodySmall,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                }
            }
            Row {
                IconButton(
                    onClick = {
                        val tmp = leftItem
                        leftItem = rightItem
                        rightItem = tmp
                    }
                ) {
                    Icon(
                        imageVector = Icons.Rounded.SwapHoriz,
                        contentDescription = "Swap items",
                        tint = MaterialTheme.colorScheme.primary
                    )
                }
                IconButton(
                    onClick = {
                        val pair = HeritageRepository.getRandomComparisonPair()
                        leftItem = pair.first
                        rightItem = pair.second
                    }
                ) {
                    Icon(
                        imageVector = Icons.Rounded.Shuffle,
                        contentDescription = "Random pair",
                        tint = MaterialTheme.colorScheme.primary
                    )
                }
            }
        }

        LazyColumn(
            modifier = Modifier.fillMaxSize(),
            contentPadding = PaddingValues(horizontal = 18.dp, vertical = 8.dp),
            verticalArrangement = Arrangement.spacedBy(14.dp)
        ) {
            // Dual medallion selector cards
            item {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(12.dp)
                ) {
                    CompareSelectorCard(
                        item = leftItem,
                        onPick = { pickingSide = "left" },
                        onOpen = { onOpenDetail(leftItem.id) },
                        modifier = Modifier.weight(1f)
                    )
                    CompareSelectorCard(
                        item = rightItem,
                        onPick = { pickingSide = "right" },
                        onOpen = { onOpenDetail(rightItem.id) },
                        modifier = Modifier.weight(1f)
                    )
                }
            }

            item {
                CompareAttributeRow(
                    label = "Region",
                    leftValue = leftItem.region.label,
                    rightValue = rightItem.region.label
                )
            }
            item {
                CompareAttributeRow(
                    label = "Origin",
                    leftValue = leftItem.origin,
                    rightValue = rightItem.origin
                )
            }
            item {
                CompareAttributeRow(
                    label = "Era",
                    leftValue = leftItem.eraLabel,
                    rightValue = rightItem.eraLabel
                )
            }
            item {
                CompareAttributeRow(
                    label = "Core Meaning",
                    leftValue = leftItem.coreMeaning,
                    rightValue = rightItem.coreMeaning
                )
            }
            item {
                ComparePaletteRow(
                    leftItem = leftItem,
                    rightItem = rightItem
                )
            }
            item {
                CompareAttributeRow(
                    label = "Traditions & Usage",
                    leftValue = leftItem.traditionsAndUsage,
                    rightValue = rightItem.traditionsAndUsage
                )
            }
            if (leftItem.unescoOrStatus != null || rightItem.unescoOrStatus != null) {
                item {
                    CompareAttributeRow(
                        label = "Heritage Recognition",
                        leftValue = leftItem.unescoOrStatus ?: "Revered cultural heritage",
                        rightValue = rightItem.unescoOrStatus ?: "Revered cultural heritage",
                        highlightIcon = true
                    )
                }
            }
        }
    }

    if (pickingSide != null) {
        ModalBottomSheet(onDismissRequest = { pickingSide = null }) {
            Column(modifier = Modifier.fillMaxWidth()) {
                Text(
                    text = "Select an Entry to Compare",
                    style = MaterialTheme.typography.titleLarge,
                    modifier = Modifier.padding(horizontal = 20.dp, vertical = 8.dp)
                )
                LazyColumn(
                    contentPadding = PaddingValues(horizontal = 18.dp, vertical = 8.dp),
                    verticalArrangement = Arrangement.spacedBy(8.dp),
                    modifier = Modifier.height(420.dp)
                ) {
                    items(HeritageRepository.allItems.sortedBy { it.title }, key = { it.id }) { candidate ->
                        Surface(
                            modifier = Modifier
                                .fillMaxWidth()
                                .clickable {
                                    if (pickingSide == "left") leftItem = candidate else rightItem = candidate
                                    pickingSide = null
                                },
                            shape = RoundedCornerShape(14.dp),
                            color = MaterialTheme.colorScheme.surfaceVariant
                        ) {
                            Row(
                                modifier = Modifier.padding(10.dp),
                                verticalAlignment = Alignment.CenterVertically,
                                horizontalArrangement = Arrangement.spacedBy(12.dp)
                            ) {
                                HeritageArtworkMedallion(
                                    item = candidate,
                                    circular = true,
                                    showOrnamentalRing = false,
                                    modifier = Modifier.size(44.dp)
                                )
                                Column(modifier = Modifier.weight(1f)) {
                                    Text(
                                        text = candidate.title,
                                        style = MaterialTheme.typography.titleSmall,
                                        maxLines = 1,
                                        overflow = TextOverflow.Ellipsis
                                    )
                                    Text(
                                        text = "${candidate.origin} • ${candidate.eraLabel}",
                                        style = MaterialTheme.typography.bodySmall,
                                        color = MaterialTheme.colorScheme.onSurfaceVariant,
                                        maxLines = 1
                                    )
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
private fun CompareSelectorCard(
    item: HeritageItem,
    onPick: () -> Unit,
    onOpen: () -> Unit,
    modifier: Modifier = Modifier
) {
    Card(
        modifier = modifier,
        shape = RoundedCornerShape(20.dp),
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
        border = BorderStroke(1.dp, MaterialTheme.colorScheme.outline.copy(alpha = 0.65f))
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(12.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            HeritageArtworkMedallion(
                item = item,
                circular = true,
                modifier = Modifier
                    .size(86.dp)
                    .clickable(onClick = onOpen)
            )
            Spacer(modifier = Modifier.height(8.dp))
            CategoryPill(category = item.category)
            Spacer(modifier = Modifier.height(6.dp))
            Text(
                text = item.title,
                style = MaterialTheme.typography.titleSmall,
                color = MaterialTheme.colorScheme.onSurface,
                textAlign = TextAlign.Center,
                maxLines = 2,
                overflow = TextOverflow.Ellipsis
            )
            Spacer(modifier = Modifier.height(8.dp))
            Surface(
                modifier = Modifier.clickable(onClick = onPick),
                shape = RoundedCornerShape(50),
                color = MaterialTheme.colorScheme.primaryContainer
            ) {
                Text(
                    text = "Change",
                    style = MaterialTheme.typography.labelMedium,
                    color = MaterialTheme.colorScheme.onPrimaryContainer,
                    fontWeight = FontWeight.Bold,
                    modifier = Modifier.padding(horizontal = 12.dp, vertical = 5.dp)
                )
            }
        }
    }
}

@Composable
private fun CompareAttributeRow(
    label: String,
    leftValue: String,
    rightValue: String,
    highlightIcon: Boolean = false
) {
    Card(
        shape = RoundedCornerShape(18.dp),
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
        border = BorderStroke(1.dp, MaterialTheme.colorScheme.outline.copy(alpha = 0.6f))
    ) {
        Column(modifier = Modifier.padding(14.dp)) {
            Row(
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(6.dp)
            ) {
                if (highlightIcon) {
                    Icon(
                        imageVector = Icons.Rounded.Verified,
                        contentDescription = null,
                        tint = MaterialTheme.colorScheme.tertiary,
                        modifier = Modifier.size(16.dp)
                    )
                }
                Text(
                    text = label.uppercase(),
                    style = MaterialTheme.typography.labelSmall,
                    color = MaterialTheme.colorScheme.primary,
                    fontWeight = FontWeight.Bold
                )
            }
            Spacer(modifier = Modifier.height(8.dp))
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                Text(
                    text = leftValue,
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.onSurface,
                    modifier = Modifier.weight(1f)
                )
                Box(
                    modifier = Modifier
                        .width(1.dp)
                        .height(36.dp)
                        .background(MaterialTheme.colorScheme.outline.copy(alpha = 0.65f))
                )
                Text(
                    text = rightValue,
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.onSurface,
                    modifier = Modifier.weight(1f)
                )
            }
        }
    }
}

@Composable
private fun ComparePaletteRow(leftItem: HeritageItem, rightItem: HeritageItem) {
    Card(
        shape = RoundedCornerShape(18.dp),
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
        border = BorderStroke(1.dp, MaterialTheme.colorScheme.outline.copy(alpha = 0.6f))
    ) {
        Column(modifier = Modifier.padding(14.dp)) {
            Text(
                text = "COLOR PALETTE",
                style = MaterialTheme.typography.labelSmall,
                color = MaterialTheme.colorScheme.primary,
                fontWeight = FontWeight.Bold
            )
            Spacer(modifier = Modifier.height(10.dp))
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                Row(
                    modifier = Modifier.weight(1f),
                    horizontalArrangement = Arrangement.spacedBy(6.dp)
                ) {
                    leftItem.colorSymbolism.take(4).forEach { swatch ->
                        Box(
                            modifier = Modifier
                                .size(24.dp)
                                .background(Color(swatch.hex), CircleShape)
                        )
                    }
                }
                Row(
                    modifier = Modifier.weight(1f),
                    horizontalArrangement = Arrangement.spacedBy(6.dp)
                ) {
                    rightItem.colorSymbolism.take(4).forEach { swatch ->
                        Box(
                            modifier = Modifier
                                .size(24.dp)
                                .background(Color(swatch.hex), CircleShape)
                        )
                    }
                }
            }
        }
    }
}
