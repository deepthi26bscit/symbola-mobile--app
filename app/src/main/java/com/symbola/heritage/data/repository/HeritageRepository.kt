package com.symbola.heritage.data.repository

import com.symbola.heritage.data.model.AchievementBadge
import com.symbola.heritage.data.model.Category
import com.symbola.heritage.data.model.HeritageItem
import com.symbola.heritage.data.model.QuizMode
import com.symbola.heritage.data.model.QuizQuestion
import com.symbola.heritage.data.model.Region
import com.symbola.heritage.data.model.SortOrder
import com.symbola.heritage.data.model.TimelineMilestone
import java.util.Calendar

object HeritageRepository {

    val allItems: List<HeritageItem> = symbolItems + traditionItems + heritageItems

    val symbols: List<HeritageItem> = symbolItems
    val traditions: List<HeritageItem> = traditionItems
    val livingHeritage: List<HeritageItem> = heritageItems

    val timeline: List<TimelineMilestone> = timelineMilestones
    val allQuizQuestions: List<QuizQuestion> = quizQuestions
    val badges: List<AchievementBadge> = achievementBadges

    private val itemByIdMap: Map<String, HeritageItem> = allItems.associateBy { it.id }

    fun getItemById(id: String): HeritageItem? = itemByIdMap[id]

    fun getRelatedItems(item: HeritageItem): List<HeritageItem> =
        item.relatedIds.mapNotNull { itemByIdMap[it] }

    fun getSymbolOfTheDay(calendar: Calendar = Calendar.getInstance()): HeritageItem {
        val dayOfYear = calendar.get(Calendar.DAY_OF_YEAR)
        val index = (dayOfYear - 1).coerceAtLeast(0) % symbols.size
        return symbols[index]
    }

    fun getCountByRegion(region: Region): Int = allItems.count { it.region == region }

    fun getCountByCategory(category: Category): Int = allItems.count { it.category == category }

    fun filterItems(
        query: String,
        category: Category?,
        region: Region?,
        sortOrder: SortOrder
    ): List<HeritageItem> {
        val trimmed = query.trim().lowercase()
        val filtered = allItems.filter { item ->
            val matchesCategory = category == null || item.category == category
            val matchesRegion = region == null || item.region == region
            val matchesQuery = trimmed.isEmpty() ||
                item.title.lowercase().contains(trimmed) ||
                item.nativeOrAltName.lowercase().contains(trimmed) ||
                item.origin.lowercase().contains(trimmed) ||
                item.shortTagline.lowercase().contains(trimmed) ||
                item.coreMeaning.lowercase().contains(trimmed) ||
                item.tags.any { it.lowercase().contains(trimmed) }
            matchesCategory && matchesRegion && matchesQuery
        }

        return when (sortOrder) {
            SortOrder.ALPHABETICAL -> filtered.sortedBy { it.title }
            SortOrder.REGION -> filtered.sortedWith(compareBy({ it.region.label }, { it.title }))
            SortOrder.OLDEST -> filtered.sortedWith(compareBy({ it.sortYear }, { it.title }))
        }
    }

    fun buildQuizSession(mode: QuizMode, size: Int = 8): List<QuizQuestion> {
        val pool = if (mode == QuizMode.ALL) {
            allQuizQuestions
        } else {
            allQuizQuestions.filter { it.mode == mode }.ifEmpty { allQuizQuestions }
        }
        return pool.shuffled().take(size.coerceAtMost(pool.size))
    }

    fun computeUnlockedBadges(
        exploredIds: Set<String>,
        bookmarkedIds: Set<String>,
        quizzesCompleted: Int,
        bestQuizPercent: Int
    ): Set<String> {
        val unlocked = mutableSetOf<String>()
        if (exploredIds.isNotEmpty()) unlocked.add("first_discovery")
        val exploredRegions = exploredIds.mapNotNull { getItemById(it)?.region }.toSet()
        if (exploredRegions.size >= Region.entries.size) unlocked.add("curious_traveler")
        if (bookmarkedIds.size >= 5) unlocked.add("collector")
        if (exploredIds.size >= 12) unlocked.add("scholar")
        if (quizzesCompleted >= 1) unlocked.add("quiz_novice")
        if (bestQuizPercent >= 80) unlocked.add("quiz_master")
        return unlocked
    }
}
