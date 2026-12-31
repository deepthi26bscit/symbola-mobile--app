package com.symbola.heritage.ui.screens

import android.content.Intent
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
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.rounded.ArrowBack
import androidx.compose.material.icons.automirrored.rounded.Logout
import androidx.compose.material.icons.rounded.Add
import androidx.compose.material.icons.rounded.AdminPanelSettings
import androidx.compose.material.icons.rounded.Assessment
import androidx.compose.material.icons.rounded.AutoAwesome
import androidx.compose.material.icons.rounded.Category
import androidx.compose.material.icons.rounded.CheckCircle
import androidx.compose.material.icons.rounded.ChevronRight
import androidx.compose.material.icons.rounded.Flag
import androidx.compose.material.icons.rounded.Groups
import androidx.compose.material.icons.rounded.LockReset
import androidx.compose.material.icons.rounded.Person
import androidx.compose.material.icons.rounded.Security
import androidx.compose.material.icons.rounded.Share
import androidx.compose.material.icons.rounded.Visibility
import androidx.compose.material.icons.rounded.VisibilityOff
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.FilterChip
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.OutlinedTextField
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
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.text.input.VisualTransformation
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import com.symbola.heritage.data.auth.AdminAuthManager
import com.symbola.heritage.data.auth.AuthValidator
import com.symbola.heritage.data.model.AdminReport
import com.symbola.heritage.data.model.Category
import com.symbola.heritage.data.model.ReportStatus
import com.symbola.heritage.data.repository.AdminAnalytics
import com.symbola.heritage.data.repository.AdminStatsSnapshot
import com.symbola.heritage.data.repository.HeritageRepository
import com.symbola.heritage.ui.components.CulturalPatternBackdrop
import com.symbola.heritage.ui.components.HeritageArtworkMedallion
import com.symbola.heritage.ui.components.SectionHeader
import com.symbola.heritage.ui.theme.ErrorCrimson
import com.symbola.heritage.ui.theme.SuccessGreen
import com.symbola.heritage.viewmodel.SymbolaUiState

private enum class AdminTab(val label: String) {
    OVERVIEW("Overview"),
    CATALOG("Catalog"),
    REPORTS("Reports"),
    USERS("Users")
}

@Composable
fun AdminDashboardScreen(
    uiState: SymbolaUiState,
    onBack: () -> Unit,
    onOpenItem: (String) -> Unit,
    onMarkReportReviewed: (String) -> Unit,
    onResolveReport: (String) -> Unit,
    onReopenReport: (String) -> Unit,
    onAddReport: (title: String, category: String, details: String, severity: String) -> Unit,
    onUpdateAdminProfile: (name: String, email: String, phone: String, roleTitle: String, bio: String) -> String?,
    onChangeAdminPassword: (currentPassword: String, newPassword: String, confirmPassword: String) -> String?,
    onSignOutAdmin: () -> Unit
) {
    val context = LocalContext.current
    val goldAccent = Color(0xFFE5B959)
    val obsidianDark = Color(0xFF14110F)

    var selectedTab by remember { mutableStateOf(AdminTab.OVERVIEW) }
    var reportFilter by remember { mutableStateOf<ReportStatus?>(null) }
    var showChangePasswordDialog by remember { mutableStateOf(false) }
    var showEditAdminProfileDialog by remember { mutableStateOf(false) }
    var showAddReportDialog by remember { mutableStateOf(false) }

    val allReports = uiState.adminReports
    val snapshot = remember(
        uiState.registeredUserCount,
        uiState.exploredIds.size,
        allReports,
        uiState.reviewedReportIds,
        uiState.resolvedReportIds
    ) {
        AdminAnalytics.computeSnapshot(
            registeredUserCount = uiState.registeredUserCount,
            exploredCount = uiState.exploredIds.size,
            allReports = allReports,
            reviewedReportIds = uiState.reviewedReportIds,
            resolvedReportIds = uiState.resolvedReportIds
        )
    }

    val shareSummary: () -> Unit = {
        val text = AdminAnalytics.formatShareableSummary(
            snapshot = snapshot,
            bookmarkedCount = uiState.bookmarkedIds.size,
            quizzesCompleted = uiState.quizzesCompleted,
            bestQuizPercent = uiState.bestQuizScorePercent,
            adminEmail = uiState.adminEmail
        )
        val intent = Intent(Intent.ACTION_SEND).apply {
            type = "text/plain"
            putExtra(Intent.EXTRA_SUBJECT, "Symbola Administrator Summary Report")
            putExtra(Intent.EXTRA_TEXT, text)
        }
        context.startActivity(Intent.createChooser(intent, "Export admin report"))
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(MaterialTheme.colorScheme.background)
            .navigationBarsPadding()
    ) {
        // Authoritative Obsidian & Antique Gold Header
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .background(
                    Brush.linearGradient(
                        colors = listOf(Color(0xFF0E0C0A), Color(0xFF231C14), Color(0xFF1A3A3A))
                    )
                )
                .statusBarsPadding()
        ) {
            CulturalPatternBackdrop(
                modifier = Modifier.matchParentSize(),
                lineColor = goldAccent.copy(alpha = 0.14f),
                accentColor = Color.White.copy(alpha = 0.04f)
            )

            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 14.dp, vertical = 12.dp)
            ) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.SpaceBetween
                ) {
                    Row(verticalAlignment = Alignment.CenterVertically, modifier = Modifier.weight(1f)) {
                        IconButton(onClick = onBack) {
                            Icon(
                                imageVector = Icons.AutoMirrored.Rounded.ArrowBack,
                                contentDescription = "Back",
                                tint = Color(0xFFFAF4EA)
                            )
                        }
                        Column {
                            Text(
                                text = "Admin Dashboard",
                                style = MaterialTheme.typography.headlineSmall,
                                color = Color(0xFFFAF4EA)
                            )
                            Text(
                                text = uiState.adminEmail.ifBlank { "Authorized Administrator" },
                                style = MaterialTheme.typography.labelSmall,
                                color = goldAccent,
                                maxLines = 1,
                                overflow = TextOverflow.Ellipsis
                            )
                        }
                    }

                    Row(verticalAlignment = Alignment.CenterVertically) {
                        IconButton(onClick = shareSummary) {
                            Icon(
                                imageVector = Icons.Rounded.Share,
                                contentDescription = "Export summary report",
                                tint = Color(0xFFFAF4EA)
                            )
                        }
                        IconButton(onClick = onSignOutAdmin) {
                            Icon(
                                imageVector = Icons.AutoMirrored.Rounded.Logout,
                                contentDescription = "Sign out admin",
                                tint = goldAccent
                            )
                        }
                    }
                }

                Spacer(modifier = Modifier.height(10.dp))

                // Tab bar
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .clip(RoundedCornerShape(50))
                        .background(Color.Black.copy(alpha = 0.30f))
                        .padding(4.dp),
                    horizontalArrangement = Arrangement.spacedBy(4.dp)
                ) {
                    AdminTab.entries.forEach { tab ->
                        val selected = selectedTab == tab
                        Surface(
                            modifier = Modifier
                                .weight(1f)
                                .clickable { selectedTab = tab },
                            shape = RoundedCornerShape(50),
                            color = if (selected) goldAccent else Color.Transparent
                        ) {
                            Text(
                                text = if (tab == AdminTab.REPORTS && snapshot.openReports > 0)
                                    "${tab.label} (${snapshot.openReports})"
                                else tab.label,
                                style = MaterialTheme.typography.labelMedium,
                                color = if (selected) obsidianDark else Color(0xFFFAF4EA).copy(alpha = 0.85f),
                                fontWeight = if (selected) FontWeight.Bold else FontWeight.Medium,
                                textAlign = TextAlign.Center,
                                maxLines = 1,
                                modifier = Modifier.padding(vertical = 8.dp, horizontal = 4.dp)
                            )
                        }
                    }
                }
            }
        }

        // Responsive Tab Content
        BoxWithConstraints(modifier = Modifier.fillMaxSize()) {
            val isWide = maxWidth >= 600.dp

            when (selectedTab) {
                AdminTab.OVERVIEW -> AdminOverviewTab(
                    snapshot = snapshot,
                    uiState = uiState,
                    isWide = isWide,
                    onOpenTab = { selectedTab = it },
                    onExportReport = shareSummary
                )
                AdminTab.CATALOG -> AdminCatalogTab(
                    snapshot = snapshot,
                    onOpenItem = onOpenItem
                )
                AdminTab.REPORTS -> AdminReportsTab(
                    reports = allReports,
                    reviewedIds = uiState.reviewedReportIds,
                    resolvedIds = uiState.resolvedReportIds,
                    selectedFilter = reportFilter,
                    onSelectFilter = { reportFilter = it },
                    onMarkReviewed = onMarkReportReviewed,
                    onResolve = onResolveReport,
                    onReopen = onReopenReport,
                    onOpenItem = onOpenItem,
                    onOpenAddReport = { showAddReportDialog = true },
                    onExportReport = shareSummary
                )
                AdminTab.USERS -> AdminUsersTab(
                    uiState = uiState,
                    snapshot = snapshot,
                    onEditProfileClick = { showEditAdminProfileDialog = true },
                    onChangePasswordClick = { showChangePasswordDialog = true },
                    onSignOutAdmin = onSignOutAdmin
                )
            }
        }
    }

    if (showEditAdminProfileDialog) {
        EditAdminProfileDialog(
            uiState = uiState,
            onDismiss = { showEditAdminProfileDialog = false },
            onSave = onUpdateAdminProfile
        )
    }

    if (showChangePasswordDialog) {
        ChangeAdminPasswordDialog(
            onDismiss = { showChangePasswordDialog = false },
            onSubmit = onChangeAdminPassword
        )
    }

    if (showAddReportDialog) {
        AddAdminReportDialog(
            onDismiss = { showAddReportDialog = false },
            onAdd = { title, category, details, severity ->
                onAddReport(title, category, details, severity)
                showAddReportDialog = false
            }
        )
    }
}

@Composable
private fun AdminOverviewTab(
    snapshot: AdminStatsSnapshot,
    uiState: SymbolaUiState,
    isWide: Boolean,
    onOpenTab: (AdminTab) -> Unit,
    onExportReport: () -> Unit
) {
    LazyColumn(
        modifier = Modifier.fillMaxSize(),
        contentPadding = PaddingValues(horizontal = 18.dp, vertical = 18.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        // Primary 4 KPI cards (Total Users, Cultural Symbols, Categories, Reports)
        item {
            SectionHeader(
                title = "Key Metrics",
                subtitle = "Live platform snapshot"
            )
        }
        item {
            val kpis = listOf(
                AdminKpiData(
                    icon = Icons.Rounded.Groups,
                    label = "Total Users",
                    value = snapshot.totalUsers.toString(),
                    caption = "Registered on device",
                    tint = Color(0xFF1E4D4E),
                    targetTab = AdminTab.USERS
                ),
                AdminKpiData(
                    icon = Icons.Rounded.AutoAwesome,
                    label = "Cultural Symbols",
                    value = snapshot.totalSymbols.toString(),
                    caption = "${snapshot.totalEntries} total entries",
                    tint = Color(0xFF9E3E2A),
                    targetTab = AdminTab.CATALOG
                ),
                AdminKpiData(
                    icon = Icons.Rounded.Category,
                    label = "Categories",
                    value = snapshot.totalCategories.toString(),
                    caption = "${snapshot.totalRegions} global regions",
                    tint = Color(0xFFC48F2A),
                    targetTab = AdminTab.CATALOG
                ),
                AdminKpiData(
                    icon = Icons.Rounded.Flag,
                    label = "Reports",
                    value = "${snapshot.openReports} Open",
                    caption = "${snapshot.resolvedReports} resolved",
                    tint = if (snapshot.openReports > 0) Color(0xFFB83A2D) else SuccessGreen,
                    targetTab = AdminTab.REPORTS
                )
            )
            if (isWide) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(12.dp)
                ) {
                    kpis.forEach { kpi ->
                        AdminKpiCard(kpi, { onOpenTab(kpi.targetTab) }, Modifier.weight(1f))
                    }
                }
            } else {
                Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
                    Row(horizontalArrangement = Arrangement.spacedBy(10.dp)) {
                        AdminKpiCard(kpis[0], { onOpenTab(kpis[0].targetTab) }, Modifier.weight(1f))
                        AdminKpiCard(kpis[1], { onOpenTab(kpis[1].targetTab) }, Modifier.weight(1f))
                    }
                    Row(horizontalArrangement = Arrangement.spacedBy(10.dp)) {
                        AdminKpiCard(kpis[2], { onOpenTab(kpis[2].targetTab) }, Modifier.weight(1f))
                        AdminKpiCard(kpis[3], { onOpenTab(kpis[3].targetTab) }, Modifier.weight(1f))
                    }
                }
            }
        }

        // Category Distribution Donut Chart
        item {
            SectionHeader(
                title = "Category Distribution",
                subtitle = "Share of symbols, traditions & living heritage"
            )
        }
        item {
            CategoryDonutChartCard(snapshot = snapshot)
        }

        // Regional Coverage Bar Chart
        item {
            SectionHeader(
                title = "Global Region Coverage",
                subtitle = "Entries across all six cultural corridors"
            )
        }
        item {
            RegionalBarChartCard(snapshot = snapshot)
        }

        // Application Statistics Grid
        item {
            SectionHeader(
                title = "Application Statistics",
                subtitle = "Content inventory & local engagement"
            )
        }
        item {
            Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
                Row(horizontalArrangement = Arrangement.spacedBy(10.dp)) {
                    StatMiniTile("UNESCO Listed", "${snapshot.unescoCount}", Modifier.weight(1f))
                    StatMiniTile("Quiz Questions", "${snapshot.quizQuestionsCount}", Modifier.weight(1f))
                    StatMiniTile("Timeline Items", "${snapshot.timelineCount}", Modifier.weight(1f))
                }
                Row(horizontalArrangement = Arrangement.spacedBy(10.dp)) {
                    StatMiniTile("Explored", "${snapshot.exploredPercent}%", Modifier.weight(1f))
                    StatMiniTile("Bookmarks", "${uiState.bookmarkedIds.size}", Modifier.weight(1f))
                    StatMiniTile("Quizzes Done", "${uiState.quizzesCompleted}", Modifier.weight(1f))
                }
                Row(horizontalArrangement = Arrangement.spacedBy(10.dp)) {
                    StatMiniTile("Best Quiz Score", "${uiState.bestQuizScorePercent}%", Modifier.weight(1f))
                    StatMiniTile("Best Streak", "${uiState.bestStreak}", Modifier.weight(1f))
                    StatMiniTile("Badges", "${uiState.unlockedBadgeIds.size}/${snapshot.badgesCount}", Modifier.weight(1f))
                }
            }
        }

        // Export Summary Action
        item {
            Button(
                onClick = onExportReport,
                modifier = Modifier
                    .fillMaxWidth()
                    .height(50.dp),
                shape = RoundedCornerShape(16.dp),
                colors = ButtonDefaults.buttonColors(
                    containerColor = Color(0xFF14110F),
                    contentColor = Color(0xFFE5B959)
                )
            ) {
                Icon(Icons.Rounded.Assessment, contentDescription = null, modifier = Modifier.size(18.dp))
                Spacer(modifier = Modifier.width(8.dp))
                Text("Export Summary Report", fontWeight = FontWeight.Bold)
            }
        }
    }
}

private data class AdminKpiData(
    val icon: ImageVector,
    val label: String,
    val value: String,
    val caption: String,
    val tint: Color,
    val targetTab: AdminTab
)

@Composable
private fun AdminKpiCard(
    data: AdminKpiData,
    onClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    Card(
        modifier = modifier.clickable(onClick = onClick),
        shape = RoundedCornerShape(20.dp),
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
        border = BorderStroke(1.dp, MaterialTheme.colorScheme.outline.copy(alpha = 0.65f))
    ) {
        Column(modifier = Modifier.padding(14.dp)) {
            Box(
                modifier = Modifier
                    .size(38.dp)
                    .background(data.tint.copy(alpha = 0.14f), CircleShape),
                contentAlignment = Alignment.Center
            ) {
                Icon(
                    imageVector = data.icon,
                    contentDescription = null,
                    tint = data.tint,
                    modifier = Modifier.size(20.dp)
                )
            }
            Spacer(modifier = Modifier.height(10.dp))
            Text(
                text = data.value,
                style = MaterialTheme.typography.headlineSmall,
                color = MaterialTheme.colorScheme.onSurface,
                fontWeight = FontWeight.Bold
            )
            Text(
                text = data.label,
                style = MaterialTheme.typography.labelLarge,
                color = MaterialTheme.colorScheme.onSurface
            )
            Text(
                text = data.caption,
                style = MaterialTheme.typography.labelSmall,
                color = MaterialTheme.colorScheme.onSurfaceVariant,
                maxLines = 1,
                overflow = TextOverflow.Ellipsis
            )
        }
    }
}

@Composable
private fun CategoryDonutChartCard(snapshot: AdminStatsSnapshot) {
    val categoryColors = listOf(
        Category.SYMBOL to Color(0xFF9E3E2A),
        Category.TRADITION to Color(0xFFC48F2A),
        Category.HERITAGE to Color(0xFF1E4D4E)
    ).toMap()

    Card(
        shape = RoundedCornerShape(20.dp),
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
        border = BorderStroke(1.dp, MaterialTheme.colorScheme.outline.copy(alpha = 0.65f))
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(18.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(20.dp)
        ) {
            Box(
                modifier = Modifier.size(124.dp),
                contentAlignment = Alignment.Center
            ) {
                Canvas(modifier = Modifier.fillMaxSize()) {
                    val strokeWidth = 22.dp.toPx()
                    val diameter = size.minDimension - strokeWidth
                    val topLeft = Offset(strokeWidth / 2f, strokeWidth / 2f)
                    val arcSize = Size(diameter, diameter)
                    var startAngle = -90f
                    snapshot.categoryBreakdowns.forEach { bd ->
                        val sweep = (bd.percent / 100f) * 360f
                        drawArc(
                            color = categoryColors[bd.category] ?: Color.Gray,
                            startAngle = startAngle,
                            sweepAngle = sweep.coerceAtLeast(1f) - 2f,
                            useCenter = false,
                            topLeft = topLeft,
                            size = arcSize,
                            style = Stroke(width = strokeWidth, cap = StrokeCap.Butt)
                        )
                        startAngle += sweep
                    }
                }
                Column(horizontalAlignment = Alignment.CenterHorizontally) {
                    Text(
                        text = "${snapshot.totalEntries}",
                        style = MaterialTheme.typography.headlineSmall,
                        fontWeight = FontWeight.Bold,
                        color = MaterialTheme.colorScheme.onSurface
                    )
                    Text(
                        text = "Entries",
                        style = MaterialTheme.typography.labelSmall,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                }
            }

            Column(
                modifier = Modifier.weight(1f),
                verticalArrangement = Arrangement.spacedBy(10.dp)
            ) {
                snapshot.categoryBreakdowns.forEach { bd ->
                    val dotColor = categoryColors[bd.category] ?: Color.Gray
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Row(
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.spacedBy(8.dp)
                        ) {
                            Box(
                                modifier = Modifier
                                    .size(10.dp)
                                    .background(dotColor, CircleShape)
                            )
                            Text(
                                text = bd.category.pluralLabel,
                                style = MaterialTheme.typography.bodySmall,
                                color = MaterialTheme.colorScheme.onSurface
                            )
                        }
                        Text(
                            text = "${bd.count} (${bd.percent.toInt()}%)",
                            style = MaterialTheme.typography.labelMedium,
                            fontWeight = FontWeight.Bold,
                            color = MaterialTheme.colorScheme.onSurface
                        )
                    }
                }
            }
        }
    }
}

@Composable
private fun RegionalBarChartCard(snapshot: AdminStatsSnapshot) {
    Card(
        shape = RoundedCornerShape(20.dp),
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
        border = BorderStroke(1.dp, MaterialTheme.colorScheme.outline.copy(alpha = 0.65f))
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            snapshot.regionBreakdowns.forEach { bd ->
                Column(verticalArrangement = Arrangement.spacedBy(4.dp)) {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween
                    ) {
                        Text(
                            text = bd.region.label,
                            style = MaterialTheme.typography.bodySmall,
                            color = MaterialTheme.colorScheme.onSurface
                        )
                        Text(
                            text = "${bd.count} entries",
                            style = MaterialTheme.typography.labelSmall,
                            fontWeight = FontWeight.Bold,
                            color = Color(bd.region.accentHex)
                        )
                    }
                    Box(
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(10.dp)
                            .clip(RoundedCornerShape(50))
                            .background(MaterialTheme.colorScheme.surfaceVariant)
                    ) {
                        Box(
                            modifier = Modifier
                                .fillMaxWidth(bd.percentOfMax.coerceIn(0.05f, 1f))
                                .height(10.dp)
                                .clip(RoundedCornerShape(50))
                                .background(Color(bd.region.accentHex))
                        )
                    }
                }
            }
        }
    }
}

@Composable
private fun StatMiniTile(label: String, value: String, modifier: Modifier = Modifier) {
    Surface(
        modifier = modifier,
        shape = RoundedCornerShape(16.dp),
        color = MaterialTheme.colorScheme.surface,
        border = BorderStroke(1.dp, MaterialTheme.colorScheme.outline.copy(alpha = 0.6f))
    ) {
        Column(
            modifier = Modifier.padding(vertical = 12.dp, horizontal = 6.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Text(
                text = value,
                style = MaterialTheme.typography.titleMedium,
                fontWeight = FontWeight.Bold,
                color = MaterialTheme.colorScheme.primary
            )
            Text(
                text = label,
                style = MaterialTheme.typography.labelSmall,
                color = MaterialTheme.colorScheme.onSurfaceVariant,
                textAlign = TextAlign.Center,
                maxLines = 1,
                overflow = TextOverflow.Ellipsis
            )
        }
    }
}

@Composable
private fun AdminCatalogTab(
    snapshot: AdminStatsSnapshot,
    onOpenItem: (String) -> Unit
) {
    LazyColumn(
        modifier = Modifier.fillMaxSize(),
        contentPadding = PaddingValues(horizontal = 18.dp, vertical = 18.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        item {
            SectionHeader(
                title = "Categories (${snapshot.totalCategories})",
                subtitle = "Breakdown across the Symbola atlas"
            )
        }
        items(snapshot.categoryBreakdowns) { bd ->
            Card(
                shape = RoundedCornerShape(18.dp),
                colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
                border = BorderStroke(1.dp, MaterialTheme.colorScheme.outline.copy(alpha = 0.6f))
            ) {
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(14.dp),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.SpaceBetween
                ) {
                    Column {
                        Text(
                            text = bd.category.pluralLabel,
                            style = MaterialTheme.typography.titleMedium,
                            color = MaterialTheme.colorScheme.onSurface
                        )
                        Text(
                            text = "${bd.percent.toInt()}% of total heritage catalog",
                            style = MaterialTheme.typography.bodySmall,
                            color = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                    }
                    Surface(
                        shape = RoundedCornerShape(50),
                        color = MaterialTheme.colorScheme.primaryContainer
                    ) {
                        Text(
                            text = "${bd.count}",
                            style = MaterialTheme.typography.titleSmall,
                            color = MaterialTheme.colorScheme.onPrimaryContainer,
                            fontWeight = FontWeight.Bold,
                            modifier = Modifier.padding(horizontal = 14.dp, vertical = 6.dp)
                        )
                    }
                }
            }
        }

        item {
            Spacer(modifier = Modifier.height(6.dp))
            SectionHeader(
                title = "Cultural Symbols Index (${HeritageRepository.symbols.size})",
                subtitle = "Tap any symbol to inspect details"
            )
        }

        items(HeritageRepository.symbols, key = { it.id }) { symbol ->
            Card(
                modifier = Modifier
                    .fillMaxWidth()
                    .clickable { onOpenItem(symbol.id) },
                shape = RoundedCornerShape(16.dp),
                colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
                border = BorderStroke(1.dp, MaterialTheme.colorScheme.outline.copy(alpha = 0.55f))
            ) {
                Row(
                    modifier = Modifier.padding(10.dp),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(12.dp)
                ) {
                    HeritageArtworkMedallion(
                        item = symbol,
                        circular = true,
                        showOrnamentalRing = false,
                        modifier = Modifier.size(48.dp)
                    )
                    Column(modifier = Modifier.weight(1f)) {
                        Text(
                            text = symbol.title,
                            style = MaterialTheme.typography.titleSmall,
                            color = MaterialTheme.colorScheme.onSurface,
                            maxLines = 1,
                            overflow = TextOverflow.Ellipsis
                        )
                        Text(
                            text = "${symbol.origin} • ${symbol.eraLabel}",
                            style = MaterialTheme.typography.bodySmall,
                            color = MaterialTheme.colorScheme.onSurfaceVariant,
                            maxLines = 1,
                            overflow = TextOverflow.Ellipsis
                        )
                    }
                    Icon(
                        imageVector = Icons.Rounded.ChevronRight,
                        contentDescription = "Inspect",
                        tint = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                }
            }
        }
    }
}

@Composable
private fun AdminReportsTab(
    reports: List<AdminReport>,
    reviewedIds: Set<String>,
    resolvedIds: Set<String>,
    selectedFilter: ReportStatus?,
    onSelectFilter: (ReportStatus?) -> Unit,
    onMarkReviewed: (String) -> Unit,
    onResolve: (String) -> Unit,
    onReopen: (String) -> Unit,
    onOpenItem: (String) -> Unit,
    onOpenAddReport: () -> Unit,
    onExportReport: () -> Unit
) {
    val filteredReports = remember(reports, reviewedIds, resolvedIds, selectedFilter) {
        reports.filter { report ->
            val status = AdminAnalytics.resolveStatus(report.id, reviewedIds, resolvedIds)
            selectedFilter == null || status == selectedFilter
        }
    }

    LazyColumn(
        modifier = Modifier.fillMaxSize(),
        contentPadding = PaddingValues(horizontal = 18.dp, vertical = 18.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        item {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Column(modifier = Modifier.weight(1f)) {
                    Text(
                        text = "Reports & Audits",
                        style = MaterialTheme.typography.titleLarge,
                        color = MaterialTheme.colorScheme.onBackground
                    )
                    Text(
                        text = "Track content reviews & heritage accuracy",
                        style = MaterialTheme.typography.bodySmall,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                }
                Button(
                    onClick = onOpenAddReport,
                    shape = RoundedCornerShape(14.dp),
                    contentPadding = PaddingValues(horizontal = 12.dp, vertical = 8.dp)
                ) {
                    Icon(Icons.Rounded.Add, contentDescription = null, modifier = Modifier.size(16.dp))
                    Spacer(modifier = Modifier.width(4.dp))
                    Text("New")
                }
            }
        }

        item {
            LazyRow(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                item {
                    FilterChip(
                        selected = selectedFilter == null,
                        onClick = { onSelectFilter(null) },
                        label = { Text("All (${reports.size})") }
                    )
                }
                items(ReportStatus.entries) { status ->
                    val count = reports.count {
                        AdminAnalytics.resolveStatus(it.id, reviewedIds, resolvedIds) == status
                    }
                    FilterChip(
                        selected = selectedFilter == status,
                        onClick = { onSelectFilter(if (selectedFilter == status) null else status) },
                        label = { Text("${status.label} ($count)") }
                    )
                }
            }
        }

        items(filteredReports, key = { it.id }) { report ->
            val status = AdminAnalytics.resolveStatus(report.id, reviewedIds, resolvedIds)
            val statusColor = when (status) {
                ReportStatus.OPEN -> ErrorCrimson
                ReportStatus.REVIEWED -> Color(0xFFC48F2A)
                ReportStatus.RESOLVED -> SuccessGreen
            }
            Card(
                shape = RoundedCornerShape(18.dp),
                colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
                border = BorderStroke(1.dp, MaterialTheme.colorScheme.outline.copy(alpha = 0.65f))
            ) {
                Column(modifier = Modifier.padding(14.dp)) {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Surface(
                            shape = RoundedCornerShape(50),
                            color = statusColor.copy(alpha = 0.14f)
                        ) {
                            Text(
                                text = status.label.uppercase(),
                                style = MaterialTheme.typography.labelSmall,
                                color = statusColor,
                                fontWeight = FontWeight.Bold,
                                modifier = Modifier.padding(horizontal = 8.dp, vertical = 3.dp)
                            )
                        }
                        Text(
                            text = "${report.category} • ${report.severity}",
                            style = MaterialTheme.typography.labelSmall,
                            color = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                    }
                    Spacer(modifier = Modifier.height(8.dp))
                    Text(
                        text = report.title,
                        style = MaterialTheme.typography.titleMedium,
                        color = MaterialTheme.colorScheme.onSurface
                    )
                    Spacer(modifier = Modifier.height(4.dp))
                    Text(
                        text = report.details,
                        style = MaterialTheme.typography.bodySmall,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                    Spacer(modifier = Modifier.height(10.dp))
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Row(horizontalArrangement = Arrangement.spacedBy(6.dp)) {
                            if (status == ReportStatus.OPEN) {
                                TextButton(onClick = { onMarkReviewed(report.id) }) {
                                    Text("Mark Reviewed")
                                }
                                TextButton(onClick = { onResolve(report.id) }) {
                                    Text("Resolve", color = SuccessGreen, fontWeight = FontWeight.Bold)
                                }
                            } else if (status == ReportStatus.REVIEWED) {
                                TextButton(onClick = { onResolve(report.id) }) {
                                    Text("Resolve", color = SuccessGreen, fontWeight = FontWeight.Bold)
                                }
                                TextButton(onClick = { onReopen(report.id) }) {
                                    Text("Reopen")
                                }
                            } else {
                                TextButton(onClick = { onReopen(report.id) }) {
                                    Text("Reopen")
                                }
                            }
                        }
                        if (report.relatedItemId != null) {
                            TextButton(onClick = { onOpenItem(report.relatedItemId) }) {
                                Text("Inspect →")
                            }
                        }
                    }
                }
            }
        }

        item {
            OutlinedButton(
                onClick = onExportReport,
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(16.dp)
            ) {
                Icon(Icons.Rounded.Share, contentDescription = null, modifier = Modifier.size(18.dp))
                Spacer(modifier = Modifier.width(8.dp))
                Text("Export All Metrics & Reports")
            }
        }
    }
}

@Composable
private fun AdminUsersTab(
    uiState: SymbolaUiState,
    snapshot: AdminStatsSnapshot,
    onEditProfileClick: () -> Unit,
    onChangePasswordClick: () -> Unit,
    onSignOutAdmin: () -> Unit
) {
    val goldAccent = Color(0xFFE5B959)

    LazyColumn(
        modifier = Modifier.fillMaxSize(),
        contentPadding = PaddingValues(horizontal = 18.dp, vertical = 18.dp),
        verticalArrangement = Arrangement.spacedBy(14.dp)
    ) {
        item {
            Row(horizontalArrangement = Arrangement.spacedBy(10.dp)) {
                StatMiniTile("Registered Users", "${snapshot.totalUsers}", Modifier.weight(1f))
                StatMiniTile(
                    "User Session",
                    if (uiState.isSignedIn) "Active" else "Guest",
                    Modifier.weight(1f)
                )
                StatMiniTile("Admin Session", "Active", Modifier.weight(1f))
            }
        }

        item {
            SectionHeader(
                title = "Administrator Profile & Personal Info",
                subtitle = "Add or update your admin name, email, phone & bio"
            )
        }
        item {
            Card(
                shape = RoundedCornerShape(18.dp),
                colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
                border = BorderStroke(1.dp, goldAccent.copy(alpha = 0.45f))
            ) {
                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(16.dp),
                    verticalArrangement = Arrangement.spacedBy(10.dp)
                ) {
                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(12.dp)
                    ) {
                        Box(
                            modifier = Modifier
                                .size(48.dp)
                                .background(goldAccent.copy(alpha = 0.16f), CircleShape),
                            contentAlignment = Alignment.Center
                        ) {
                            Icon(
                                imageVector = Icons.Rounded.AdminPanelSettings,
                                contentDescription = null,
                                tint = MaterialTheme.colorScheme.primary
                            )
                        }
                        Column(modifier = Modifier.weight(1f)) {
                            Text(
                                text = uiState.adminName.ifBlank { "Administrator Profile" },
                                style = MaterialTheme.typography.titleMedium,
                                color = MaterialTheme.colorScheme.onSurface
                            )
                            Text(
                                text = uiState.adminRoleTitle.ifBlank { "Lead Heritage Administrator" },
                                style = MaterialTheme.typography.labelMedium,
                                color = MaterialTheme.colorScheme.primary,
                                fontWeight = FontWeight.SemiBold
                            )
                        }
                    }

                    Text(
                        text = "Email: ${uiState.adminEmail.ifBlank { "Not set" }}",
                        style = MaterialTheme.typography.bodySmall,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                    Text(
                        text = "Phone: ${uiState.adminPhone.ifBlank { "Not set" }}",
                        style = MaterialTheme.typography.bodySmall,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                    if (uiState.adminBio.isNotBlank()) {
                        Text(
                            text = uiState.adminBio,
                            style = MaterialTheme.typography.bodySmall,
                            color = MaterialTheme.colorScheme.onSurface
                        )
                    }

                    OutlinedButton(
                        onClick = onEditProfileClick,
                        modifier = Modifier.fillMaxWidth(),
                        shape = RoundedCornerShape(12.dp)
                    ) {
                        Text("Add / Edit Admin Profile")
                    }
                }
            }
        }

        item {
            SectionHeader(
                title = "Registered Explorer Profile",
                subtitle = "Non-sensitive account summary (hashes never displayed)"
            )
        }
        item {
            Card(
                shape = RoundedCornerShape(18.dp),
                colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
                border = BorderStroke(1.dp, MaterialTheme.colorScheme.outline.copy(alpha = 0.65f))
            ) {
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(16.dp),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(12.dp)
                ) {
                    Box(
                        modifier = Modifier
                            .size(48.dp)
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
                            text = uiState.userDisplayName.ifBlank { "No registered explorer yet" },
                            style = MaterialTheme.typography.titleMedium,
                            color = MaterialTheme.colorScheme.onSurface
                        )
                        Text(
                            text = uiState.userEmail.ifBlank { "Users registered on this device appear here." },
                            style = MaterialTheme.typography.bodySmall,
                            color = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                        if (uiState.userMobile.isNotBlank()) {
                            Text(
                                text = uiState.userMobile,
                                style = MaterialTheme.typography.bodySmall,
                                color = MaterialTheme.colorScheme.primary
                            )
                        }
                    }
                }
            }
        }

        item {
            SectionHeader(
                title = "Security Controls",
                subtitle = "Active administrator protections"
            )
        }
        item {
            Card(
                shape = RoundedCornerShape(18.dp),
                colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
                border = BorderStroke(1.dp, goldAccent.copy(alpha = 0.45f))
            ) {
                Column(
                    modifier = Modifier.padding(14.dp),
                    verticalArrangement = Arrangement.spacedBy(10.dp)
                ) {
                    SecurityCheckRow("No hardcoded plaintext admin password")
                    SecurityCheckRow("${AdminAuthManager.HASH_ITERATIONS}-iteration salted SHA-256 hashing")
                    SecurityCheckRow("Constant-time hash verification (MessageDigest.isEqual)")
                    SecurityCheckRow("Brute-force lockout (${AdminAuthManager.MAX_FAILED_ATTEMPTS} attempts → 30s cooldown)")
                    SecurityCheckRow("Isolated from regular user progress resets")
                }
            }
        }

        item {
            Button(
                onClick = onChangePasswordClick,
                modifier = Modifier
                    .fillMaxWidth()
                    .height(50.dp),
                shape = RoundedCornerShape(16.dp),
                colors = ButtonDefaults.buttonColors(
                    containerColor = Color(0xFF14110F),
                    contentColor = goldAccent
                )
            ) {
                Icon(Icons.Rounded.LockReset, contentDescription = null, modifier = Modifier.size(18.dp))
                Spacer(modifier = Modifier.width(8.dp))
                Text("Rotate Admin Password", fontWeight = FontWeight.Bold)
            }
        }

        item {
            OutlinedButton(
                onClick = onSignOutAdmin,
                modifier = Modifier
                    .fillMaxWidth()
                    .height(48.dp),
                shape = RoundedCornerShape(16.dp)
            ) {
                Icon(Icons.Rounded.AdminPanelSettings, contentDescription = null, modifier = Modifier.size(18.dp))
                Spacer(modifier = Modifier.width(8.dp))
                Text("End Admin Session")
            }
        }
    }
}

@Composable
private fun SecurityCheckRow(label: String) {
    Row(
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.spacedBy(10.dp)
    ) {
        Icon(
            imageVector = Icons.Rounded.Security,
            contentDescription = null,
            tint = SuccessGreen,
            modifier = Modifier.size(18.dp)
        )
        Text(
            text = label,
            style = MaterialTheme.typography.bodySmall,
            color = MaterialTheme.colorScheme.onSurface
        )
    }
}

@Composable
private fun AddAdminReportDialog(
    onDismiss: () -> Unit,
    onAdd: (title: String, category: String, details: String, severity: String) -> Unit
) {
    var title by remember { mutableStateOf("") }
    var category by remember { mutableStateOf("Content Review") }
    var details by remember { mutableStateOf("") }
    var severity by remember { mutableStateOf("Medium") }
    var errorMsg by remember { mutableStateOf<String?>(null) }

    AlertDialog(
        onDismissRequest = onDismiss,
        title = { Text("Create Admin Report") },
        text = {
            Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
                OutlinedTextField(
                    value = title,
                    onValueChange = { title = it; errorMsg = null },
                    label = { Text("Report Title") },
                    singleLine = true,
                    modifier = Modifier.fillMaxWidth()
                )
                OutlinedTextField(
                    value = category,
                    onValueChange = { category = it },
                    label = { Text("Category") },
                    singleLine = true,
                    modifier = Modifier.fillMaxWidth()
                )
                OutlinedTextField(
                    value = details,
                    onValueChange = { details = it; errorMsg = null },
                    label = { Text("Notes / Details") },
                    minLines = 2,
                    maxLines = 4,
                    modifier = Modifier.fillMaxWidth()
                )
                Row(horizontalArrangement = Arrangement.spacedBy(6.dp)) {
                    listOf("Low", "Medium", "High").forEach { level ->
                        FilterChip(
                            selected = severity == level,
                            onClick = { severity = level },
                            label = { Text(level) }
                        )
                    }
                }
                if (!errorMsg.isNullOrBlank()) {
                    Text(
                        text = errorMsg!!,
                        style = MaterialTheme.typography.bodySmall,
                        color = MaterialTheme.colorScheme.error
                    )
                }
            }
        },
        confirmButton = {
            Button(
                onClick = {
                    if (title.trim().length < 3) {
                        errorMsg = "Please enter a short report title."
                    } else if (details.trim().length < 5) {
                        errorMsg = "Please enter report details."
                    } else {
                        onAdd(title.trim(), category.trim().ifBlank { "Content Review" }, details.trim(), severity)
                    }
                }
            ) {
                Text("Add Report")
            }
        },
        dismissButton = {
            TextButton(onClick = onDismiss) { Text("Cancel") }
        }
    )
}

@Composable
private fun ChangeAdminPasswordDialog(
    onDismiss: () -> Unit,
    onSubmit: (currentPassword: String, newPassword: String, confirmPassword: String) -> String?
) {
    var currentPwd by remember { mutableStateOf("") }
    var newPwd by remember { mutableStateOf("") }
    var confirmPwd by remember { mutableStateOf("") }
    var showPasswords by remember { mutableStateOf(false) }
    var errorMsg by remember { mutableStateOf<String?>(null) }
    var success by remember { mutableStateOf(false) }

    AlertDialog(
        onDismissRequest = onDismiss,
        title = {
            Text(if (success) "Password Rotated" else "Change Admin Password")
        },
        text = {
            if (success) {
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(10.dp)
                ) {
                    Icon(Icons.Rounded.CheckCircle, contentDescription = null, tint = SuccessGreen)
                    Text("Your administrator password has been securely updated with a fresh random salt.")
                }
            } else {
                Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
                    val transform = if (showPasswords)
                        VisualTransformation.None else PasswordVisualTransformation()
                    OutlinedTextField(
                        value = currentPwd,
                        onValueChange = { currentPwd = it; errorMsg = null },
                        label = { Text("Current Password") },
                        singleLine = true,
                        visualTransformation = transform,
                        keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Password),
                        modifier = Modifier.fillMaxWidth()
                    )
                    OutlinedTextField(
                        value = newPwd,
                        onValueChange = { newPwd = it; errorMsg = null },
                        label = { Text("New Strong Password") },
                        singleLine = true,
                        visualTransformation = transform,
                        keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Password),
                        trailingIcon = {
                            IconButton(onClick = { showPasswords = !showPasswords }) {
                                Icon(
                                    imageVector = if (showPasswords)
                                        Icons.Rounded.VisibilityOff else Icons.Rounded.Visibility,
                                    contentDescription = if (showPasswords) "Hide passwords" else "Show passwords"
                                )
                            }
                        },
                        modifier = Modifier.fillMaxWidth()
                    )
                    OutlinedTextField(
                        value = confirmPwd,
                        onValueChange = { confirmPwd = it; errorMsg = null },
                        label = { Text("Confirm New Password") },
                        singleLine = true,
                        visualTransformation = transform,
                        keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Password),
                        modifier = Modifier.fillMaxWidth()
                    )
                    if (!errorMsg.isNullOrBlank()) {
                        Text(
                            text = errorMsg!!,
                            style = MaterialTheme.typography.bodySmall,
                            color = MaterialTheme.colorScheme.error
                        )
                    }
                }
            }
        },
        confirmButton = {
            if (success) {
                Button(onClick = onDismiss) { Text("Done") }
            } else {
                Button(
                    onClick = {
                        val strongErr = AdminAuthManager.validateStrongAdminPassword(newPwd)
                        val matchErr = AuthValidator.validateConfirmPassword(newPwd, confirmPwd)
                        when {
                            currentPwd.isEmpty() -> errorMsg = "Enter your current password."
                            strongErr != null -> errorMsg = strongErr
                            matchErr != null -> errorMsg = matchErr
                            else -> {
                                val err = onSubmit(currentPwd, newPwd, confirmPwd)
                                if (err == null) success = true else errorMsg = err
                            }
                        }
                    }
                ) {
                    Text("Update")
                }
            }
        },
        dismissButton = {
            if (!success) {
                TextButton(onClick = onDismiss) { Text("Cancel") }
            }
        }
    )
}

@Composable
private fun EditAdminProfileDialog(
    uiState: SymbolaUiState,
    onDismiss: () -> Unit,
    onSave: (name: String, email: String, phone: String, roleTitle: String, bio: String) -> String?
) {
    var name by remember { mutableStateOf(uiState.adminName) }
    var email by remember { mutableStateOf(uiState.adminEmail) }
    var phone by remember { mutableStateOf(uiState.adminPhone) }
    var roleTitle by remember { mutableStateOf(uiState.adminRoleTitle) }
    var bio by remember { mutableStateOf(uiState.adminBio) }
    var errorMsg by remember { mutableStateOf<String?>(null) }

    AlertDialog(
        onDismissRequest = onDismiss,
        title = {
            Text(
                text = "Edit Administrator Profile",
                style = MaterialTheme.typography.headlineSmall
            )
        },
        text = {
            Column(
                modifier = Modifier.verticalScroll(rememberScrollState()),
                verticalArrangement = Arrangement.spacedBy(10.dp)
            ) {
                OutlinedTextField(
                    value = name,
                    onValueChange = { name = it; errorMsg = null },
                    label = { Text("Full Name") },
                    singleLine = true,
                    shape = RoundedCornerShape(12.dp),
                    modifier = Modifier.fillMaxWidth()
                )
                OutlinedTextField(
                    value = email,
                    onValueChange = { email = it; errorMsg = null },
                    label = { Text("Admin Email") },
                    singleLine = true,
                    keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Email),
                    shape = RoundedCornerShape(12.dp),
                    modifier = Modifier.fillMaxWidth()
                )
                OutlinedTextField(
                    value = phone,
                    onValueChange = { phone = it; errorMsg = null },
                    label = { Text("Phone Number (optional)") },
                    singleLine = true,
                    keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Phone),
                    shape = RoundedCornerShape(12.dp),
                    modifier = Modifier.fillMaxWidth()
                )
                OutlinedTextField(
                    value = roleTitle,
                    onValueChange = { roleTitle = it; errorMsg = null },
                    label = { Text("Role / Title") },
                    singleLine = true,
                    shape = RoundedCornerShape(12.dp),
                    modifier = Modifier.fillMaxWidth()
                )
                OutlinedTextField(
                    value = bio,
                    onValueChange = { bio = it; errorMsg = null },
                    label = { Text("Personal Bio / Notes") },
                    minLines = 2,
                    maxLines = 4,
                    shape = RoundedCornerShape(12.dp),
                    modifier = Modifier.fillMaxWidth()
                )
                if (!errorMsg.isNullOrBlank()) {
                    Text(
                        text = errorMsg!!,
                        style = MaterialTheme.typography.bodySmall,
                        color = MaterialTheme.colorScheme.error
                    )
                }
            }
        },
        confirmButton = {
            Button(
                onClick = {
                    val err = onSave(name, email, phone, roleTitle, bio)
                    if (err == null) onDismiss() else errorMsg = err
                }
            ) {
                Text("Save Profile")
            }
        },
        dismissButton = {
            TextButton(onClick = onDismiss) { Text("Cancel") }
        }
    )
}
