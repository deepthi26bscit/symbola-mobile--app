package com.symbola.heritage

import com.symbola.heritage.data.model.ReportStatus
import com.symbola.heritage.data.repository.AdminAnalytics
import com.symbola.heritage.data.repository.HeritageRepository
import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Test

class AdminAnalyticsTest {

    @Test
    fun snapshotCountsMatchRepositoryCatalog() {
        val snapshot = AdminAnalytics.computeSnapshot(
            registeredUserCount = 3,
            exploredCount = 23,
            allReports = AdminAnalytics.defaultReports,
            reviewedReportIds = setOf("rep_kente_unesco"),
            resolvedReportIds = setOf("rep_timeline_sync")
        )

        assertEquals(3, snapshot.totalUsers)
        assertEquals(HeritageRepository.allItems.size, snapshot.totalEntries)
        assertEquals(HeritageRepository.symbols.size, snapshot.totalSymbols)
        assertEquals(HeritageRepository.traditions.size, snapshot.totalTraditions)
        assertEquals(HeritageRepository.livingHeritage.size, snapshot.totalLivingHeritage)
        assertEquals(3, snapshot.totalCategories)
        assertEquals(6, snapshot.totalRegions)

        assertEquals(2, snapshot.openReports)
        assertEquals(1, snapshot.reviewedReports)
        assertEquals(1, snapshot.resolvedReports)

        val expectedExploredPercent = ((23 * 100f) / HeritageRepository.allItems.size).toInt()
        assertEquals(expectedExploredPercent, snapshot.exploredPercent)

        val categorySum = snapshot.categoryBreakdowns.sumOf { it.count }
        assertEquals(HeritageRepository.allItems.size, categorySum)

        val regionSum = snapshot.regionBreakdowns.sumOf { it.count }
        assertEquals(HeritageRepository.allItems.size, regionSum)
    }

    @Test
    fun resolveStatusPrioritizesResolvedOverReviewed() {
        assertEquals(
            ReportStatus.RESOLVED,
            AdminAnalytics.resolveStatus("r1", setOf("r1"), setOf("r1"))
        )
        assertEquals(
            ReportStatus.REVIEWED,
            AdminAnalytics.resolveStatus("r1", setOf("r1"), emptySet())
        )
        assertEquals(
            ReportStatus.OPEN,
            AdminAnalytics.resolveStatus("r1", emptySet(), emptySet())
        )
    }

    @Test
    fun exportSummaryContainsKeyMetrics() {
        val snapshot = AdminAnalytics.computeSnapshot(
            registeredUserCount = 2,
            exploredCount = 10,
            allReports = AdminAnalytics.defaultReports,
            reviewedReportIds = emptySet(),
            resolvedReportIds = emptySet()
        )
        val summary = AdminAnalytics.formatShareableSummary(
            snapshot = snapshot,
            bookmarkedCount = 5,
            quizzesCompleted = 3,
            bestQuizPercent = 88,
            adminEmail = "admin@symbola.org"
        )
        assertTrue(summary.contains("Total Registered Users: 2"))
        assertTrue(summary.contains("Cultural Symbols: ${HeritageRepository.symbols.size}"))
        assertTrue(summary.contains("Categories: 3"))
        assertTrue(summary.contains("Open: 4"))
        assertTrue(summary.contains("admin@symbola.org"))
    }
}
