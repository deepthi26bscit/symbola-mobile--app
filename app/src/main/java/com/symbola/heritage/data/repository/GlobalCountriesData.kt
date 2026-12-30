package com.symbola.heritage.data.repository

import com.symbola.heritage.data.model.Category
import com.symbola.heritage.data.model.ColorMeaning
import com.symbola.heritage.data.model.HeritageItem
import com.symbola.heritage.data.model.Region

/**
 * Additional country-specific cultural symbols and traditions enriching the
 * Global Culture country explorer across all inhabited continents.
 */
internal val globalCountryExtraItems: List<HeritageItem> = listOf(
    HeritageItem(
        id = "hanbok_korea",
        title = "Korean Hanbok",
        nativeOrAltName = "Hanbok (한복 / 韓服)",
        pronunciation = "HAHN-bohk",
        category = Category.HERITAGE,
        region = Region.ASIA,
        origin = "South Korea & Korea",
        eraLabel = "c. 300 BCE (Three Kingdoms)",
        sortYear = -300,
        shortTagline = "Graceful curving lines & five cosmic Obangsaek colors",
        coreMeaning = "Literally meaning 'Korean clothing,' the Hanbok harmonizes soft sweeping curves (jeogori jacket and full chima skirt or loose baji trousers) with effortless airflow and balanced proportion—celebrating beauty rooted in natural motion and dignity.",
        historicalContext = "Shaped from Three Kingdoms-era attire through the Joseon Dynasty, Hanbok color palettes traditionally reflected the Five Elements theory (Obangsaek): blue, red, yellow, white, and black—expressing wishes for peace, longevity, and harmony.",
        traditionsAndUsage = "Families wear vibrant Hanbok during Seollal (Lunar New Year), Chuseok (harvest thanksgiving), first-birthday celebrations (doljabi), and traditional weddings—while younger generations proudly visit Seoul's historic palaces wearing contemporary pastel styles.",
        funFacts = listOf(
            "The delicately tied bow ribbon at the chest (goreum) is styled intentionally with graceful flowing tails.",
            "In South Korea, visitors dressed in Hanbok receive complimentary admission to historic royal palaces in Seoul.",
            "Natural plant dyes from safflower, indigo, gardenia, and persimmon create luminous layered tones."
        ),
        colorSymbolism = listOf(
            ColorMeaning("Dancheong Teal", 0xFF1F7A82, "Spring vitality & eastern harmony"),
            ColorMeaning("Safflower Rose", 0xFFD25B74, "Joyous warmth & celebration"),
            ColorMeaning("Obang Gold", 0xFFE5B34A, "Central earth balance & prosperity")
        ),
        tags = listOf("korea", "asia", "clothing", "hanbok", "tradition", "textile", "global"),
        relatedIds = listOf("lunar_new_year", "mid_autumn", "banarasi_silk", "kancheevaram"),
        accentHex = 0xFFD25B74,
        secondaryAccentHex = 0xFF1F7A82
    ),
    HeritageItem(
        id = "carnival_samba",
        title = "Brazilian Carnival & Samba",
        nativeOrAltName = "Carnaval do Brasil",
        pronunciation = "car-nah-VOW",
        category = Category.TRADITION,
        region = Region.AMERICAS,
        origin = "Rio de Janeiro & Salvador, Brazil",
        eraLabel = "c. 18th Century (Samba 1917)",
        sortYear = 1780,
        shortTagline = "Feathered floats, pulsing drums & joyous Afro-Brazilian rhythm",
        coreMeaning = "Brazil's Carnival transforms entire coastal cities into radiant outdoor theaters of music, solidarity, and creative resilience—anchored by Samba percussion born from the vibrant meeting of African, Indigenous, and Portuguese heritage.",
        historicalContext = "Rooted in 19th-century Rio de Janeiro neighborhood gatherings (blocos) and Afro-Brazilian rhythmic traditions brought through Bahia, community samba schools (escolas de samba) spend an entire year composing original themes, hand-sewing feathered costumes, and building monumental floats.",
        traditionsAndUsage = "Millions dance through sunny streets from Recife and Olinda to Salvador and Rio's Sambadrome—celebrating freedom of expression, rhythmic unity (bateria drums), and neighborhood pride.",
        funFacts = listOf(
            "A single top-division samba school drum section (bateria) can feature over 300 synchronized percussionists.",
            "Every year, samba schools weave full historical or ecological stories into an original parade anthem (samba-enredo).",
            "In 2021, Rio's Carnival parades resumed historic community themes honoring Afro-Brazilian pioneers and biodiversity."
        ),
        colorSymbolism = listOf(
            ColorMeaning("Emerald Feather", 0xFF28965A, "Lush Atlantic forest vitality"),
            ColorMeaning("Solar Gold", 0xFFE5B332, "Joyous coastal sunshine & rhythm"),
            ColorMeaning("Cobalt Sky", 0xFF1F5496, "Open celebration along Copacabana")
        ),
        tags = listOf("brazil", "americas", "festival", "carnival", "samba", "music", "dance", "global"),
        relatedIds = listOf("dia_de_los_muertos", "holi", "griot", "navratri_garba"),
        accentHex = 0xFF28965A,
        secondaryAccentHex = 0xFFE5B332,
        seasonOrTiming = "February – Early March"
    ),
    HeritageItem(
        id = "venetian_mask",
        title = "Venetian Carnival Mask",
        nativeOrAltName = "Maschera Veneziana",
        pronunciation = "mah-SKEH-rah",
        category = Category.SYMBOL,
        region = Region.EUROPE,
        origin = "Venice, Italy",
        eraLabel = "c. 12th Century CE",
        sortYear = 1162,
        shortTagline = "Gilded papier-mâché artistry celebrating equality & theater",
        coreMeaning = "Worn beneath moonlit canals and arched bridges during Carnevale di Venezia, handcrafted Venetian masks dissolve rigid social ranks—allowing citizens from every walk of life to meet as equals through humor, poetry, and theatrical wonder.",
        historicalContext = "Master mask-makers (maschereri) earned formal guild recognition in Venice as early as 1436. Classic silhouettes—such as the ivory Bauta, gentle Colombina, and gilded Volto—drew richly from Italian Commedia dell'Arte theater.",
        traditionsAndUsage = "Artisans press wet papier-mâché layers inside plaster molds, paint delicate mineral gold leaf, lace, and crackle varnish freehand, and finish masks with silk ribbons and velvet trim.",
        funFacts = listOf(
            "Authentic masks are astonishingly lightweight, shaped carefully so wearers can breathe comfortably all evening.",
            "The half-face Colombina mask was popularized so stage actresses could display expressive smiles and eyes.",
            "Every February, Venice's St. Mark's Square hosts costume parades echoing centuries-old pageantry."
        ),
        colorSymbolism = listOf(
            ColorMeaning("Venetian Gold", 0xFFE5B959, "Gilded canal palaces & masquerade"),
            ColorMeaning("Lagoon Crimson", 0xFF8E2434, "Velvet theater curtains & drama"),
            ColorMeaning("Gesso Ivory", 0xFFF7F2E8, "Classic smooth papier-mâché face")
        ),
        tags = listOf("italy", "venice", "europe", "mask", "carnival", "theater", "craft", "global"),
        relatedIds = listOf("fleur_de_lis", "laurel_wreath", "kathakali_mask", "carnival_samba"),
        accentHex = 0xFF8E2434,
        secondaryAccentHex = 0xFFE5B959
    ),
    HeritageItem(
        id = "aboriginal_dot_art",
        title = "Aboriginal Dot Art & Songlines",
        nativeOrAltName = "Papunya & Dreaming Stories",
        pronunciation = "ah-boh-RIH-jih-nal",
        category = Category.HERITAGE,
        region = Region.OCEANIA,
        origin = "Australia (First Nations Peoples)",
        eraLabel = "Over 60,000 Years",
        sortYear = -4000,
        shortTagline = "Aerial ochre dots mapping living land, kinship & ancient journeys",
        coreMeaning = "Representing the oldest continuous living cultural tradition on Earth, First Nations Australian dot painting encodes sacred stories of Country (the living land), waterholes, stars, and ancestral Songlines using concentric rings and rhythmic earthen dots.",
        historicalContext = "Rooted in millennia of rock art, ceremonial sand drawings, and body painting across Australia, modern acrylic-on-canvas dot painting emerged prominently in the 1970s at Papunya (Central Desert)—sharing visual storytelling respectfully with global audiences while safeguarding secret sacred knowledge.",
        traditionsAndUsage = "Artists view landscapes from an elevated bird's-eye map perspective: concentric circles mark gathering sites or wells, U-shapes represent seated kin, and winding lines trace ancient walking journeys.",
        funFacts = listOf(
            "Australian First Nations cultures maintain continuous oral, artistic, and astronomical memory stretching over 60,000 years.",
            "Traditional pigments are gathered naturally from red iron-oxide ochre, golden clay, white kaolin, and charcoal.",
            "Each community across Australia holds distinct regional styles—from desert dot fields to Arnhem Land cross-hatching."
        ),
        colorSymbolism = listOf(
            ColorMeaning("Desert Ochre", 0xFFC25E2C, "Sacred iron-rich red Australian earth"),
            ColorMeaning("Wattle Gold", 0xFFE0A834, "Sunlit desert sands & seeds"),
            ColorMeaning("Kaolin White", 0xFFF5EFE4, "Ceremonial ash, clay & starlight"),
            ColorMeaning("Charcoal", 0xFF231D18, "Grounding night sky & campfire")
        ),
        tags = listOf("australia", "oceania", "indigenous", "art", "storytelling", "dreaming", "global"),
        relatedIds = listOf("koru", "waitangi", "kaveinga_star", "dreamcatcher"),
        accentHex = 0xFFC25E2C,
        secondaryAccentHex = 0xFFE0A834,
        culturalNote = "Respectful heritage note: First Nations Australian art holds deep living cultural and spiritual ownership. Authentic works should always be respected, attributed to the specific artist and Country, and never copied without permission."
    ),
    HeritageItem(
        id = "whirling_dervish",
        title = "Sema Whirling Ceremony",
        nativeOrAltName = "Mevlevi Sema (Semâ / سماع)",
        pronunciation = "SEH-mah",
        category = Category.TRADITION,
        region = Region.MIDDLE_EAST,
        origin = "Konya, Turkey",
        eraLabel = "c. 13th Century CE (Rumi)",
        sortYear = 1273,
        shortTagline = "Meditative spinning echoing planets orbiting around quiet love",
        coreMeaning = "Inspired by the mystical poet Jalāl ad-Dīn Rumi, the Mevlevi Sema ceremony embodies humility, inner stillness, and compassionate unity. As white skirts blossom gracefully like turning planets, one palm opens skyward to receive grace and the other turns earthward to share it.",
        historicalContext = "Established in Konya, Anatolia during the 13th century, Sema blends classical reed-flute (ney) music, poetic recitation, and disciplined contemplative motion preserved for over 750 years across Turkey.",
        traditionsAndUsage = "Performed in serene circular wooden halls accompanied by ney flutes, frame drums (bendir), and choral chant, Semazens wear tall camel-hair felt hats (sikke) and billowing ivory robes (tennure).",
        funFacts = listOf(
            "UNESCO inscribed Turkey's Mevlevi Sema Ceremony as a Masterpiece of Intangible Cultural Heritage in 2008.",
            "Every rotation turns gracefully around the dancer's heart—the symbolic axis uniting earth and cosmos.",
            "Rumi's timeless poetry remains among the most widely read verse across cultures and languages today."
        ),
        colorSymbolism = listOf(
            ColorMeaning("Tennure Ivory", 0xFFFAF4EA, "Purity of quiet ego-free devotion"),
            ColorMeaning("Anatolian Teal", 0xFF1F6A73, "Serene spiritual contemplation"),
            ColorMeaning("Sikke Ochre", 0xFFC29054, "Grounding humility & warmth")
        ),
        tags = listOf("turkey", "middle east", "rumi", "ceremony", "music", "peace", "unesco", "global"),
        relatedIds = listOf("nazar", "hamsa", "persian_carpet", "nowruz"),
        accentHex = 0xFF1F6A73,
        secondaryAccentHex = 0xFFC29054,
        unescoOrStatus = "UNESCO Intangible Cultural Heritage (2008)"
    ),
    HeritageItem(
        id = "olympic_flame",
        title = "Olympic Flame & Olive Branch",
        nativeOrAltName = "Olympiakí Flóga (Ολυμπιακή Φλόγα)",
        pronunciation = "oh-LIM-pik FLAYM",
        category = Category.SYMBOL,
        region = Region.EUROPE,
        origin = "Olympia, Greece",
        eraLabel = "c. 776 BCE (Modern Relay 1936)",
        sortYear = -776,
        shortTagline = "Sunlight-kindled torch uniting nations in peace & fair play",
        coreMeaning = "Kindled cleanly by parabolic mirrors focusing pure sunlight inside ancient Olympia, the Olympic Flame symbolizes continuity between antiquity and today—carrying wishes of peace, friendship, and excellence across every continent.",
        historicalContext = "In ancient Greece, a sacred Olympic Truce (Ekecheiria) paused regional conflicts so athletes and poets could travel safely to Olympia. Together with the evergreen olive branch, the flame endures as humanity's brightest sporting emblem of peaceful goodwill.",
        traditionsAndUsage = "Months before every Summer and Winter Games, runners pass the flame hand-to-hand across mountain passes, oceans, and cities before lighting the central stadium cauldron.",
        funFacts = listOf(
            "Every Olympic torch relay begins strictly at ancient Olympia using only concentrated sunlight—never artificial lighters.",
            "In antiquity, winners received simple olive branches cut with a golden knife from a sacred tree near the Temple of Zeus.",
            "The iconic five interlocking rings symbolize the union of five inhabited continents meeting in fellowship."
        ),
        colorSymbolism = listOf(
            ColorMeaning("Solar Flame", 0xFFF39C12, "Light of shared human excellence"),
            ColorMeaning("Olive Sage", 0xFF568259, "Ancient truce & enduring peace"),
            ColorMeaning("Aegean Blue", 0xFF1E568E, "Skies over Olympia & global unity")
        ),
        tags = listOf("greece", "europe", "olympics", "peace", "flame", "sport", "global"),
        relatedIds = listOf("laurel_wreath", "ouroboros", "venetian_mask", "nazar"),
        accentHex = 0xFF1E568E,
        secondaryAccentHex = 0xFFF39C12
    ),
    HeritageItem(
        id = "pyramids_giza",
        title = "Pyramids of Giza & Nile Heritage",
        nativeOrAltName = "Al-Ahrām (الأهرامات)",
        pronunciation = "GEE-zah",
        category = Category.HERITAGE,
        region = Region.AFRICA,
        origin = "Giza & Cairo, Egypt",
        eraLabel = "c. 2560 BCE (Old Kingdom)",
        sortYear = -2560,
        shortTagline = "Astronomically aligned limestone marvels enduring 4,500 years",
        coreMeaning = "Rising serenely beside the sunlit desert plateau overlooking the fertile Nile, the Great Pyramids of Giza celebrate human ingenuity, celestial geometry, and timeless aspiration reaching toward the stars.",
        historicalContext = "Commissioned by Fourth Dynasty pharaohs Khufu, Khafre, and Menkaure, the Great Pyramid stood as the tallest human-made structure on Earth for nearly 3,800 years. Archaeological villages nearby reveal skilled stone masons, bakers, architects, and doctors collaborating in organized communities.",
        traditionsAndUsage = "Aligned remarkably close to true cardinal North, the Giza plateau welcomes scholars, travelers, and Egyptians alike—linking ancient hieroglyphic memory with contemporary Cairo.",
        funFacts = listOf(
            "Originally encased in gleaming polished white Tura limestone, the pyramids shone brightly like sun-mirrors across the Nile valley.",
            "Over 2.3 million precisely fitted limestone and granite blocks compose the Great Pyramid of Khufu.",
            "It is the only surviving wonder among the classical Seven Wonders of the Ancient World."
        ),
        colorSymbolism = listOf(
            ColorMeaning("Desert Limestone", 0xFFD9B073, "Warm Giza plateau sandstone"),
            ColorMeaning("Nile Sapphire", 0xFF1D4E78, "Life-giving river horizon"),
            ColorMeaning("Solar Gold", 0xFFE5B34A, "Benben pyramidion capstone dawn")
        ),
        tags = listOf("egypt", "africa", "architecture", "pyramid", "unesco", "nile", "global"),
        relatedIds = listOf("ankh", "eye_of_horus", "scarab", "brihadeeswarar"),
        accentHex = 0xFFC49245,
        secondaryAccentHex = 0xFF1D4E78,
        unescoOrStatus = "UNESCO World Heritage Site (1979)"
    ),
    HeritageItem(
        id = "viking_knotwork",
        title = "Nordic Runestone & Knotwork",
        nativeOrAltName = "Runsten / Urnes Interlace",
        pronunciation = "ROON-stohn",
        category = Category.SYMBOL,
        region = Region.EUROPE,
        origin = "Norway, Sweden & Scandinavia",
        eraLabel = "c. 800 CE (Viking Age)",
        sortYear = 800,
        shortTagline = "Carved granite ribbons honoring voyagers, poets & kinship",
        coreMeaning = "Flowing seamlessly into graceful looping bands etched across weathered northern granite and stave-church timbers, Nordic knotwork and runes preserve stories of seafaring courage, family memory, and harmony with rugged fjords.",
        historicalContext = "Using the angular Elder and Younger Futhark alphabets—carved straight so strokes followed wooden grain—Scandinavian artisans raised thousands of painted memorial runestones across Sweden, Norway, and Denmark.",
        traditionsAndUsage = "Echoes of intertwined Norse woodwork still grace Norway's medieval Borgund and Urnes stave churches, silver heritage jewelry, knit wool sweaters, and Scandinavian design simplicity.",
        funFacts = listOf(
            "Contrary to weathered grey stone today, original Viking-age runestones were brightly painted in vivid ochre, red, and blue pigments.",
            "Over 2,500 ancient runestones remain standing outdoors across Sweden alone.",
            "Norway's Urnes Stave Church (c. 1130 CE) is a UNESCO World Heritage treasure carved entirely from pine without steel nails."
        ),
        colorSymbolism = listOf(
            ColorMeaning("Fjord Slate", 0xFF2E4759, "Deep northern coastal stone"),
            ColorMeaning("Runestone Ochre", 0xFFC4643E, "Original painted iron-oxide ink"),
            ColorMeaning("Pine Timber", 0xFFB08454, "Warm carved stave-church heritage")
        ),
        tags = listOf("norway", "scandinavia", "europe", "nordic", "knot", "runes", "global"),
        relatedIds = listOf("triquetra", "tree_of_life", "tartan", "ouroboros"),
        accentHex = 0xFF2E4759,
        secondaryAccentHex = 0xFFC4643E
    )
)
