package com.symbola.heritage

import com.symbola.heritage.data.model.Category
import com.symbola.heritage.data.model.Region
import com.symbola.heritage.data.repository.HeritageRepository
import com.symbola.heritage.data.repository.HeritageRepository.SearchScope
import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Test

class SmartSearchTest {

    @Test
    fun searchByNameRanksExactAndPrefixMatchesFirst() {
        val results = HeritageRepository.smartSearch(query = "Lotus", scope = SearchScope.NAME)
        assertTrue(results.isNotEmpty())
        assertTrue(results.any { it.item.id == "lotus" })
        assertTrue(results.first().item.title.contains("Lotus", ignoreCase = true))
        assertTrue(results.first().matchReasons.contains("Name"))
    }

    @Test
    fun searchByNativeScriptMatchesSymbol() {
        val results = HeritageRepository.smartSearch(query = "குத்து", scope = SearchScope.NAME)
        assertTrue(results.any { it.item.id == "vilakku" })
        assertTrue(results.first().matchReasons.contains("Native Name"))
    }

    @Test
    fun searchByCountryFindsAllCountryEntries() {
        val egypt = HeritageRepository.smartSearch(query = "Egypt", scope = SearchScope.COUNTRY)
        assertTrue(egypt.any { it.item.id == "ankh" })
        assertTrue(egypt.any { it.item.id == "pyramids_giza" })
        assertTrue(egypt.all { it.matchReasons.isNotEmpty() })

        val japan = HeritageRepository.smartSearch(query = "Japan", scope = SearchScope.COUNTRY)
        assertTrue(japan.any { it.item.id == "torii" })
        assertTrue(japan.any { it.item.id == "kintsugi" })
    }

    @Test
    fun searchByCultureFindsCulturalTraditionsAndSymbols() {
        val tamil = HeritageRepository.smartSearch(query = "Tamil", scope = SearchScope.CULTURE)
        assertTrue(tamil.any { it.item.id == "vilakku" })
        assertTrue(tamil.any { it.item.id == "pongal" })
        assertTrue(tamil.any { it.item.id == "brihadeeswarar" })

        val adinkra = HeritageRepository.smartSearch(query = "Adinkra", scope = SearchScope.CULTURE)
        assertTrue(adinkra.any { it.item.id == "sankofa" })
        assertTrue(adinkra.any { it.item.id == "gye_nyame" })
    }

    @Test
    fun searchByCategoryAndCombinedFacetsWork() {
        val traditions = HeritageRepository.smartSearch(query = "Tradition", scope = SearchScope.CATEGORY)
        assertTrue(traditions.isNotEmpty())
        assertTrue(traditions.all { it.item.category == Category.TRADITION })

        val unescoInIndia = HeritageRepository.smartSearch(
            query = "",
            countryId = "india",
            onlyUnesco = true
        )
        assertTrue(unescoInIndia.isNotEmpty())
        assertTrue(unescoInIndia.all { it.item.unescoOrStatus != null })
        assertTrue(unescoInIndia.any { it.item.id == "brihadeeswarar" })

        val europeSymbols = HeritageRepository.smartSearch(
            query = "",
            category = Category.SYMBOL,
            region = Region.EUROPE
        )
        assertTrue(europeSymbols.any { it.item.id == "triquetra" })
        assertTrue(europeSymbols.all { it.item.region == Region.EUROPE && it.item.category == Category.SYMBOL })
    }

    @Test
    fun multiTokenQueryNarrowsResultsProperly() {
        val results = HeritageRepository.smartSearch(query = "Japan gold", scope = SearchScope.ALL)
        assertTrue(results.any { it.item.id == "kintsugi" })

        val empty = HeritageRepository.smartSearch(query = "zzzznonexistent", scope = SearchScope.ALL)
        assertEquals(0, empty.size)
    }
}
