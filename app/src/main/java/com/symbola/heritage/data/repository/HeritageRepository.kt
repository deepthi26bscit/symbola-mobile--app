package com.symbola.heritage.data.repository

import com.symbola.heritage.data.model.AchievementBadge
import com.symbola.heritage.data.model.Category
import com.symbola.heritage.data.model.CulturalNotification
import com.symbola.heritage.data.model.HeritageItem
import com.symbola.heritage.data.model.QuizMode
import com.symbola.heritage.data.model.QuizQuestion
import com.symbola.heritage.data.model.Region
import com.symbola.heritage.data.model.SortOrder
import com.symbola.heritage.data.model.TimelineMilestone
import java.util.Calendar

object HeritageRepository {

    val allItems: List<HeritageItem> =
        symbolItems + encyclopediaExtraSymbols + tamilNaduHeritageItems + indianCultureItems + globalCountryExtraItems + traditionItems + heritageItems

    val symbols: List<HeritageItem> =
        symbolItems + encyclopediaExtraSymbols +
            tamilNaduHeritageItems.filter { it.category == Category.SYMBOL } +
            indianCultureItems.filter { it.category == Category.SYMBOL } +
            globalCountryExtraItems.filter { it.category == Category.SYMBOL }
    val traditions: List<HeritageItem> =
        traditionItems +
            tamilNaduHeritageItems.filter { it.category == Category.TRADITION } +
            indianCultureItems.filter { it.category == Category.TRADITION } +
            globalCountryExtraItems.filter { it.category == Category.TRADITION }
    val livingHeritage: List<HeritageItem> =
        heritageItems +
            tamilNaduHeritageItems.filter { it.category == Category.HERITAGE } +
            indianCultureItems.filter { it.category == Category.HERITAGE } +
            globalCountryExtraItems.filter { it.category == Category.HERITAGE }

    data class CountryCulture(
        val id: String,
        val countryName: String,
        val code: String,
        val greeting: String,
        val region: Region,
        val summary: String,
        val heroItemId: String,
        val accentHex: Long,
        val itemIds: List<String>
    )

    val worldCountries: List<CountryCulture> = listOf(
        CountryCulture(
            id = "india",
            countryName = "India",
            code = "IN",
            greeting = "Namaste / Vanakkam",
            region = Region.ASIA,
            summary = "Sacred lotus, Tamil temples, silk weaving, classical ragas, balanced cuisine & radiant festivals.",
            heroItemId = "lotus",
            accentHex = 0xFFD97222,
            itemIds = listOf("lotus", "ashoka_chakra", "bengal_tiger", "banyan_tree", "peacock_mayura", "vilakku", "brihadeeswarar", "meenakshi_temple", "pongal", "diwali", "holi", "onam_sadya", "navratri_garba", "kancheevaram", "banarasi_silk", "masala_thali", "sitar_raga", "tabla_rhythm", "kathakali_mask")
        ),
        CountryCulture(
            id = "japan",
            countryName = "Japan",
            code = "JP",
            greeting = "Konnichiwa (こんにちは)",
            region = Region.ASIA,
            summary = "Mindful simplicity expressed through Torii thresholds, Kintsugi gold, tea ceremony & sakura seasons.",
            heroItemId = "torii",
            accentHex = 0xFFC0392B,
            itemIds = listOf("torii", "kintsugi", "enso", "daruma", "origami_crane", "hanami", "obon", "tea_ceremony", "kyoto_machiya")
        ),
        CountryCulture(
            id = "china",
            countryName = "China",
            code = "CN",
            greeting = "Nǐ hǎo (你好)",
            region = Region.ASIA,
            summary = "Dynamic harmony in Yin & Yang, benevolent cloud dragons, mooncakes & Spring Festival lanterns.",
            heroItemId = "yin_yang",
            accentHex = 0xFFB82A25,
            itemIds = listOf("yin_yang", "dragon_east_asia", "lunar_new_year", "mid_autumn")
        ),
        CountryCulture(
            id = "korea",
            countryName = "South Korea",
            code = "KR",
            greeting = "Annyeonghaseyo (안녕하세요)",
            region = Region.ASIA,
            summary = "Sweeping Hanbok elegance, Obangsaek cosmic hues & joyful Seollal / Chuseok reunions.",
            heroItemId = "hanbok_korea",
            accentHex = 0xFFD25B74,
            itemIds = listOf("hanbok_korea", "lunar_new_year", "mid_autumn")
        ),
        CountryCulture(
            id = "thailand",
            countryName = "Thailand",
            code = "TH",
            greeting = "Sawasdee (สวัสดี)",
            region = Region.ASIA,
            summary = "Jasmine-scented Songkran New Year water blessings honoring family, elders & renewal.",
            heroItemId = "songkran",
            accentHex = 0xFF228C96,
            itemIds = listOf("songkran")
        ),
        CountryCulture(
            id = "egypt",
            countryName = "Egypt",
            code = "EG",
            greeting = "Ahlan (أهلاً)",
            region = Region.AFRICA,
            summary = "Timeless Nile heritage from the Ankh and Eye of Horus to the Great Pyramids of Giza.",
            heroItemId = "ankh",
            accentHex = 0xFFC49245,
            itemIds = listOf("ankh", "eye_of_horus", "scarab", "pyramids_giza")
        ),
        CountryCulture(
            id = "ghana",
            countryName = "Ghana",
            code = "GH",
            greeting = "Akwaaba (Welcome)",
            region = Region.AFRICA,
            summary = "Akan proverb wisdom stamped in Adinkra emblems and woven vibrantly in UNESCO-listed Kente.",
            heroItemId = "sankofa",
            accentHex = 0xFFB86B22,
            itemIds = listOf("sankofa", "gye_nyame", "adinkra_dwennimmen", "kente", "griot")
        ),
        CountryCulture(
            id = "ethiopia",
            countryName = "Ethiopia",
            code = "ET",
            greeting = "Selam (ሰላም)",
            region = Region.AFRICA,
            summary = "Candlelit Timkat processions honoring sacred waters, handwoven shammas & ancient chant.",
            heroItemId = "timkat",
            accentHex = 0xFF9F2C2A,
            itemIds = listOf("timkat")
        ),
        CountryCulture(
            id = "morocco",
            countryName = "Morocco",
            code = "MA",
            greeting = "Salam / Marhaba (مرحباً)",
            region = Region.MIDDLE_EAST,
            summary = "Hand-chiseled Fez Zellige geometric mosaics & welcoming brass Hamsa courtyard charms.",
            heroItemId = "zellige",
            accentHex = 0xFF1A4F8B,
            itemIds = listOf("zellige", "hamsa")
        ),
        CountryCulture(
            id = "turkey",
            countryName = "Turkey",
            code = "TR",
            greeting = "Merhaba",
            region = Region.MIDDLE_EAST,
            summary = "Watchful Anatolian cobalt Nazar glass amulets & Rumi's meditative Sema whirling ceremony.",
            heroItemId = "whirling_dervish",
            accentHex = 0xFF1F6A73,
            itemIds = listOf("whirling_dervish", "nazar")
        ),
        CountryCulture(
            id = "iran",
            countryName = "Iran",
            code = "IR",
            greeting = "Dorood / Salaam (درود)",
            region = Region.MIDDLE_EAST,
            summary = "Spring equinox Nowruz celebrations & hand-knotted Persian paradise garden carpets.",
            heroItemId = "persian_carpet",
            accentHex = 0xFF8F2D28,
            itemIds = listOf("nowruz", "persian_carpet")
        ),
        CountryCulture(
            id = "greece",
            countryName = "Greece",
            code = "GR",
            greeting = "Yassas (Γειά σας)",
            region = Region.EUROPE,
            summary = "Sunlight-kindled Olympic flames, evergreen laurel wreaths & timeless Aegean harmony.",
            heroItemId = "olympic_flame",
            accentHex = 0xFF1E568E,
            itemIds = listOf("olympic_flame", "laurel_wreath", "ouroboros", "nazar")
        ),
        CountryCulture(
            id = "italy",
            countryName = "Italy",
            code = "IT",
            greeting = "Ciao / Buongiorno",
            region = Region.EUROPE,
            summary = "Handcrafted Venetian carnival masks celebrating artistry, poetry & theatrical equality.",
            heroItemId = "venetian_mask",
            accentHex = 0xFF8E2434,
            itemIds = listOf("venetian_mask", "fleur_de_lis")
        ),
        CountryCulture(
            id = "norway",
            countryName = "Norway & Nordic",
            code = "NO",
            greeting = "Hei / Velkommen",
            region = Region.EUROPE,
            summary = "Interlaced runestone ribbons, pine stave churches & resilient northern seafaring lore.",
            heroItemId = "viking_knotwork",
            accentHex = 0xFF2E4759,
            itemIds = listOf("viking_knotwork", "triquetra", "tree_of_life")
        ),
        CountryCulture(
            id = "scotland",
            countryName = "Scotland & Ireland",
            code = "GB",
            greeting = "Fàilte / Sláinte",
            region = Region.EUROPE,
            summary = "Woven clan tartan setts, glowing Celtic Triquetra knots & timeless manuscript heritage.",
            heroItemId = "tartan",
            accentHex = 0xFF285943,
            itemIds = listOf("tartan", "triquetra")
        ),
        CountryCulture(
            id = "mexico",
            countryName = "Mexico",
            code = "MX",
            greeting = "¡Hola!",
            region = Region.AMERICAS,
            summary = "Marigold-lit Día de los Muertos altars, Puebla Talavera ceramics & Quetzal plume art.",
            heroItemId = "dia_de_los_muertos",
            accentHex = 0xFFE38219,
            itemIds = listOf("dia_de_los_muertos", "talavera", "quetzal_feather")
        ),
        CountryCulture(
            id = "peru",
            countryName = "Peru",
            code = "PE",
            greeting = "Allillanchu (Quechua)",
            region = Region.AMERICAS,
            summary = "Stepped Andean Chakana crosses mapping the sky & solstice Inti Raymi sun ceremonies.",
            heroItemId = "chakana",
            accentHex = 0xFF6B3E52,
            itemIds = listOf("chakana", "inti_raymi")
        ),
        CountryCulture(
            id = "brazil",
            countryName = "Brazil",
            code = "BR",
            greeting = "Olá! Tudo bem?",
            region = Region.AMERICAS,
            summary = "Joyous Carnival parades, pulsing Samba drums & vibrant Afro-Brazilian coastal artistry.",
            heroItemId = "carnival_samba",
            accentHex = 0xFF28965A,
            itemIds = listOf("carnival_samba")
        ),
        CountryCulture(
            id = "australia",
            countryName = "Australia",
            code = "AU",
            greeting = "Welcome to Country",
            region = Region.OCEANIA,
            summary = "60,000+ years of First Nations dot painting, ochre pigments & living Songline stories.",
            heroItemId = "aboriginal_dot_art",
            accentHex = 0xFFC25E2C,
            itemIds = listOf("aboriginal_dot_art")
        ),
        CountryCulture(
            id = "new_zealand",
            countryName = "Aotearoa (NZ)",
            code = "NZ",
            greeting = "Kia ora",
            region = Region.OCEANIA,
            summary = "Unfurling Māori Koru jade spirals, Kapa Haka harmony & Pacific star navigation.",
            heroItemId = "koru",
            accentHex = 0xFF2A6F5B,
            itemIds = listOf("koru", "waitangi", "kaveinga_star")
        )
    )

    fun getCountriesForRegion(region: Region? = null, query: String = ""): List<CountryCulture> {
        val base = if (region == null) worldCountries else worldCountries.filter { it.region == region }
        val trimmed = query.trim().lowercase()
        if (trimmed.isEmpty()) return base
        return base.filter { c ->
            c.countryName.lowercase().contains(trimmed) ||
                c.summary.lowercase().contains(trimmed) ||
                c.greeting.lowercase().contains(trimmed) ||
                c.region.label.lowercase().contains(trimmed) ||
                c.itemIds.any { id -> getItemById(id)?.title?.lowercase()?.contains(trimmed) == true }
        }
    }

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

    val culturalNotifications: List<CulturalNotification> = listOf(
        CulturalNotification(
            id = "notif_spotlight_lotus",
            title = "Cultural Spotlight: Sacred Lotus",
            message = "Explore the Sacred Lotus (Padma) artwork, symbolism of purity, and historical roots across India and Asia.",
            tag = "Cultural Image",
            timeLabel = "Today",
            linkedItemId = "lotus"
        ),
        CulturalNotification(
            id = "notif_unesco_brihadeeswarar",
            title = "UNESCO Heritage: Brihadeeswarar Temple",
            message = "Discover the 11th-century Chola granite marvel in Thanjavur with full architectural history and vector emblem.",
            tag = "Announcement",
            timeLabel = "Today",
            linkedItemId = "brihadeeswarar_temple"
        ),
        CulturalNotification(
            id = "notif_new_categories",
            title = "New Categories Available",
            message = "Browse Traditional Art, Religion, History, Monuments, and Living Heritage in the Atlas and Smart Search.",
            tag = "App Update",
            timeLabel = "2h ago",
            linkedItemId = "thanjavur_painting"
        ),
        CulturalNotification(
            id = "notif_festival_pongal",
            title = "Festival Heritage: Thai Pongal",
            message = "Learn the harvest traditions, kolam art, and cultural importance of Tamil Nadu's four-day Thanksgiving festival.",
            tag = "Tradition",
            timeLabel = "1d ago",
            linkedItemId = "pongal"
        ),
        CulturalNotification(
            id = "notif_symbol_ankh",
            title = "World Symbol: Egyptian Ankh",
            message = "Tap to view the Ankh emblem, phonetic pronunciation, and its meaning as the Key of Life.",
            tag = "Cultural Image",
            timeLabel = "2d ago",
            linkedItemId = "ankh"
        )
    )

    fun getRelatedItems(item: HeritageItem): List<HeritageItem> =
        item.relatedIds.mapNotNull { itemByIdMap[it] }

    fun getAdjacentItems(item: HeritageItem): Pair<HeritageItem?, HeritageItem?> {
        val list = when (item.category) {
            Category.SYMBOL -> symbols
            Category.TRADITION -> traditions
            Category.HERITAGE -> livingHeritage
            Category.TRADITIONAL_ART,
            Category.RELIGION,
            Category.HISTORY,
            Category.MONUMENTS -> allItems.filter { it.category == item.category }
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

    enum class SearchScope(val label: String, val hint: String) {
        ALL("All", "Search name, country, culture, or category..."),
        NAME("Name", "Search symbol name or native script..."),
        COUNTRY("Country", "Search India, Japan, Egypt, Greece..."),
        CULTURE("Culture", "Search Tamil, Akan, Maya, Māori, Zen..."),
        CATEGORY("Category", "Search Symbol, Tradition, or Heritage...")
    }

    data class SearchResultItem(
        val item: HeritageItem,
        val matchReasons: List<String>,
        val relevanceScore: Int
    )

    val trendingSearches: List<Pair<String, SearchScope>> = listOf(
        "Lotus" to SearchScope.NAME,
        "Tamil" to SearchScope.CULTURE,
        "Japan" to SearchScope.COUNTRY,
        "Egypt" to SearchScope.COUNTRY,
        "Adinkra" to SearchScope.CULTURE,
        "Festival" to SearchScope.CATEGORY,
        "Silk" to SearchScope.CULTURE,
        "Greece" to SearchScope.COUNTRY,
        "Protection" to SearchScope.CULTURE,
        "Heritage" to SearchScope.CATEGORY
    )

    private val itemCountryMap: Map<String, List<String>> by lazy {
        val map = mutableMapOf<String, MutableList<String>>()
        worldCountries.forEach { country ->
            country.itemIds.forEach { id ->
                map.getOrPut(id) { mutableListOf() }.add(country.countryName)
            }
        }
        map
    }

    fun getCountriesForItem(itemId: String): List<String> = itemCountryMap[itemId].orEmpty()

    fun smartSearch(
        query: String,
        scope: SearchScope = SearchScope.ALL,
        category: Category? = null,
        countryId: String? = null,
        region: Region? = null,
        onlyUnesco: Boolean = false
    ): List<SearchResultItem> {
        val countryItemSet = countryId?.let { cid ->
            worldCountries.firstOrNull { it.id == cid }?.itemIds?.toSet()
        }
        val trimmed = query.trim().lowercase()
        val tokens = trimmed.split(Regex("\\s+")).filter { it.isNotBlank() }

        val candidates = allItems.filter { item ->
            (category == null || item.category == category) &&
                (region == null || item.region == region) &&
                (countryItemSet == null || item.id in countryItemSet) &&
                (!onlyUnesco || item.unescoOrStatus != null)
        }

        if (tokens.isEmpty()) {
            return candidates
                .sortedBy { it.title }
                .map { item ->
                    val reasons = buildList {
                        if (countryId != null) {
                            worldCountries.firstOrNull { it.id == countryId }?.countryName?.let { add(it) }
                        }
                        if (category != null) add(category.label)
                        if (onlyUnesco) add("UNESCO")
                    }
                    SearchResultItem(item = item, matchReasons = reasons, relevanceScore = 1)
                }
        }

        return candidates.mapNotNull { item ->
            val titleLow = item.title.lowercase()
            val nativeLow = item.nativeOrAltName.lowercase()
            val originLow = item.origin.lowercase()
            val regionLow = "${item.region.label} ${item.region.shortLabel}".lowercase()
            val catLow = "${item.category.label} ${item.category.pluralLabel}".lowercase()
            val taglineLow = item.shortTagline.lowercase()
            val meaningLow = item.coreMeaning.lowercase()
            val historyLow = item.historicalContext.lowercase()
            val tagsLow = item.tags.map { it.lowercase() }
            val countries = itemCountryMap[item.id].orEmpty()
            val countriesLow = countries.map { it.lowercase() }

            var score = 0
            val reasons = linkedSetOf<String>()
            var allTokensMatched = true

            for (tok in tokens) {
                var tokenMatched = false

                if (scope == SearchScope.ALL || scope == SearchScope.NAME) {
                    if (titleLow == tok) {
                        score += 120
                        reasons.add("Name")
                        tokenMatched = true
                    } else if (titleLow.startsWith(tok)) {
                        score += 90
                        reasons.add("Name")
                        tokenMatched = true
                    } else if (titleLow.contains(tok)) {
                        score += 65
                        reasons.add("Name")
                        tokenMatched = true
                    } else if (nativeLow.contains(tok)) {
                        score += 55
                        reasons.add("Native Name")
                        tokenMatched = true
                    }
                }

                if (scope == SearchScope.ALL || scope == SearchScope.COUNTRY) {
                    val matchedCountry = countries.firstOrNull { it.lowercase().contains(tok) }
                    if (matchedCountry != null) {
                        score += 70
                        reasons.add("Country: $matchedCountry")
                        tokenMatched = true
                    } else if (originLow.contains(tok)) {
                        score += 60
                        reasons.add("Origin")
                        tokenMatched = true
                    } else if (regionLow.contains(tok)) {
                        score += 35
                        reasons.add("Region")
                        tokenMatched = true
                    }
                }

                if (scope == SearchScope.ALL || scope == SearchScope.CULTURE) {
                    if (tagsLow.any { it == tok }) {
                        score += 55
                        reasons.add("Culture / Tag")
                        tokenMatched = true
                    } else if (tagsLow.any { it.contains(tok) } || originLow.contains(tok)) {
                        score += 42
                        reasons.add("Culture")
                        tokenMatched = true
                    } else if (scope == SearchScope.CULTURE &&
                        (taglineLow.contains(tok) || meaningLow.contains(tok) || historyLow.contains(tok) || countriesLow.any { it.contains(tok) })
                    ) {
                        score += 24
                        reasons.add("Meaning & Context")
                        tokenMatched = true
                    }
                }

                if (scope == SearchScope.ALL || scope == SearchScope.CATEGORY) {
                    val matchesKnownCategoryLabel = Category.entries.any {
                        it.label.lowercase().contains(tok) || it.pluralLabel.lowercase().contains(tok)
                    }
                    if (catLow.contains(tok)) {
                        score += 50
                        reasons.add("Category: ${item.category.label}")
                        tokenMatched = true
                    } else if (scope == SearchScope.CATEGORY && !matchesKnownCategoryLabel && tagsLow.any { it.contains(tok) }) {
                        score += 28
                        reasons.add("Topic")
                        tokenMatched = true
                    }
                }

                // In ALL scope, fall back gently to meaning/history matches so rich queries still discover entries
                if (!tokenMatched && scope == SearchScope.ALL) {
                    when {
                        taglineLow.contains(tok) -> {
                            score += 22
                            reasons.add("Tagline")
                            tokenMatched = true
                        }
                        meaningLow.contains(tok) -> {
                            score += 14
                            reasons.add("Meaning")
                            tokenMatched = true
                        }
                        historyLow.contains(tok) -> {
                            score += 10
                            reasons.add("History")
                            tokenMatched = true
                        }
                    }
                }

                if (!tokenMatched) {
                    allTokensMatched = false
                    break
                }
            }

            if (!allTokensMatched) null
            else SearchResultItem(
                item = item,
                matchReasons = reasons.take(3).toList(),
                relevanceScore = score + if (titleLow.contains(trimmed)) 40 else 0
            )
        }.sortedWith(compareByDescending<SearchResultItem> { it.relevanceScore }.thenBy { it.item.title })
    }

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
            val countries = itemCountryMap[item.id].orEmpty()
            val matchesQuery = trimmed.isEmpty() ||
                item.title.lowercase().contains(trimmed) ||
                item.nativeOrAltName.lowercase().contains(trimmed) ||
                item.origin.lowercase().contains(trimmed) ||
                item.region.label.lowercase().contains(trimmed) ||
                item.category.label.lowercase().contains(trimmed) ||
                item.category.pluralLabel.lowercase().contains(trimmed) ||
                item.shortTagline.lowercase().contains(trimmed) ||
                item.coreMeaning.lowercase().contains(trimmed) ||
                item.historicalContext.lowercase().contains(trimmed) ||
                countries.any { it.lowercase().contains(trimmed) } ||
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
