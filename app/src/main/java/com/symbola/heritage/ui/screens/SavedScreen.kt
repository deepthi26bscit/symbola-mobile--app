package com.symbola.heritage.ui.screens

import android.content.Intent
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
import androidx.compose.material.icons.automirrored.rounded.Logout
import androidx.compose.material.icons.automirrored.rounded.MenuBook
import androidx.compose.material.icons.rounded.AdminPanelSettings
import androidx.compose.material.icons.rounded.AutoAwesome
import androidx.compose.material.icons.rounded.Bookmark
import androidx.compose.material.icons.rounded.BookmarkBorder
import androidx.compose.material.icons.rounded.Bookmarks
import androidx.compose.material.icons.rounded.Close
import androidx.compose.material.icons.rounded.Dashboard
import androidx.compose.material.icons.rounded.DeleteOutline
import androidx.compose.material.icons.rounded.EditNote
import androidx.compose.material.icons.rounded.EmojiEvents
import androidx.compose.material.icons.rounded.Explore
import androidx.compose.material.icons.rounded.Favorite
import androidx.compose.material.icons.rounded.FavoriteBorder
import androidx.compose.material.icons.rounded.Info
import androidx.compose.material.icons.rounded.LocalLibrary
import androidx.compose.material.icons.rounded.Lock
import androidx.compose.material.icons.rounded.Person
import androidx.compose.material.icons.rounded.Public
import androidx.compose.material.icons.rounded.Search
import androidx.compose.material.icons.rounded.Share
import androidx.compose.material.icons.rounded.SupportAgent
import androidx.compose.material.icons.rounded.TempleHindu
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.FilterChip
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
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import com.symbola.heritage.data.model.AchievementBadge
import com.symbola.heritage.data.model.Category
import com.symbola.heritage.data.model.HeritageItem
import com.symbola.heritage.data.model.ThemeMode
import com.symbola.heritage.data.repository.HeritageRepository
import com.symbola.heritage.ui.components.CategoryPill
import com.symbola.heritage.ui.components.HeritageArtworkMedallion
import com.symbola.heritage.ui.components.SectionHeader
import com.symbola.heritage.viewmodel.SymbolaUiState

private enum class SavedTab(val label: String) {
    ALL("All Saved"),
    BOOKMARKS("Bookmarks"),
    FAVORITES("Favorites")
}

private enum class SavedSort(val label: String) {
    RECENT("Recent"),
    ALPHA("A–Z")
}

@Composable
fun SavedScreen(
    uiState: SymbolaUiState,
    onItemClick: (String) -> Unit,
    onToggleBookmark: (String) -> Unit,
    onToggleFavorite: (String) -> Unit,
    onSaveNote: (String, String) -> Unit,
    onClearBookmarks: () -> Unit,
    onClearFavorites: () -> Unit,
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
    val context = LocalContext.current
    var showResetDialog by remember { mutableStateOf(false) }
    var showClearSavedDialog by remember { mutableStateOf(false) }
    var showAboutDialog by remember { mutableStateOf(false) }
    var showSupportDialog by remember { mutableStateOf(false) }
    var selectedTab by remember { mutableStateOf(SavedTab.ALL) }
    var selectedCategory by remember { mutableStateOf<Category?>(null) }
    var savedSearch by remember { mutableStateOf("") }
    var sortMode by remember { mutableStateOf(SavedSort.RECENT) }
    var editingNoteItem by remember { mutableStateOf<HeritageItem?>(null) }

    val displayedSavedItems = remember(
        uiState.bookmarkedIds,
        uiState.bookmarkOrder,
        uiState.favoriteIds,
        selectedTab,
        selectedCategory,
        savedSearch,
        sortMode
    ) {
        val baseIds = when (selectedTab) {
            SavedTab.ALL -> uiState.allSavedIds
            SavedTab.BOOKMARKS -> uiState.bookmarkedIds
            SavedTab.FAVORITES -> uiState.favoriteIds
        }
        val orderMap = uiState.bookmarkOrder.withIndex().associate { it.value to it.index }
        val q = savedSearch.trim().lowercase()
        val filtered = baseIds.mapNotNull { HeritageRepository.getItemById(it) }.filter { item ->
            val catOk = selectedCategory == null || item.category == selectedCategory
            val qOk = q.isEmpty() ||
                item.title.lowercase().contains(q) ||
                item.origin.lowercase().contains(q) ||
                item.nativeOrAltName.lowercase().contains(q) ||
                (uiState.personalNotes[item.id]?.lowercase()?.contains(q) == true)
            catOk && qOk
        }
        when (sortMode) {
            SavedSort.RECENT -> filtered.sortedWith(
                compareBy<HeritageItem> { orderMap[it.id] ?: Int.MAX_VALUE }.thenBy { it.title }
            )
            SavedSort.ALPHA -> filtered.sortedBy { it.title }
        }
    }

    val exportSavedList: () -> Unit = {
        val exportItems = uiState.allSavedIds.mapNotNull { HeritageRepository.getItemById(it) }
            .sortedBy { it.title }
        val text = buildString {
            appendLine("My Saved Symbola Collection (${exportItems.size} items)")
            appendLine("====================================")
            exportItems.forEachIndexed { idx, item ->
                val labels = buildList {
                    if (item.id in uiState.bookmarkedIds) add("Bookmark")
                    if (item.id in uiState.favoriteIds) add("Favorite")
                }.joinToString(", ")
                appendLine("${idx + 1}. ${item.title} (${item.origin}) [$labels]")
                val note = uiState.personalNotes[item.id]
                if (!note.isNullOrBlank()) {
                    appendLine("   Note: $note")
                }
            }
            appendLine()
            append("Saved via Symbola – Cultural Symbols, Traditions & Heritage")
        }
        val intent = Intent(Intent.ACTION_SEND).apply {
            type = "text/plain"
            putExtra(Intent.EXTRA_SUBJECT, "My Symbola Saved Collection")
            putExtra(Intent.EXTRA_TEXT, text)
        }
        context.startActivity(Intent.createChooser(intent, "Share saved collection"))
    }

    LazyColumn(
        modifier = Modifier
            .fillMaxSize()
            .background(MaterialTheme.colorScheme.background),
        contentPadding = PaddingValues(top = 12.dp, bottom = 28.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        item {
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 20.dp),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Column(modifier = Modifier.weight(1f)) {
                    Text(
                        text = "My Collection",
                        style = MaterialTheme.typography.displaySmall,
                        color = MaterialTheme.colorScheme.onBackground
                    )
                    Text(
                        text = "Bookmarks, favorites, notes & heritage badges",
                        style = MaterialTheme.typography.bodySmall,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                }
                if (uiState.allSavedIds.isNotEmpty()) {
                    IconButton(onClick = exportSavedList) {
                        Icon(
                            imageVector = Icons.Rounded.Share,
                            contentDescription = "Share saved list",
                            tint = MaterialTheme.colorScheme.primary
                        )
                    }
                }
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

        // 4-Metric Vault Summary Row
        item {
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 20.dp),
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                VaultStat("Bookmarks", uiState.bookmarkedIds.size.toString(), Modifier.weight(1f))
                VaultStat("Favorites", uiState.favoriteIds.size.toString(), Modifier.weight(1f))
                VaultStat("Explored", uiState.exploredIds.size.toString(), Modifier.weight(1f))
                VaultStat("Badges", "${uiState.unlockedBadgeIds.size}/${HeritageRepository.badges.size}", Modifier.weight(1f))
            }
        }

        // Saved Collection Tabs: All Saved / Bookmarks / Favorites
        item {
            Column(
                modifier = Modifier.padding(horizontal = 20.dp),
                verticalArrangement = Arrangement.spacedBy(10.dp)
            ) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Text(
                        text = "Saved Reference Vault",
                        style = MaterialTheme.typography.titleLarge,
                        color = MaterialTheme.colorScheme.onBackground
                    )
                    if (uiState.allSavedIds.isNotEmpty()) {
                        TextButton(onClick = { showClearSavedDialog = true }) {
                            Text("Clear", color = MaterialTheme.colorScheme.error)
                        }
                    }
                }

                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .clip(RoundedCornerShape(50))
                        .background(MaterialTheme.colorScheme.surfaceVariant)
                        .padding(4.dp),
                    horizontalArrangement = Arrangement.spacedBy(4.dp)
                ) {
                    SavedTab.entries.forEach { tab ->
                        val count = when (tab) {
                            SavedTab.ALL -> uiState.allSavedIds.size
                            SavedTab.BOOKMARKS -> uiState.bookmarkedIds.size
                            SavedTab.FAVORITES -> uiState.favoriteIds.size
                        }
                        val selected = selectedTab == tab
                        Surface(
                            modifier = Modifier
                                .weight(1f)
                                .clickable { selectedTab = tab },
                            shape = RoundedCornerShape(50),
                            color = if (selected) MaterialTheme.colorScheme.primary else Color.Transparent
                        ) {
                            Text(
                                text = "${tab.label} ($count)",
                                style = MaterialTheme.typography.labelMedium,
                                color = if (selected) MaterialTheme.colorScheme.onPrimary
                                else MaterialTheme.colorScheme.onSurfaceVariant,
                                fontWeight = if (selected) FontWeight.Bold else FontWeight.Medium,
                                textAlign = TextAlign.Center,
                                maxLines = 1,
                                modifier = Modifier.padding(vertical = 8.dp, horizontal = 4.dp)
                            )
                        }
                    }
                }

                if (uiState.allSavedIds.isNotEmpty()) {
                    OutlinedTextField(
                        value = savedSearch,
                        onValueChange = { savedSearch = it },
                        placeholder = { Text("Search saved symbols or notes...") },
                        leadingIcon = { Icon(Icons.Rounded.Search, contentDescription = null) },
                        trailingIcon = {
                            if (savedSearch.isNotEmpty()) {
                                IconButton(onClick = { savedSearch = "" }) {
                                    Icon(Icons.Rounded.Close, contentDescription = "Clear")
                                }
                            }
                        },
                        singleLine = true,
                        shape = RoundedCornerShape(16.dp),
                        colors = OutlinedTextFieldDefaults.colors(
                            focusedContainerColor = MaterialTheme.colorScheme.surface,
                            unfocusedContainerColor = MaterialTheme.colorScheme.surface,
                            focusedBorderColor = MaterialTheme.colorScheme.primary,
                            unfocusedBorderColor = MaterialTheme.colorScheme.outline
                        ),
                        modifier = Modifier.fillMaxWidth()
                    )
                }
            }
        }

        // Category + Sort Chips inside Saved
        if (uiState.allSavedIds.isNotEmpty()) {
            item {
                LazyRow(
                    contentPadding = PaddingValues(horizontal = 20.dp),
                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    item {
                        FilterChip(
                            selected = sortMode == SavedSort.RECENT,
                            onClick = {
                                sortMode = if (sortMode == SavedSort.RECENT) SavedSort.ALPHA else SavedSort.RECENT
                            },
                            label = { Text("Sort: ${sortMode.label}") }
                        )
                    }
                    items(Category.entries) { cat ->
                        FilterChip(
                            selected = selectedCategory == cat,
                            onClick = { selectedCategory = if (selectedCategory == cat) null else cat },
                            label = { Text(cat.pluralLabel) }
                        )
                    }
                }
            }
        }

        if (displayedSavedItems.isEmpty()) {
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
                            imageVector = if (selectedTab == SavedTab.FAVORITES)
                                Icons.Rounded.FavoriteBorder else Icons.Rounded.BookmarkBorder,
                            contentDescription = null,
                            tint = MaterialTheme.colorScheme.onSurfaceVariant,
                            modifier = Modifier.size(38.dp)
                        )
                        Spacer(modifier = Modifier.height(8.dp))
                        Text(
                            text = when {
                                savedSearch.isNotBlank() || selectedCategory != null -> "No matching saved items"
                                selectedTab == SavedTab.FAVORITES -> "No favorites yet"
                                else -> "Your vault is ready"
                            },
                            style = MaterialTheme.typography.titleMedium,
                            color = MaterialTheme.colorScheme.onSurface
                        )
                        Text(
                            text = when {
                                savedSearch.isNotBlank() || selectedCategory != null ->
                                    "Try clearing your search or category filter."
                                selectedTab == SavedTab.FAVORITES ->
                                    "Tap the heart icon on any symbol detail page to mark it as a favorite."
                                else ->
                                    "Tap Bookmark or Heart on any symbol, tradition, or craft to keep it here for offline reference."
                            },
                            style = MaterialTheme.typography.bodySmall,
                            color = MaterialTheme.colorScheme.onSurfaceVariant,
                            textAlign = TextAlign.Center
                        )
                        Spacer(modifier = Modifier.height(8.dp))
                        TextButton(
                            onClick = {
                                if (savedSearch.isNotBlank() || selectedCategory != null) {
                                    savedSearch = ""
                                    selectedCategory = null
                                } else {
                                    onOpenExplore()
                                }
                            }
                        ) {
                            Text(if (savedSearch.isNotBlank() || selectedCategory != null) "Clear filters" else "Explore Atlas")
                        }
                    }
                }
            }
        } else {
            items(displayedSavedItems, key = { it.id }) { item ->
                SavedVaultCard(
                    item = item,
                    isBookmarked = item.id in uiState.bookmarkedIds,
                    isFavorite = item.id in uiState.favoriteIds,
                    note = uiState.personalNotes[item.id],
                    onClick = { onItemClick(item.id) },
                    onToggleBookmark = { onToggleBookmark(item.id) },
                    onToggleFavorite = { onToggleFavorite(item.id) },
                    onEditNote = { editingNoteItem = item },
                    modifier = Modifier.padding(horizontal = 20.dp)
                )
            }
        }

        // Achievement Badges
        item {
            Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
                SectionHeader(
                    title = "Heritage Badges",
                    subtitle = "Unlocked as you explore, save & learn",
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

        // Settings & App Shortcuts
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
                    icon = Icons.Rounded.SupportAgent,
                    title = "Contact, Feedback & Support",
                    subtitle = "Help & FAQ, send feedback, or contact Symbola support",
                    onClick = { showSupportDialog = true }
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
                    subtitle = "Clear bookmarks, favorites, notes, history & quiz stats",
                    isDestructive = true,
                    onClick = { showResetDialog = true }
                )
            }
        }
    }

    if (showSupportDialog) {
        HelpAndSupportDialog(
            onDismiss = { showSupportDialog = false },
            onSendFeedback = { feedbackText ->
                val shareIntent = Intent(Intent.ACTION_SEND).apply {
                    type = "text/plain"
                    putExtra(Intent.EXTRA_EMAIL, arrayOf("support@symbola.heritage.app"))
                    putExtra(Intent.EXTRA_SUBJECT, "Symbola App Feedback & Support")
                    putExtra(Intent.EXTRA_TEXT, feedbackText)
                }
                context.startActivity(Intent.createChooser(shareIntent, "Send Feedback / Support"))
            }
        )
    }

    // Add / Edit Reference Note Dialog
    editingNoteItem?.let { item ->
        var draft by remember(item.id) { mutableStateOf(uiState.personalNotes[item.id].orEmpty()) }
        AlertDialog(
            onDismissRequest = { editingNoteItem = null },
            title = { Text("Note: ${item.title}") },
            text = {
                OutlinedTextField(
                    value = draft,
                    onValueChange = { draft = it },
                    placeholder = { Text("Write a personal note for future reference...") },
                    minLines = 3,
                    maxLines = 5,
                    modifier = Modifier.fillMaxWidth()
                )
            },
            confirmButton = {
                Button(
                    onClick = {
                        onSaveNote(item.id, draft)
                        editingNoteItem = null
                    }
                ) {
                    Text("Save Note")
                }
            },
            dismissButton = {
                TextButton(onClick = { editingNoteItem = null }) {
                    Text("Cancel")
                }
            }
        )
    }

    if (showClearSavedDialog) {
        AlertDialog(
            onDismissRequest = { showClearSavedDialog = false },
            title = {
                Text(
                    when (selectedTab) {
                        SavedTab.BOOKMARKS -> "Clear all bookmarks?"
                        SavedTab.FAVORITES -> "Clear all favorites?"
                        SavedTab.ALL -> "Clear bookmarks & favorites?"
                    }
                )
            },
            text = { Text("Your explored history, quiz stats, and badges will remain intact.") },
            confirmButton = {
                TextButton(
                    onClick = {
                        when (selectedTab) {
                            SavedTab.BOOKMARKS -> onClearBookmarks()
                            SavedTab.FAVORITES -> onClearFavorites()
                            SavedTab.ALL -> {
                                onClearBookmarks()
                                onClearFavorites()
                            }
                        }
                        showClearSavedDialog = false
                    }
                ) {
                    Text("Clear", color = MaterialTheme.colorScheme.error)
                }
            },
            dismissButton = {
                TextButton(onClick = { showClearSavedDialog = false }) { Text("Cancel") }
            }
        )
    }

    if (showResetDialog) {
        AlertDialog(
            onDismissRequest = { showResetDialog = false },
            title = { Text("Reset progress?") },
            text = { Text("This clears your bookmarks, favorites, personal notes, explored history, badges, and quiz records.") },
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
                    "Symbola – Cultural Symbols, Traditions & Heritage from Around the World is a respectful offline cultural encyclopedia celebrating ${HeritageRepository.allItems.size} curated symbols, living traditions, and heritage crafts across six global regions and ${HeritageRepository.worldCountries.size} countries.\n\nEvery illustration is rendered locally as crisp vector art so you can read, bookmark, favorite, annotate, compare, listen, study flashcards, and learn anywhere."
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
private fun SavedVaultCard(
    item: HeritageItem,
    isBookmarked: Boolean,
    isFavorite: Boolean,
    note: String?,
    onClick: () -> Unit,
    onToggleBookmark: () -> Unit,
    onToggleFavorite: () -> Unit,
    onEditNote: () -> Unit,
    modifier: Modifier = Modifier
) {
    Card(
        modifier = modifier
            .fillMaxWidth()
            .clickable(onClick = onClick),
        shape = RoundedCornerShape(20.dp),
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
        border = BorderStroke(1.dp, MaterialTheme.colorScheme.outline.copy(alpha = 0.6f))
    ) {
        Column(modifier = Modifier.padding(12.dp)) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                HeritageArtworkMedallion(
                    item = item,
                    modifier = Modifier.size(68.dp),
                    cornerRadius = 14.dp
                )
                Column(modifier = Modifier.weight(1f)) {
                    CategoryPill(category = item.category)
                    Spacer(modifier = Modifier.height(3.dp))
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
                Column(horizontalAlignment = Alignment.CenterHorizontally) {
                    IconButton(onClick = onToggleFavorite, modifier = Modifier.size(34.dp)) {
                        Icon(
                            imageVector = if (isFavorite) Icons.Rounded.Favorite else Icons.Rounded.FavoriteBorder,
                            contentDescription = if (isFavorite) "Remove favorite" else "Add favorite",
                            tint = if (isFavorite) Color(0xFFC2306E) else MaterialTheme.colorScheme.onSurfaceVariant,
                            modifier = Modifier.size(20.dp)
                        )
                    }
                    IconButton(onClick = onToggleBookmark, modifier = Modifier.size(34.dp)) {
                        Icon(
                            imageVector = if (isBookmarked) Icons.Rounded.Bookmark else Icons.Rounded.BookmarkBorder,
                            contentDescription = if (isBookmarked) "Remove bookmark" else "Add bookmark",
                            tint = if (isBookmarked) MaterialTheme.colorScheme.primary else MaterialTheme.colorScheme.onSurfaceVariant,
                            modifier = Modifier.size(20.dp)
                        )
                    }
                }
            }

            Spacer(modifier = Modifier.height(8.dp))

            Surface(
                modifier = Modifier
                    .fillMaxWidth()
                    .clickable(onClick = onEditNote),
                shape = RoundedCornerShape(12.dp),
                color = MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.7f)
            ) {
                Row(
                    modifier = Modifier.padding(horizontal = 10.dp, vertical = 7.dp),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    Icon(
                        imageVector = Icons.Rounded.EditNote,
                        contentDescription = null,
                        tint = MaterialTheme.colorScheme.primary,
                        modifier = Modifier.size(16.dp)
                    )
                    Text(
                        text = if (!note.isNullOrBlank()) note else "Tap to add a personal reference note...",
                        style = MaterialTheme.typography.bodySmall,
                        fontStyle = if (note.isNullOrBlank()) FontStyle.Italic else FontStyle.Normal,
                        color = if (note.isNullOrBlank())
                            MaterialTheme.colorScheme.onSurfaceVariant.copy(alpha = 0.8f)
                        else MaterialTheme.colorScheme.onSurface,
                        maxLines = 2,
                        overflow = TextOverflow.Ellipsis
                    )
                }
            }
        }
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

@Composable
private fun HelpAndSupportDialog(
    onDismiss: () -> Unit,
    onSendFeedback: (String) -> Unit
) {
    var feedback by remember { mutableStateOf("") }
    var submitted by remember { mutableStateOf(false) }

    AlertDialog(
        onDismissRequest = onDismiss,
        title = {
            Text(
                text = "Contact, Feedback & Support",
                style = MaterialTheme.typography.headlineSmall
            )
        },
        text = {
            Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
                Text(
                    text = "Help & FAQ",
                    style = MaterialTheme.typography.titleSmall,
                    color = MaterialTheme.colorScheme.primary
                )
                Text(
                    text = "• All 87+ cultural entries, symbols, and quizzes work 100% offline.\n" +
                        "• Save entries to Bookmarks or Favorites and attach personal notes in your Vault.\n" +
                        "• Use Forgot Password on the Login screen to recover your account with a 6-digit OTP.",
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
                Text(
                    text = "Support Email: support@symbola.heritage.app",
                    style = MaterialTheme.typography.labelMedium,
                    color = MaterialTheme.colorScheme.onSurface
                )
                OutlinedTextField(
                    value = feedback,
                    onValueChange = {
                        feedback = it
                        submitted = false
                    },
                    label = { Text("Your Feedback or Question") },
                    placeholder = { Text("Share suggestions, report an issue, or request a cultural symbol...") },
                    minLines = 3,
                    maxLines = 4,
                    modifier = Modifier.fillMaxWidth()
                )
                if (submitted) {
                    Text(
                        text = "Thank you! Your feedback has been prepared for sending.",
                        style = MaterialTheme.typography.bodySmall,
                        color = MaterialTheme.colorScheme.primary
                    )
                }
            }
        },
        confirmButton = {
            Button(
                onClick = {
                    val text = feedback.trim().ifBlank { "Hello Symbola Support Team," }
                    submitted = true
                    onSendFeedback(text)
                }
            ) {
                Text("Send Feedback")
            }
        },
        dismissButton = {
            TextButton(onClick = onDismiss) {
                Text("Close")
            }
        }
    )
}
