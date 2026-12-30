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
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.AdminPanelSettings
import androidx.compose.material.icons.rounded.AutoAwesome
import androidx.compose.material.icons.rounded.BookmarkBorder
import androidx.compose.material.icons.rounded.Bookmarks
import androidx.compose.material.icons.rounded.Dashboard
import androidx.compose.material.icons.rounded.DeleteOutline
import androidx.compose.material.icons.rounded.EmojiEvents
import androidx.compose.material.icons.rounded.Explore
import androidx.compose.material.icons.rounded.Info
import androidx.compose.material.icons.automirrored.rounded.Logout
import androidx.compose.material.icons.automirrored.rounded.MenuBook
import androidx.compose.material.icons.rounded.LocalLibrary
import androidx.compose.material.icons.rounded.Lock
import androidx.compose.material.icons.rounded.Person
import androidx.compose.material.icons.rounded.Public
import androidx.compose.material.icons.rounded.TempleHindu
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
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
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import com.symbola.heritage.data.model.AchievementBadge
import com.symbola.heritage.data.model.ThemeMode
import com.symbola.heritage.data.repository.HeritageRepository
import com.symbola.heritage.ui.components.HeritageRowCard
import com.symbola.heritage.ui.components.SectionHeader
import com.symbola.heritage.viewmodel.SymbolaUiState

@Composable
fun SavedScreen(
    uiState: SymbolaUiState,
    onItemClick: (String) -> Unit,
    onToggleBookmark: (String) -> Unit,
    onSetThemeMode: (ThemeMode) -> Unit,
    onResetProgress: () -> Unit,
    onOpenExplore: () -> Unit,
    onOpenDashboard: () -> Unit,
    onOpenEncyclopedia: () -> Unit,
    onOpenTamilNadu: () -> Unit,
    onOpenIndianCulture: () -> Unit,
    onOpenGlobalCulture: () -> Unit,
    onOpenLogin: () -> Unit,
    onOpenAdminPortal: () -> Unit,
    onSignOut: () -> Unit
) {
    var showResetDialog by remember { mutableStateOf(false) }
    var showAboutDialog by remember { mutableStateOf(false) }

    LazyColumn(
        modifier = Modifier
            .fillMaxSize()
            .background(MaterialTheme.colorScheme.background),
        contentPadding = PaddingValues(top = 12.dp, bottom = 28.dp),
        verticalArrangement = Arrangement.spacedBy(18.dp)
    ) {
        item {
            Column(modifier = Modifier.padding(horizontal = 20.dp)) {
                Text(
                    text = "My Collection",
                    style = MaterialTheme.typography.displaySmall,
                    color = MaterialTheme.colorScheme.onBackground
                )
                Text(
                    text = "Saved entries, heritage badges & preferences",
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
            }
        }

        // Account Status Card
        item {
            Card(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 20.dp),
                shape = RoundedCornerShape(20.dp),
                colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
                border = BorderStroke(1.dp, MaterialTheme.colorScheme.outline.copy(alpha = 0.65f))
            ) {
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(14.dp),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(12.dp)
                ) {
                    Box(
                        modifier = Modifier
                            .size(46.dp)
                            .background(MaterialTheme.colorScheme.primaryContainer, CircleShape),
                        contentAlignment = Alignment.Center
                    ) {
                        Icon(
                            imageVector = Icons.Rounded.Person,
                            contentDescription = null,
                            tint = MaterialTheme.colorScheme.onPrimaryContainer
                        )
                    }
                    Column(modifier = Modifier.weight(1f)) {
                        Text(
                            text = if (uiState.isSignedIn && uiState.userDisplayName.isNotBlank())
                                uiState.userDisplayName
                            else "Guest Explorer",
                            style = MaterialTheme.typography.titleMedium,
                            color = MaterialTheme.colorScheme.onSurface
                        )
                        Text(
                            text = if (uiState.isSignedIn && uiState.userEmail.isNotBlank())
                                buildString {
                                    append(uiState.userEmail)
                                    if (uiState.userMobile.isNotBlank()) {
                                        append("\n${uiState.userMobile}")
                                    }
                                }
                            else "Sign in to personalize your vault",
                            style = MaterialTheme.typography.bodySmall,
                            color = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                    }
                    if (uiState.isSignedIn) {
                        TextButton(onClick = onSignOut) {
                            Icon(
                                imageVector = Icons.AutoMirrored.Rounded.Logout,
                                contentDescription = null,
                                modifier = Modifier.size(16.dp)
                            )
                            Spacer(modifier = Modifier.width(4.dp))
                            Text("Sign Out")
                        }
                    } else {
                        TextButton(onClick = onOpenLogin) {
                            Text("Sign In", fontWeight = FontWeight.Bold)
                        }
                    }
                }
            }
        }

        // Progress Overview
        item {
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 20.dp),
                horizontalArrangement = Arrangement.spacedBy(10.dp)
            ) {
                VaultStat("Saved", uiState.bookmarkedIds.size.toString(), Modifier.weight(1f))
                VaultStat("Explored", uiState.exploredIds.size.toString(), Modifier.weight(1f))
                VaultStat("Badges", "${uiState.unlockedBadgeIds.size}/${HeritageRepository.badges.size}", Modifier.weight(1f))
            }
        }

        // Achievement Badges
        item {
            Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
                SectionHeader(
                    title = "Heritage Badges",
                    subtitle = "Unlocked as you explore & learn",
                    modifier = Modifier.padding(horizontal = 20.dp)
                )
                LazyRow(
                    contentPadding = PaddingValues(horizontal = 20.dp),
                    horizontalArrangement = Arrangement.spacedBy(12.dp)
                ) {
                    items(HeritageRepository.badges, key = { it.id }) { badge ->
                        BadgeCard(
                            badge = badge,
                            unlocked = badge.id in uiState.unlockedBadgeIds
                        )
                    }
                }
            }
        }

        // Saved Bookmarks
        item {
            SectionHeader(
                title = "Bookmarked Heritage",
                subtitle = "${uiState.bookmarkedItems.size} saved for offline reading",
                modifier = Modifier.padding(horizontal = 20.dp)
            )
        }

        if (uiState.bookmarkedItems.isEmpty()) {
            item {
                Card(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(horizontal = 20.dp),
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
                            imageVector = Icons.Rounded.BookmarkBorder,
                            contentDescription = null,
                            tint = MaterialTheme.colorScheme.onSurfaceVariant,
                            modifier = Modifier.size(38.dp)
                        )
                        Spacer(modifier = Modifier.height(8.dp))
                        Text(
                            text = "Your vault is ready",
                            style = MaterialTheme.typography.titleMedium,
                            color = MaterialTheme.colorScheme.onSurface
                        )
                        Text(
                            text = "Tap the bookmark icon on any symbol or tradition to keep it here.",
                            style = MaterialTheme.typography.bodySmall,
                            color = MaterialTheme.colorScheme.onSurfaceVariant,
                            textAlign = TextAlign.Center
                        )
                        Spacer(modifier = Modifier.height(8.dp))
                        TextButton(onClick = onOpenExplore) {
                            Text("Explore Atlas")
                        }
                    }
                }
            }
        } else {
            items(uiState.bookmarkedItems, key = { it.id }) { item ->
                HeritageRowCard(
                    item = item,
                    isBookmarked = true,
                    onClick = { onItemClick(item.id) },
                    onToggleBookmark = { onToggleBookmark(item.id) },
                    modifier = Modifier.padding(horizontal = 20.dp)
                )
            }
        }

        // Settings & Theme
        item {
            Column(
                modifier = Modifier.padding(horizontal = 20.dp),
                verticalArrangement = Arrangement.spacedBy(10.dp)
            ) {
                SectionHeader(title = "Appearance & App")

                Card(
                    shape = RoundedCornerShape(18.dp),
                    colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
                    border = BorderStroke(1.dp, MaterialTheme.colorScheme.outline.copy(alpha = 0.6f))
                ) {
                    Column(modifier = Modifier.padding(14.dp)) {
                        Text(
                            text = "Theme Mode",
                            style = MaterialTheme.typography.titleSmall,
                            color = MaterialTheme.colorScheme.onSurface
                        )
                        Spacer(modifier = Modifier.height(10.dp))
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.spacedBy(8.dp)
                        ) {
                            ThemeMode.entries.forEach { mode ->
                                val selected = uiState.themeMode == mode
                                Surface(
                                    modifier = Modifier
                                        .weight(1f)
                                        .clickable { onSetThemeMode(mode) },
                                    shape = RoundedCornerShape(12.dp),
                                    color = if (selected) MaterialTheme.colorScheme.primary
                                    else MaterialTheme.colorScheme.surfaceVariant
                                ) {
                                    Text(
                                        text = mode.label,
                                        style = MaterialTheme.typography.labelLarge,
                                        color = if (selected) MaterialTheme.colorScheme.onPrimary
                                        else MaterialTheme.colorScheme.onSurfaceVariant,
                                        textAlign = TextAlign.Center,
                                        modifier = Modifier.padding(vertical = 10.dp)
                                    )
                                }
                            }
                        }
                    }
                }

                SettingsRow(
                    icon = Icons.Rounded.Public,
                    title = "Global Culture Explorer",
                    subtitle = "${HeritageRepository.worldCountries.size} countries across 6 world regions",
                    onClick = onOpenGlobalCulture
                )
                SettingsRow(
                    icon = Icons.Rounded.AutoAwesome,
                    title = "Indian Cultural Heritage",
                    subtitle = "${HeritageRepository.getIndianCultureItems().size} symbols, clothing, food, music, dance & festivals",
                    onClick = onOpenIndianCulture
                )
                SettingsRow(
                    icon = Icons.Rounded.TempleHindu,
                    title = "Tamil Nadu Heritage",
                    subtitle = "${HeritageRepository.getTamilNaduItems().size} temples, festivals, arts, architecture & symbols",
                    onClick = onOpenTamilNadu
                )
                SettingsRow(
                    icon = Icons.AutoMirrored.Rounded.MenuBook,
                    title = "Cultural Symbols Encyclopedia",
                    subtitle = "${HeritageRepository.symbols.size} Tamil, Indian, Asian, African, European & world symbols",
                    onClick = onOpenEncyclopedia
                )
                SettingsRow(
                    icon = Icons.Rounded.Dashboard,
                    title = "Open User Dashboard",
                    subtitle = "Featured symbols, recent topics, categories & search",
                    onClick = onOpenDashboard
                )
                SettingsRow(
                    icon = Icons.Rounded.AdminPanelSettings,
                    title = "Administrator Portal",
                    subtitle = if (uiState.isAdminSignedIn)
                        "Active admin session • Tap to open console"
                    else "Secure admin email & password login",
                    onClick = onOpenAdminPortal
                )
                SettingsRow(
                    icon = Icons.Rounded.Info,
                    title = "About Symbola",
                    subtitle = "Version 1.0.0 • Cultural Symbols, Traditions & Heritage",
                    onClick = { showAboutDialog = true }
                )
                SettingsRow(
                    icon = Icons.Rounded.DeleteOutline,
                    title = "Reset Saved Progress",
                    subtitle = "Clear bookmarks, explored history & quiz stats",
                    isDestructive = true,
                    onClick = { showResetDialog = true }
                )
            }
        }
    }

    if (showResetDialog) {
        AlertDialog(
            onDismissRequest = { showResetDialog = false },
            title = { Text("Reset progress?") },
            text = { Text("This clears your bookmarks, explored history, badges, and quiz records.") },
            confirmButton = {
                TextButton(
                    onClick = {
                        onResetProgress()
                        showResetDialog = false
                    }
                ) {
                    Text("Reset", color = MaterialTheme.colorScheme.error)
                }
            },
            dismissButton = {
                TextButton(onClick = { showResetDialog = false }) {
                    Text("Cancel")
                }
            }
        )
    }

    if (showAboutDialog) {
        AlertDialog(
            onDismissRequest = { showAboutDialog = false },
            title = { Text("Symbola – Cultural Symbols, Traditions & Heritage") },
            text = {
                Text(
                    "Symbola – Cultural Symbols, Traditions & Heritage from Around the World is a respectful offline cultural encyclopedia celebrating 46 curated symbols, living traditions, and heritage crafts across six global regions.\n\nEvery symbol illustration is rendered locally as crisp vector art so you can read, compare, listen, study flashcards, and learn anywhere."
                )
            },
            confirmButton = {
                TextButton(onClick = { showAboutDialog = false }) {
                    Text("Close")
                }
            }
        )
    }
}

@Composable
private fun VaultStat(label: String, value: String, modifier: Modifier = Modifier) {
    Surface(
        modifier = modifier,
        shape = RoundedCornerShape(16.dp),
        color = MaterialTheme.colorScheme.surface,
        border = BorderStroke(1.dp, MaterialTheme.colorScheme.outline.copy(alpha = 0.65f))
    ) {
        Column(
            modifier = Modifier.padding(vertical = 12.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Text(
                text = value,
                style = MaterialTheme.typography.titleLarge,
                color = MaterialTheme.colorScheme.primary
            )
            Text(
                text = label,
                style = MaterialTheme.typography.labelSmall,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )
        }
    }
}

@Composable
private fun BadgeCard(badge: AchievementBadge, unlocked: Boolean) {
    val icon = when (badge.iconKey) {
        "compass" -> Icons.Rounded.Explore
        "globe" -> Icons.Rounded.Public
        "bookmark" -> Icons.Rounded.Bookmarks
        "library" -> Icons.Rounded.LocalLibrary
        "spark" -> Icons.Rounded.AutoAwesome
        else -> Icons.Rounded.EmojiEvents
    }

    Card(
        modifier = Modifier.width(138.dp),
        shape = RoundedCornerShape(18.dp),
        colors = CardDefaults.cardColors(
            containerColor = if (unlocked) MaterialTheme.colorScheme.tertiaryContainer
            else MaterialTheme.colorScheme.surface
        ),
        border = BorderStroke(
            1.dp,
            if (unlocked) MaterialTheme.colorScheme.tertiary.copy(alpha = 0.7f)
            else MaterialTheme.colorScheme.outline.copy(alpha = 0.6f)
        )
    ) {
        Column(
            modifier = Modifier.padding(12.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Box(
                modifier = Modifier
                    .size(44.dp)
                    .background(
                        if (unlocked) MaterialTheme.colorScheme.tertiary.copy(alpha = 0.22f)
                        else MaterialTheme.colorScheme.surfaceVariant,
                        CircleShape
                    ),
                contentAlignment = Alignment.Center
            ) {
                Icon(
                    imageVector = if (unlocked) icon else Icons.Rounded.Lock,
                    contentDescription = null,
                    tint = if (unlocked) MaterialTheme.colorScheme.tertiary
                    else MaterialTheme.colorScheme.onSurfaceVariant,
                    modifier = Modifier.size(22.dp)
                )
            }
            Spacer(modifier = Modifier.height(8.dp))
            Text(
                text = badge.title,
                style = MaterialTheme.typography.labelLarge,
                color = if (unlocked) MaterialTheme.colorScheme.onTertiaryContainer
                else MaterialTheme.colorScheme.onSurfaceVariant,
                textAlign = TextAlign.Center,
                fontWeight = FontWeight.Bold
            )
            Text(
                text = if (unlocked) "Unlocked" else badge.requirement,
                style = MaterialTheme.typography.labelSmall,
                color = if (unlocked) MaterialTheme.colorScheme.tertiary
                else MaterialTheme.colorScheme.onSurfaceVariant.copy(alpha = 0.75f),
                textAlign = TextAlign.Center
            )
        }
    }
}

@Composable
private fun SettingsRow(
    icon: androidx.compose.ui.graphics.vector.ImageVector,
    title: String,
    subtitle: String,
    isDestructive: Boolean = false,
    onClick: () -> Unit
) {
    Surface(
        modifier = Modifier
            .fillMaxWidth()
            .clickable(onClick = onClick),
        shape = RoundedCornerShape(16.dp),
        color = MaterialTheme.colorScheme.surface,
        border = BorderStroke(1.dp, MaterialTheme.colorScheme.outline.copy(alpha = 0.6f))
    ) {
        Row(
            modifier = Modifier.padding(14.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            Icon(
                imageVector = icon,
                contentDescription = null,
                tint = if (isDestructive) Color(0xFFB83A2D) else MaterialTheme.colorScheme.primary
            )
            Column(modifier = Modifier.weight(1f)) {
                Text(
                    text = title,
                    style = MaterialTheme.typography.titleSmall,
                    color = if (isDestructive) Color(0xFFB83A2D) else MaterialTheme.colorScheme.onSurface
                )
                Text(
                    text = subtitle,
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
            }
        }
    }
}
