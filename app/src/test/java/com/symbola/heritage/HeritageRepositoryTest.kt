package com.symbola.heritage

import com.symbola.heritage.data.model.Category
import com.symbola.heritage.data.model.QuizMode
import com.symbola.heritage.data.model.Region
import com.symbola.heritage.data.model.SortOrder
import com.symbola.heritage.data.repository.HeritageRepository
import org.junit.Assert.assertEquals
import org.junit.Assert.assertNotNull
import org.junit.Assert.assertTrue
import org.junit.Test
import java.util.Calendar

class HeritageRepositoryTest {

    @Test
    fun allItemsHaveUniqueIdsAndRichContent() {
        val ids = HeritageRepository.allItems.map { it.id }
        assertEquals("Duplicate IDs found in HeritageRepository", ids.size, ids.toSet().size)
        assertTrue("Expected at least 40 cultural items", HeritageRepository.allItems.size >= 40)

        HeritageRepository.allItems.forEach { item ->
            assertTrue("${item.id} title blank", item.title.isNotBlank())
            assertTrue("${item.id} coreMeaning blank", item.coreMeaning.isNotBlank())
            assertTrue("${item.id} funFacts empty", item.funFacts.isNotEmpty())
            assertTrue("${item.id} colorSymbolism empty", item.colorSymbolism.isNotEmpty())
        }
    }

    @Test
    fun allRelatedReferencesResolve() {
        HeritageRepository.allItems.forEach { item ->
            item.relatedIds.forEach { relatedId ->
                assertNotNull(
                    "Item ${item.id} references missing relatedId '$relatedId'",
                    HeritageRepository.getItemById(relatedId)
                )
            }
        }
    }

    @Test
    fun allTimelineMilestonesReferenceValidItems() {
        HeritageRepository.timeline.forEach { milestone ->
            assertNotNull(
                "Timeline milestone ${milestone.id} references missing item '${milestone.relatedItemId}'",
                HeritageRepository.getItemById(milestone.relatedItemId)
            )
        }
    }

    @Test
    fun quizQuestionsHaveValidOptionsAndAnswers() {
        HeritageRepository.allQuizQuestions.forEach { q ->
            assertEquals("Question ${q.id} should have 4 options", 4, q.options.size)
            assertTrue(
                "Question ${q.id} correctIndex out of range",
                q.correctIndex in q.options.indices
            )
            assertTrue("Question ${q.id} explanation blank", q.explanation.isNotBlank())
            q.visualItemId?.let { vid ->
                assertNotNull(
                    "Question ${q.id} references missing visual item '$vid'",
                    HeritageRepository.getItemById(vid)
                )
            }
        }
    }

    @Test
    fun filteringAndSortingWorkCorrectly() {
        val egyptResults = HeritageRepository.filterItems("egypt", null, null, SortOrder.ALPHABETICAL)
        assertTrue(egyptResults.any { it.id == "ankh" })

        val symbolResults = HeritageRepository.filterItems("", Category.SYMBOL, null, SortOrder.OLDEST)
        assertTrue(symbolResults.all { it.category == Category.SYMBOL })
        assertEquals("dragon_east_asia", symbolResults.first().id)

        val oceania = HeritageRepository.filterItems("", null, Region.OCEANIA, SortOrder.ALPHABETICAL)
        assertTrue(oceania.any { it.id == "koru" })
    }

    @Test
    fun symbolOfTheDayIsDeterministic() {
        val cal = Calendar.getInstance().apply { set(Calendar.DAY_OF_YEAR, 10) }
        val first = HeritageRepository.getSymbolOfTheDay(cal)
        val second = HeritageRepository.getSymbolOfTheDay(cal)
        assertEquals(first.id, second.id)
    }

    @Test
    fun buildQuizSessionRespectsRequestedMode() {
        val session = HeritageRepository.buildQuizSession(QuizMode.SYMBOLS, size = 5)
        assertTrue(session.isNotEmpty())
        assertTrue(session.all { it.mode == QuizMode.SYMBOLS })
    }

    @Test
    fun badgesUnlockAsExpected() {
        val allRegionIds = Region.entries.map { region ->
            HeritageRepository.allItems.first { it.region == region }.id
        }.toSet()
        val unlocked = HeritageRepository.computeUnlockedBadges(
            exploredIds = allRegionIds,
            bookmarkedIds = HeritageRepository.allItems.take(5).map { it.id }.toSet(),
            quizzesCompleted = 2,
            bestQuizPercent = 88
        )
        assertTrue("first_discovery" in unlocked)
        assertTrue("curious_traveler" in unlocked)
        assertTrue("collector" in unlocked)
        assertTrue("quiz_novice" in unlocked)
        assertTrue("quiz_master" in unlocked)
    }

    @Test
    fun proverbsAndComparisonPairsAreValid() {
        assertTrue(HeritageRepository.proverbs.size >= 5)
        HeritageRepository.proverbs.forEach { proverb ->
            assertNotNull(
                "Proverb links to missing item '${proverb.relatedItemId}'",
                HeritageRepository.getItemById(proverb.relatedItemId)
            )
            assertTrue(proverb.quote.isNotBlank())
        }
        val (left, right) = HeritageRepository.getRandomComparisonPair()
        assertTrue("Comparison pair items must be distinct", left.id != right.id)
    }

    @Test
    fun featuredSymbolsAndPopularCategoriesArePopulated() {
        val featured = HeritageRepository.getFeaturedSymbols(limit = 6)
        assertEquals(6, featured.size)
        assertTrue(featured.all { it.category == Category.SYMBOL })

        val popular = HeritageRepository.getPopularTopicCategories()
        assertTrue(popular.size >= 6)
        assertTrue(popular.all { it.count > 0 })
    }

    @Test
    fun encyclopediaCoversTamilIndianAsianAfricanEuropeanAndWorld() {
        assertTrue(
            "Expected at least 36 symbols in the encyclopedia",
            HeritageRepository.symbols.size >= 36
        )
        HeritageRepository.EncyclopediaCollection.entries.forEach { collection ->
            val items = HeritageRepository.getSymbolsForCollection(collection)
            assertTrue(
                "Collection ${collection.label} should not be empty",
                items.isNotEmpty()
            )
            assertTrue(items.all { it.category == Category.SYMBOL })
        }
        val tamil = HeritageRepository.getSymbolsForCollection(HeritageRepository.EncyclopediaCollection.TAMIL)
        assertTrue(tamil.any { it.id == "vilakku" })
        assertTrue(tamil.any { it.id == "yazhi" })
        assertTrue(tamil.any { it.id == "thirukkural_palm" })

        val indian = HeritageRepository.getSymbolsForCollection(HeritageRepository.EncyclopediaCollection.INDIAN)
        assertTrue(indian.any { it.id == "peacock_mayura" })
        assertTrue(indian.any { it.id == "ashoka_chakra" })
    }

    @Test
    fun adjacentItemsWrapCleanlyWithinCategory() {
        val lotus = HeritageRepository.getItemById("lotus")!!
        val (prev, next) = HeritageRepository.getAdjacentItems(lotus)
        assertNotNull(prev)
        assertNotNull(next)
        assertTrue(prev!!.id != lotus.id)
        assertTrue(next!!.id != lotus.id)
        assertEquals(Category.SYMBOL, prev.category)
        assertEquals(Category.SYMBOL, next.category)
    }

    @Test
    fun tamilNaduHeritageCoversAllFivePillars() {
        HeritageRepository.TamilNaduPillar.entries.forEach { pillar ->
            val items = HeritageRepository.getTamilNaduItems(pillar)
            assertTrue(
                "Tamil Nadu pillar ${pillar.label} should not be empty",
                items.isNotEmpty()
            )
        }
        val temples = HeritageRepository.getTamilNaduItems(HeritageRepository.TamilNaduPillar.TEMPLES)
        assertTrue(temples.any { it.id == "brihadeeswarar" })
        assertTrue(temples.any { it.id == "meenakshi_temple" })

        val festivals = HeritageRepository.getTamilNaduItems(HeritageRepository.TamilNaduPillar.FESTIVALS)
        assertTrue(festivals.any { it.id == "pongal" })
        assertTrue(festivals.any { it.id == "chithirai" })

        val arts = HeritageRepository.getTamilNaduItems(HeritageRepository.TamilNaduPillar.ARTS)
        assertTrue(arts.any { it.id == "tanjore_paint" })
        assertTrue(arts.any { it.id == "kancheevaram" })

        val arch = HeritageRepository.getTamilNaduItems(HeritageRepository.TamilNaduPillar.ARCHITECTURE)
        assertTrue(arch.any { it.id == "mahabalipuram" })
        assertTrue(arch.any { it.id == "chettinad" })

        val symbols = HeritageRepository.getTamilNaduItems(HeritageRepository.TamilNaduPillar.SYMBOLS)
        assertTrue(symbols.any { it.id == "annapakshi" })
        assertTrue(symbols.any { it.id == "vilakku" })
    }

    @Test
    fun indianCultureCoversAllSixCategories() {
        HeritageRepository.IndianCultureCategory.entries.forEach { cat ->
            val items = HeritageRepository.getIndianCultureItems(cat)
            assertTrue(
                "Indian culture category ${cat.label} should not be empty",
                items.isNotEmpty()
            )
        }
        assertTrue(HeritageRepository.getIndianCultureItems(HeritageRepository.IndianCultureCategory.NATIONAL_SYMBOLS).any { it.id == "bengal_tiger" })
        assertTrue(HeritageRepository.getIndianCultureItems(HeritageRepository.IndianCultureCategory.CLOTHING).any { it.id == "banarasi_silk" })
        assertTrue(HeritageRepository.getIndianCultureItems(HeritageRepository.IndianCultureCategory.FOOD).any { it.id == "masala_thali" })
        assertTrue(HeritageRepository.getIndianCultureItems(HeritageRepository.IndianCultureCategory.MUSIC).any { it.id == "sitar_raga" })
        assertTrue(HeritageRepository.getIndianCultureItems(HeritageRepository.IndianCultureCategory.DANCE).any { it.id == "kathakali_mask" })
        assertTrue(HeritageRepository.getIndianCultureItems(HeritageRepository.IndianCultureCategory.FESTIVALS).any { it.id == "navratri_garba" })
    }

    @Test
    fun globalCultureDirectoryCoversAllRegionsAndValidReferences() {
        assertTrue(HeritageRepository.worldCountries.size >= 20)
        Region.entries.forEach { region ->
            val inRegion = HeritageRepository.getCountriesForRegion(region)
            assertTrue("Region ${region.label} should have countries", inRegion.isNotEmpty())
        }
        HeritageRepository.worldCountries.forEach { country ->
            assertNotNull("Missing hero item ${country.heroItemId} for ${country.countryName}", HeritageRepository.getItemById(country.heroItemId))
            assertTrue("${country.countryName} greeting blank", country.greeting.isNotBlank())
            assertTrue("${country.countryName} has no items", country.itemIds.isNotEmpty())
            country.itemIds.forEach { itemId ->
                assertNotNull("Country ${country.countryName} references missing item '$itemId'", HeritageRepository.getItemById(itemId))
            }
        }
        val japanMatches = HeritageRepository.getCountriesForRegion(query = "torii")
        assertTrue(japanMatches.any { it.id == "japan" })
    }

    @Test
    fun savedBookmarksAndFavoritesUnlockCuratorBadge() {
        val combinedSaved = setOf("lotus", "ankh", "vilakku") + setOf("kintsugi", "koru")
        val unlocked = HeritageRepository.computeUnlockedBadges(
            exploredIds = setOf("lotus"),
            bookmarkedIds = combinedSaved,
            quizzesCompleted = 0,
            bestQuizPercent = 0
        )
        assertTrue("collector" in unlocked)
        assertTrue("first_discovery" in unlocked)
    }
}
