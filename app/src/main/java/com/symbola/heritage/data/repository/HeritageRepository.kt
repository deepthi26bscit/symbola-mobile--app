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

    val allItems: List<HeritageItem> =
        symbolItems + encyclopediaExtraSymbols + tamilNaduHeritageItems + indianCultureItems + traditionItems + heritageItems

    val symbols: List<HeritageItem> =
        symbolItems + encyclopediaExtraSymbols +
            tamilNaduHeritageItems.filter { it.category == Category.SYMBOL } +
            indianCultureItems.filter { it.category == Category.SYMBOL }
    val traditions: List<HeritageItem> =
        traditionItems +
            tamilNaduHeritageItems.filter { it.category == Category.TRADITION } +
            indianCultureItems.filter { it.category == Category.TRADITION }
    val livingHeritage: List<HeritageItem> =
        heritageItems +
            tamilNaduHeritageItems.filter { it.category == Category.HERITAGE } +
            indianCultureItems.filter { it.category == Category.HERITAGE }

    enum class IndianCultureCategory(val label: String, val subtitle: String, val accentHex: Long) {
        ALL("All Culture", "Complete Indian cultural heritage showcase", 0xFFD97222),
        NATIONAL_SYMBOLS("National Symbols", "Lotus, peacock, tiger, banyan & chakra", 0xFF183068),
        CLOTHING("Clothing", "Kanjeevaram, Banarasi silk, kurta & sherwani", 0xFF8C2032),
        FOOD("Food & Cuisine", "Balanced thalis, regional feasts & masala chai", 0xFF3E7D44),
        MUSIC("Music", "Sitar ragas & expressive tabla rhythms", 0xFF8C4A26),
        DANCE("Dance", "Bharatanatyam, Kathak & Kathakali drama", 0xFF9C2C46),
        FESTIVALS("Festivals", "Diwali, Holi, Pongal, Onam & Navratri Garba", 0xFFC2306E)
    }

    private val inNationalSymbolsIds = setOf("lotus", "peacock_mayura", "ashoka_chakra", "bengal_tiger", "banyan_tree")
    private val inClothingIds = setOf("kancheevaram", "banarasi_silk", "kurta_sherwani", "block_printing")
    private val inFoodIds = setOf("masala_thali", "masala_chai", "onam_sadya", "pongal")
    private val inMusicIds = setOf("sitar_raga", "tabla_rhythm")
    private val inDanceIds = setOf("bharatanatyam_mudra", "kathak_dance", "kathakali_mask", "navratri_garba")
    private val inFestivalsIds = setOf("diwali", "holi", "pongal", "chithirai", "onam_sadya", "navratri_garba")

    fun getIndianCultureItems(cat: IndianCultureCategory = IndianCultureCategory.ALL): List<HeritageItem> {
        val ids = when (cat) {
            IndianCultureCategory.ALL -> inNationalSymbolsIds + inClothingIds + inFoodIds + inMusicIds + inDanceIds + inFestivalsIds
            IndianCultureCategory.NATIONAL_SYMBOLS -> inNationalSymbolsIds
            IndianCultureCategory.CLOTHING -> inClothingIds
            IndianCultureCategory.FOOD -> inFoodIds
            IndianCultureCategory.MUSIC -> inMusicIds
            IndianCultureCategory.DANCE -> inDanceIds
            IndianCultureCategory.FESTIVALS -> inFestivalsIds
        }
        return ids.mapNotNull { itemByIdMap[it] }
    }

    enum class TamilNaduPillar(val label: String, val subtitle: String, val accentHex: Long) {
        ALL("All Heritage", "Complete Tamil Nadu heritage collection", 0xFF8C2032),
        TEMPLES("Temples", "Chola & Pandya living stone sanctuaries", 0xFF9C784E),
        FESTIVALS("Festivals", "Harvest thanksgiving & chariot processions", 0xFFD9821E),
        ARTS("Traditional Arts", "Silk weaving, gold-leaf painting & dance", 0xFF8E2434),
        ARCHITECTURE("Architecture", "Coastal Pallava shrines & Chettinad homes", 0xFF1D4E6E),
        SYMBOLS("Symbols", "Lamps, Kolams, Yazhi, swans & manuscripts", 0xFFC48F2A)
    }

    private val tnTemplesIds = setOf("brihadeeswarar", "meenakshi_temple")
    private val tnFestivalsIds = setOf("pongal", "chithirai")
    private val tnArtsIds = setOf("tanjore_paint", "kancheevaram", "bharatanatyam_mudra")
    private val tnArchitectureIds = setOf("mahabalipuram", "chettinad", "yazhi")
    private val tnSymbolsIds = setOf("vilakku", "yazhi", "annapakshi", "kolam_star", "bharatanatyam_mudra", "thirukkural_palm", "peacock_mayura")

    fun getTamilNaduItems(pillar: TamilNaduPillar = TamilNaduPillar.ALL): List<HeritageItem> {
        val ids = when (pillar) {
            TamilNaduPillar.ALL -> tnTemplesIds + tnFestivalsIds + tnArtsIds + tnArchitectureIds + tnSymbolsIds
            TamilNaduPillar.TEMPLES -> tnTemplesIds
            TamilNaduPillar.FESTIVALS -> tnFestivalsIds
            TamilNaduPillar.ARTS -> tnArtsIds
            TamilNaduPillar.ARCHITECTURE -> tnArchitectureIds
            TamilNaduPillar.SYMBOLS -> tnSymbolsIds
        }
        return ids.mapNotNull { itemByIdMap[it] }
    }

    val timeline: List<TimelineMilestone> = timelineMilestones
    val allQuizQuestions: List<QuizQuestion> = quizQuestions
    val badges: List<AchievementBadge> = achievementBadges

    private val itemByIdMap: Map<String, HeritageItem> = allItems.associateBy { it.id }

    fun getItemById(id: String): HeritageItem? = itemByIdMap[id]

    fun getRelatedItems(item: HeritageItem): List<HeritageItem> =
        item.relatedIds.mapNotNull { itemByIdMap[it] }

    fun getAdjacentItems(item: HeritageItem): Pair<HeritageItem?, HeritageItem?> {
        val list = when (item.category) {
            Category.SYMBOL -> symbols
            Category.TRADITION -> traditions
            Category.HERITAGE -> livingHeritage
        }.sortedBy { it.title }
        val index = list.indexOfFirst { it.id == item.id }
        if (index == -1 || list.size <= 1) return null to null
        val prev = list[(index - 1 + list.size) % list.size]
        val next = list[(index + 1) % list.size]
        return prev to next
    }

    data class CulturalProverb(
        val quote: String,
        val origin: String,
        val relatedItemId: String
    )

    data class PopularTopicCategory(
        val id: String,
        val title: String,
        val subtitle: String,
        val count: Int,
        val accentHex: Long,
        val filterCategory: Category? = null,
        val searchQuery: String = ""
    )

    enum class EncyclopediaCollection(val label: String, val description: String, val accentHex: Long) {
        ALL("All", "Complete global cultural symbols encyclopedia", 0xFF9E3E2A),
        TAMIL("Tamil", "Sangam, Dravidian & Tamil Nadu icons", 0xFFB86B22),
        INDIAN("Indian", "Sacred lotus, dharmic & pan-Indian emblems", 0xFF8E2434),
        ASIAN("Asian", "East, South & Southeast Asian heritage symbols", 0xFF214A7A),
        AFRICAN("African", "Egyptian, Akan Adinkra & continental icons", 0xFFC48F2A),
        EUROPEAN("European", "Celtic, Nordic & Mediterranean emblems", 0xFF2D5A43),
        WORLD("Other World", "Middle East, Americas & Pacific wayfinding", 0xFF1E4D4E)
    }

    private val tamilSymbolIds = setOf("vilakku", "yazhi", "annapakshi", "bharatanatyam_mudra", "thirukkural_palm", "kolam_star", "peacock_mayura")
    private val indianSymbolIds = setOf("lotus", "kolam_star", "mandala", "endless_knot", "peacock_mayura", "ashoka_chakra", "bengal_tiger", "banyan_tree", "vilakku", "yazhi", "annapakshi", "bharatanatyam_mudra", "thirukkural_palm")

    fun getSymbolsForCollection(
        collection: EncyclopediaCollection,
        query: String = "",
        sortOrder: SortOrder = SortOrder.ALPHABETICAL
    ): List<HeritageItem> {
        val base = when (collection) {
            EncyclopediaCollection.ALL -> symbols
            EncyclopediaCollection.TAMIL -> symbols.filter { it.id in tamilSymbolIds }
            EncyclopediaCollection.INDIAN -> symbols.filter { it.id in indianSymbolIds }
            EncyclopediaCollection.ASIAN -> symbols.filter { it.region == Region.ASIA }
            EncyclopediaCollection.AFRICAN -> symbols.filter { it.region == Region.AFRICA }
            EncyclopediaCollection.EUROPEAN -> symbols.filter { it.region == Region.EUROPE }
            EncyclopediaCollection.WORLD -> symbols.filter {
                it.region == Region.AMERICAS || it.region == Region.MIDDLE_EAST || it.region == Region.OCEANIA
            }
        }
        val trimmed = query.trim().lowercase()
        val filtered = if (trimmed.isEmpty()) base else base.filter { item ->
            item.title.lowercase().contains(trimmed) ||
                item.nativeOrAltName.lowercase().contains(trimmed) ||
                item.origin.lowercase().contains(trimmed) ||
                item.shortTagline.lowercase().contains(trimmed) ||
                item.tags.any { it.lowercase().contains(trimmed) }
        }
        return when (sortOrder) {
            SortOrder.ALPHABETICAL -> filtered.sortedBy { it.title }
            SortOrder.REGION -> filtered.sortedWith(compareBy({ it.region.label }, { it.title }))
            SortOrder.OLDEST -> filtered.sortedWith(compareBy({ it.sortYear }, { it.title }))
        }
    }

    fun getFeaturedSymbols(limit: Int = 6): List<HeritageItem> {
        val preferredIds = listOf("lotus", "ankh", "sankofa", "torii", "mandala", "kintsugi", "koru", "nazar")
        val curated = preferredIds.mapNotNull { itemByIdMap[it] }
        return (curated + symbols.filterNot { it.id in preferredIds }).take(limit)
    }

    fun getPopularTopicCategories(): List<PopularTopicCategory> = listOf(
        PopularTopicCategory(
            id = "cat_symbols",
            title = "Sacred Symbols",
            subtitle = "Meanings & emblems",
            count = getCountByCategory(Category.SYMBOL),
            accentHex = 0xFF9E3E2A,
            filterCategory = Category.SYMBOL
        ),
        PopularTopicCategory(
            id = "cat_traditions",
            title = "World Traditions",
            subtitle = "Festivals & rituals",
            count = getCountByCategory(Category.TRADITION),
            accentHex = 0xFFC48F2A,
            filterCategory = Category.TRADITION
        ),
        PopularTopicCategory(
            id = "cat_heritage",
            title = "Living Heritage",
            subtitle = "Crafts & wonders",
            count = getCountByCategory(Category.HERITAGE),
            accentHex = 0xFF1E4D4E,
            filterCategory = Category.HERITAGE
        ),
        PopularTopicCategory(
            id = "topic_protection",
            title = "Protection",
            subtitle = "Talismans & guards",
            count = filterItems("protection", null, null, SortOrder.ALPHABETICAL).size,
            accentHex = 0xFF1A4F8B,
            searchQuery = "protection"
        ),
        PopularTopicCategory(
            id = "topic_crafts",
            title = "Textiles & Craft",
            subtitle = "Weaving & ceramics",
            count = filterItems("craft", null, null, SortOrder.ALPHABETICAL).size,
            accentHex = 0xFF6B3E52,
            searchQuery = "craft"
        ),
        PopularTopicCategory(
            id = "topic_festivals",
            title = "Festivals",
            subtitle = "Seasonal gatherings",
            count = filterItems("festival", null, null, SortOrder.ALPHABETICAL).size,
            accentHex = 0xFFB86B22,
            searchQuery = "festival"
        )
    )

    val proverbs: List<CulturalProverb> = listOf(
        CulturalProverb(
            quote = "It is not wrong to go back for that which you have forgotten.",
            origin = "Akan Proverb • Ghana",
            relatedItemId = "sankofa"
        ),
        CulturalProverb(
            quote = "Fall down seven times, stand up eight.",
            origin = "Japanese Proverb • Nanakorobi Yaoki",
            relatedItemId = "daruma"
        ),
        CulturalProverb(
            quote = "When an old griot dies, a library burns down.",
            origin = "West African Oral Heritage",
            relatedItemId = "griot"
        ),
        CulturalProverb(
            quote = "Treasure every meeting, for it can never recur.",
            origin = "Japanese Tea Saying • Ichigo Ichie",
            relatedItemId = "tea_ceremony"
        ),
        CulturalProverb(
            quote = "Harmony among people, nature, and the sacred sustains the harvest.",
            origin = "Balinese Philosophy • Tri Hita Karana",
            relatedItemId = "subak"
        )
    )

    fun getRandomComparisonPair(): Pair<HeritageItem, HeritageItem> {
        val pool = allItems.shuffled()
        val first = pool.first()
        val second = pool.firstOrNull { it.id != first.id && it.region != first.region }
            ?: pool.first { it.id != first.id }
        return first to second
    }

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
