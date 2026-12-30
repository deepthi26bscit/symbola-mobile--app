package com.symbola.heritage.data.repository

import com.symbola.heritage.data.model.AdminReport
import com.symbola.heritage.data.model.Category
import com.symbola.heritage.data.model.Region
import com.symbola.heritage.data.model.ReportStatus

data class CategoryBreakdown(
    val category: Category,
    val count: Int,
    val percent: Float
)

data class RegionBreakdown(
    val region: Region,
    val count: Int,
    val percentOfMax: Float
)

data class AdminStatsSnapshot(
    val totalUsers: Int,
    val totalEntries: Int,
    val totalSymbols: Int,
    val totalTraditions: Int,
    val totalLivingHeritage: Int,
    val totalCategories: Int,
    val totalRegions: Int,
    val unescoCount: Int,
    val quizQuestionsCount: Int,
    val timelineCount: Int,
    val badgesCount: Int,
    val openReports: Int,
    val reviewedReports: Int,
    val resolvedReports: Int,
    val exploredPercent: Int,
    val categoryBreakdowns: List<CategoryBreakdown>,
    val regionBreakdowns: List<RegionBreakdown>
)

object AdminAnalytics {

    val defaultReports: List<AdminReport> = listOf(
        AdminReport(
            id = "rep_kente_unesco",
            title = "Kente UNESCO Recognition Check",
            category = "Heritage Accuracy",
            details = "Verify 2024 UNESCO Intangible Cultural Heritage badge wording and year on Kente Royal Weave.",
            createdLabel = "Editorial Review",
            relatedItemId = "kente",
            severity = "Low"
        ),
        AdminReport(
            id = "rep_dreamcatcher_note",
            title = "Ojibwe Attribution Review",
            category = "Cultural Respect",
            details = "Confirm the respectful heritage note clearly credits the Ojibwe (Anishinaabe) nation on Dreamcatcher.",
            createdLabel = "Cultural Audit",
            relatedItemId = "dreamcatcher",
            severity = "High"
        ),
        AdminReport(
            id = "rep_nazar_audio",
            title = "Pronunciation Audio Verification",
            category = "Accessibility",
            details = "Verify offline TextToSpeech pacing for native names on Evil Eye (Nazar) and Georgian Polyphony.",
            createdLabel = "QA Report",
            relatedItemId = "nazar",
            severity = "Medium"
        ),
        AdminReport(
            id = "rep_timeline_sync",
            title = "Timeline Era Consistency Check",
            category = "Data Integrity",
            details = "Cross-check sortYear chronology across all 14 World Timeline milestones from 3000 BCE to today.",
            createdLabel = "System Audit",
            relatedItemId = "ankh",
            severity = "Low"
        )
    )

    fun resolveStatus(
        reportId: String,
        reviewedIds: Set<String>,
        resolvedIds: Set<String>
    ): ReportStatus = when {
        reportId in resolvedIds -> ReportStatus.RESOLVED
        reportId in reviewedIds -> ReportStatus.REVIEWED
        else -> ReportStatus.OPEN
    }

    fun computeSnapshot(
        registeredUserCount: Int,
        exploredCount: Int,
        allReports: List<AdminReport>,
        reviewedReportIds: Set<String>,
        resolvedReportIds: Set<String>
    ): AdminStatsSnapshot {
        val total = HeritageRepository.allItems.size.coerceAtLeast(1)
        val categories = Category.entries.map { cat ->
            val count = HeritageRepository.getCountByCategory(cat)
            CategoryBreakdown(
                category = cat,
                count = count,
                percent = (count.toFloat() / total.toFloat()) * 100f
            )
        }
        val rawRegions = Region.entries.map { reg ->
            reg to HeritageRepository.getCountByRegion(reg)
        }
        val maxRegionCount = (rawRegions.maxOfOrNull { it.second } ?: 1).coerceAtLeast(1)
        val regions = rawRegions.map { (reg, count) ->
            RegionBreakdown(
                region = reg,
                count = count,
                percentOfMax = count.toFloat() / maxRegionCount.toFloat()
            )
        }

        var openCount = 0
        var reviewedCount = 0
        var resolvedCount = 0
        allReports.forEach { report ->
            when (resolveStatus(report.id, reviewedReportIds, resolvedReportIds)) {
                ReportStatus.OPEN -> openCount++
                ReportStatus.REVIEWED -> reviewedCount++
                ReportStatus.RESOLVED -> resolvedCount++
            }
        }

        val exploredPct = ((exploredCount.coerceAtMost(HeritageRepository.allItems.size) * 100f) / total).toInt()

        return AdminStatsSnapshot(
            totalUsers = registeredUserCount,
            totalEntries = HeritageRepository.allItems.size,
            totalSymbols = HeritageRepository.symbols.size,
            totalTraditions = HeritageRepository.traditions.size,
            totalLivingHeritage = HeritageRepository.livingHeritage.size,
            totalCategories = Category.entries.size,
            totalRegions = Region.entries.size,
            unescoCount = HeritageRepository.allItems.count { it.unescoOrStatus != null },
            quizQuestionsCount = HeritageRepository.allQuizQuestions.size,
            timelineCount = HeritageRepository.timeline.size,
            badgesCount = HeritageRepository.badges.size,
            openReports = openCount,
            reviewedReports = reviewedCount,
            resolvedReports = resolvedCount,
            exploredPercent = exploredPct,
            categoryBreakdowns = categories,
            regionBreakdowns = regions
        )
    }

    fun formatShareableSummary(
        snapshot: AdminStatsSnapshot,
        bookmarkedCount: Int,
        quizzesCompleted: Int,
        bestQuizPercent: Int,
        adminEmail: String
    ): String = buildString {
        appendLine("SYMBOLA – ADMINISTRATOR SUMMARY REPORT")
        appendLine("Prepared for: ${adminEmail.ifBlank { "Administrator" }}")
        appendLine("--------------------------------------")
        appendLine("Total Registered Users: ${snapshot.totalUsers}")
        appendLine("Total Cultural Entries: ${snapshot.totalEntries}")
        appendLine("  • Cultural Symbols: ${snapshot.totalSymbols}")
        appendLine("  • World Traditions: ${snapshot.totalTraditions}")
        appendLine("  • Living Heritage: ${snapshot.totalLivingHeritage}")
        appendLine("Categories: ${snapshot.totalCategories} | Regions: ${snapshot.totalRegions}")
        appendLine("UNESCO Recognized: ${snapshot.unescoCount}")
        appendLine("")
        appendLine("Reports Overview:")
        appendLine("  • Open: ${snapshot.openReports}")
        appendLine("  • Reviewed: ${snapshot.reviewedReports}")
        appendLine("  • Resolved: ${snapshot.resolvedReports}")
        appendLine("")
        appendLine("Application Statistics (Local Device):")
        appendLine("  • Catalog Explored: ${snapshot.exploredPercent}%")
        appendLine("  • Saved Bookmarks: $bookmarkedCount")
        appendLine("  • Quizzes Completed: $quizzesCompleted (Best: $bestQuizPercent%)")
        appendLine("  • Quiz Questions: ${snapshot.quizQuestionsCount} | Timeline: ${snapshot.timelineCount}")
    }
}
