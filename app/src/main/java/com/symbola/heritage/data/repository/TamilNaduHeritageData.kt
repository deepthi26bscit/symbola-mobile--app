package com.symbola.heritage.data.repository

import com.symbola.heritage.data.model.Category
import com.symbola.heritage.data.model.ColorMeaning
import com.symbola.heritage.data.model.HeritageItem
import com.symbola.heritage.data.model.Region

/**
 * Curated Tamil Nadu Heritage collection spanning Chola & Pandya temples,
 * harvest & city festivals, traditional arts & silk weaving, coastal/vernacular
 * architecture, and classic Tamil cultural symbols.
 */
internal val tamilNaduHeritageItems: List<HeritageItem> = listOf(
    // --- TEMPLES ---
    HeritageItem(
        id = "brihadeeswarar",
        title = "Brihadeeswarar Temple",
        nativeOrAltName = "Peruvudaiyar Kovil (பெருவுடையார் கோவில்)",
        pronunciation = "bree-hah-DEESH-wah-rar",
        category = Category.HERITAGE,
        region = Region.ASIA,
        origin = "Thanjavur, Tamil Nadu",
        eraLabel = "1010 CE (Chola Dynasty)",
        sortYear = 1010,
        shortTagline = "Granite Chola masterpiece soaring 66 meters skyward",
        coreMeaning = "Commissioned by Chola Emperor Rajaraja I, Brihadeeswarar Temple celebrates architectural harmony, engineering genius, and timeless devotion—rising gracefully from interlocking granite blocks fitted without mortar.",
        historicalContext = "Completed around 1010 CE and inscribed among UNESCO's Great Living Chola Temples, its hollow pyramidal vimana tower is crowned by a massive carved granite cupola (shikharam) traditionally believed to weigh nearly 80 tons. Walls preserve exquisite Chola frescoes, bronze patronage records, and carved classical Bharatanatyam karanas.",
        traditionsAndUsage = "Daily temple rituals, classical Carnatic music festivals, Maha Shivaratri gatherings, and seasonal Chola heritage commemorations keep the courtyard alive with nadaswaram melodies, floral lamps, and scholarly tours.",
        funFacts = listOf(
            "Over 130,000 tons of granite were transported from quarries dozens of kilometers away despite Thanjavur lying on an alluvial plain.",
            "Engineers likely hauled the massive cupola stone up an inclined earthen ramp extending several kilometers.",
            "Together with Gangaikonda Cholapuram and Airavatesvara (Darasuram), it forms UNESCO's 'Great Living Chola Temples' ensemble."
        ),
        colorSymbolism = listOf(
            ColorMeaning("Chola Granite", 0xFF9C784E, "Monumental sunlit sandstone & stone"),
            ColorMeaning("Kalasam Gold", 0xFFE5B34A, "Gilded spire crowning the vimana"),
            ColorMeaning("Temple Vermilion", 0xFF9E3E2A, "Sacred ceremonial ochre accents")
        ),
        tags = listOf("tamil nadu", "tamil", "india", "temple", "chola", "thanjavur", "unesco", "architecture"),
        relatedIds = listOf("meenakshi_temple", "yazhi", "mahabalipuram", "tanjore_paint"),
        accentHex = 0xFF9C784E,
        secondaryAccentHex = 0xFF7B2C1C,
        unescoOrStatus = "UNESCO World Heritage Site (1987)"
    ),
    HeritageItem(
        id = "meenakshi_temple",
        title = "Meenakshi Amman Temple",
        nativeOrAltName = "Arulmigu Meenakshi Sundareswarar (மதுரை மீனாட்சி அம்மன் கோவில்)",
        pronunciation = "mee-NAHK-shee",
        category = Category.HERITAGE,
        region = Region.ASIA,
        origin = "Madurai, Tamil Nadu",
        eraLabel = "c. 6th Century BCE (17th c. Gopurams)",
        sortYear = 1623,
        shortTagline = "Vibrant gateway towers framing the heart of ancient Madurai",
        coreMeaning = "Anchoring the 2,500-year-old lotus-planned city of Madurai along the Vaigai River, Meenakshi Amman Temple embodies living Tamil devotion, communal storytelling, and exuberant sculpted color.",
        historicalContext = "Mentioned in ancient Sangam literature and expanded dramatically during the Nayak dynasty (16th–17th centuries CE), the complex encompasses 14 towering gopurams (gateway towers)—the tallest rising nearly 52 meters—adorned with thousands of richly painted stucco sculptures, alongside the Golden Lotus Tank and the legendary Thousand-Pillar Hall.",
        traditionsAndUsage = "Pilgrims, poets, and musicians gather daily amid jasmine garlands, carved musical pillars that chime distinct notes when tapped gently, and radiant lantern processions climaxing each spring during Chithirai Thiruvizha.",
        funFacts = listOf(
            "Madurai's historic street grid radiates outward around the temple in concentric square rings patterned like a blooming lotus.",
            "The famed Hall of Thousand Pillars actually holds 985 intricately carved columns depicting deities, dancers, and mythic Yazhis.",
            "Restorers periodically repaint every gopuram sculpture in vibrant traditional mineral hues to preserve heritage storytelling."
        ),
        colorSymbolism = listOf(
            ColorMeaning("Gopuram Turquoise", 0xFF1F7A82, "Vibrant painted celestial guardians"),
            ColorMeaning("Marigold Saffron", 0xFFE59528, "Warm Madurai dawn light"),
            ColorMeaning("Lotus Magenta", 0xFFA63458, "Celebration & reverence for Meenakshi"),
            ColorMeaning("Golden Lotus", 0xFFE5B959, "Porthamarai Kulam sacred tank")
        ),
        tags = listOf("tamil nadu", "tamil", "india", "temple", "madurai", "gopuram", "yazhi", "architecture"),
        relatedIds = listOf("brihadeeswarar", "chithirai", "yazhi", "vilakku"),
        accentHex = 0xFFA63458,
        secondaryAccentHex = 0xFF1F7A82
    ),

    // --- FESTIVALS ---
    HeritageItem(
        id = "pongal",
        title = "Thai Pongal Harvest Festival",
        nativeOrAltName = "Pongal (தைப் பொங்கல்)",
        pronunciation = "POHNG-gal",
        category = Category.TRADITION,
        region = Region.ASIA,
        origin = "Tamil Nadu, India & Global Tamil Diaspora",
        eraLabel = "Over 2,000 Years (Sangam Era)",
        sortYear = -200,
        shortTagline = "Boiling fresh rice milk to thank the sun, earth & cattle",
        coreMeaning = "Celebrated across four joyous days every January, Pongal expresses heartfelt gratitude to Surya (the Sun), fertile land, monsoon rains, and gentle farm cattle. As the clay pot boils over, families cheer 'Pongalo Pongal!'—wishing overflowing abundance and harmony.",
        historicalContext = "Rooted in ancient Tamil agrarian thanksgiving referenced in Sangam classics and medieval Chola inscriptions, Pongal aligns with the sun's northward journey (Uttarayana), ushering in the auspicious Tamil month of Thai.",
        traditionsAndUsage = "Day 1 (Bhogi) cleanses homes for fresh starts; Day 2 (Thai Pongal) dresses courtyards in vibrant pulli kolams, ties fresh sugarcane stalks around clay pots, and cooks sweet sakkarai pongal with jaggery, cardamom, and ghee; Day 3 (Mattu Pongal) honors cattle with painted horns, bells, and garlands; Day 4 (Kaanum Pongal) brings families together for joyful reunions.",
        funFacts = listOf(
            "In Tamil, 'pongal' literally means 'to boil over' or 'overflow'—a joyful wish for shared prosperity.",
            "Outdoor courtyards feature fresh turmeric plants tied right around the earthen pot's neck.",
            "The Tamil proverb 'Thai pirandhal vazhi pirakkum' declares: 'With the birth of Thai, new pathways open.'"
        ),
        colorSymbolism = listOf(
            ColorMeaning("Turmeric Gold", 0xFFE3A824, "Fresh harvest & auspicious warmth"),
            ColorMeaning("Terracotta Clay", 0xFFB8522E, "Hand-thrown ceremonial Pongal pot"),
            ColorMeaning("Sugarcane Emerald", 0xFF3E7D44, "Sweet abundance & verdant fields"),
            ColorMeaning("Rice Flour", 0xFFFAF5EA, "Dawn threshold kolam hospitality")
        ),
        tags = listOf("tamil nadu", "tamil", "india", "festival", "harvest", "pongal", "kolam", "sun"),
        relatedIds = listOf("kolam_star", "vilakku", "diwali", "chithirai"),
        accentHex = 0xFFD9821E,
        secondaryAccentHex = 0xFF3E7D44,
        seasonOrTiming = "January 14 – January 17 (Month of Thai)"
    ),
    HeritageItem(
        id = "chithirai",
        title = "Chithirai Thiruvizha",
        nativeOrAltName = "Madurai Chithirai Festival (சித்திரை திருவிழா)",
        pronunciation = "CHIH-thih-rai thee-roo-vee-ZHAH",
        category = Category.TRADITION,
        region = Region.ASIA,
        origin = "Madurai, Tamil Nadu",
        eraLabel = "c. 17th Century CE",
        sortYear = 1650,
        shortTagline = "Grand spring pageant uniting Madurai's temples & riverbanks",
        coreMeaning = "One of South India's largest and most vibrant cultural celebrations, Chithirai Thiruvizha weaves together divine wedding theater, towering wooden temple chariots, and joyous communal unity along the Vaigai River.",
        historicalContext = "Synthesized creatively during the reign of Madurai's ruler Tirumala Nayaka in the 17th century, the month-long festival harmonizes Shaiva and Vaishnava heritage—uniting the celestial wedding of Meenakshi and Sundareswarar with Lord Kallazhagar's radiant river crossing.",
        traditionsAndUsage = "Millions line Madurai's lantern-bright streets wearing jasmine strands and festive silks, distributing cool buttermilk (neer mor) and spiced water (panagam) freely to neighbors and pilgrims beneath towering flower-garlanded chariots (ther).",
        funFacts = listOf(
            "Over a million devotees gather along the sandy bed of the Vaigai River to witness Kallazhagar's ceremonial arrival.",
            "Volunteers from every walk of life hand out chilled sweet drinks and food along the entire route as selfless hospitality.",
            "Massive silk umbrellas and ornate wooden temple cars are hand-decorated with fresh roses, jasmine, and banana stems."
        ),
        colorSymbolism = listOf(
            ColorMeaning("Chariot Vermilion", 0xFFB8322C, "Radiant festive silk canopies"),
            ColorMeaning("Jasmine White", 0xFFF7F2E8, "Fragrant garlands across Madurai"),
            ColorMeaning("Vaigai Gold", 0xFFE5B34A, "Gilded temple umbrellas & dawn glow")
        ),
        tags = listOf("tamil nadu", "tamil", "india", "festival", "madurai", "chariot", "spring", "community"),
        relatedIds = listOf("meenakshi_temple", "pongal", "vilakku", "bharatanatyam_mudra"),
        accentHex = 0xFFB8322C,
        secondaryAccentHex = 0xFFE5B34A,
        seasonOrTiming = "April – May (Tamil Month of Chithirai)"
    ),

    // --- TRADITIONAL ARTS ---
    HeritageItem(
        id = "tanjore_paint",
        title = "Thanjavur Gold-Leaf Painting",
        nativeOrAltName = "Tanjore Oviyam (தஞ்சாவூர் ஓவியம்)",
        pronunciation = "THAN-jah-voor",
        category = Category.HERITAGE,
        region = Region.ASIA,
        origin = "Thanjavur, Tamil Nadu",
        eraLabel = "c. 16th Century CE",
        sortYear = 1580,
        shortTagline = "Luminous panel icons inlaid with 22-karat gold foil & gems",
        coreMeaning = "Celebrated for unmistakable radiance, rich mineral pigments, and delicate raised gesso relief work, Thanjavur paintings transform wooden panels into glowing heirloom windows of devotion and royal Tamil artistry.",
        historicalContext = "Flourishing under Nayak and Maratha court patronage in Thanjavur from the 16th century onward, artisans blended classical Chola mural poise with embossed chalk paste (muck), uncut Jaipur glass stones, and shimmering pounded gold leaf.",
        traditionsAndUsage = "Artists stretch fine cotton cloth across seasoned jackfruit wood, build three-dimensional arches and crowns using limestone paste and tamarind gum, press real gold foil delicately by brush, and paint serene figures in deep crimson, lapis blue, and forest emerald.",
        funFacts = listOf(
            "Authentic Thanjavur painting earned a Geographical Indication (GI) tag protecting master families of Thanjavur and nearby towns.",
            "Because genuine gold leaf gleams cleanly even in dim oil-lamp rooms, historic halls glowed warmly at dusk without electricity.",
            "Completing a single intricate heirloom panel can take skilled artists three weeks to several months."
        ),
        colorSymbolism = listOf(
            ColorMeaning("22K Gold Foil", 0xFFE5B959, "Radiant divine aura & permanence"),
            ColorMeaning("Cinnabar Red", 0xFF9E2B25, "Warm regal velvet curtain drapes"),
            ColorMeaning("Emerald Green", 0xFF1F6E52, "Luminous gem inlay & serenity"),
            ColorMeaning("Peacock Blue", 0xFF1C4E78, "Deep devotional contrast")
        ),
        tags = listOf("tamil nadu", "tamil", "india", "art", "painting", "gold", "thanjavur", "craft"),
        relatedIds = listOf("brihadeeswarar", "kancheevaram", "vilakku", "annapakshi"),
        accentHex = 0xFF9E2B25,
        secondaryAccentHex = 0xFFE5B959
    ),
    HeritageItem(
        id = "kancheevaram",
        title = "Kanchipuram Silk Weaving",
        nativeOrAltName = "Kanjeevaram Pattu (காஞ்சிபுரம் பட்டு)",
        pronunciation = "KAHN-jee-vah-ram",
        category = Category.HERITAGE,
        region = Region.ASIA,
        origin = "Kanchipuram, Tamil Nadu",
        eraLabel = "Over 400 Years",
        sortYear = 1600,
        shortTagline = "Handwoven mulberry silk & pure zari inspired by temple carvings",
        coreMeaning = "Revered as the 'Queen of Silks,' a Kanchipuram sari weaves architectural majesty directly into lustrous three-ply mulberry silk—mirroring Chola temple borders, peacocks, swans, and sacred lotus vines in gleaming gold zari.",
        historicalContext = "Crafted on pit handlooms by hereditary weaving communities in the temple town of Kanchipuram, master weavers perfected the signature 'korvai' technique—seamlessly interlocking contrasting solid borders onto the main body using three shuttles working in unison.",
        traditionsAndUsage = "Cherished across generations as treasured wedding heirlooms and Bharatanatyam recital attire, authentic Kanjeevaram saris carry motifs lifted straight from temple stonework: yazhis, mayura peacocks, annapakshi swans, rudraksham beads, and mango paisleys.",
        funFacts = listOf(
            "An authentic handwoven Kanchipuram border is so tightly interlocked by two weavers that the silk will tear before the joint unravels.",
            "Traditional silver zari threads are dipped gently in pure gold to achieve warm luminous luster lasting decades.",
            "Awarded Geographical Indication (GI) protection, a heavily patterned bridal sari can require over 20 days of patient handloom work."
        ),
        colorSymbolism = listOf(
            ColorMeaning("Temple Maroon", 0xFF8C2032, "Classic auspicious bridal hue"),
            ColorMeaning("Pure Zari Gold", 0xFFDDA834, "Heirloom temple-border gleam"),
            ColorMeaning("Mayura Teal", 0xFF1A6B73, "Vibrant peacock contrast pallu")
        ),
        tags = listOf("tamil nadu", "tamil", "india", "art", "silk", "textile", "weaving", "craft"),
        relatedIds = listOf("bharatanatyam_mudra", "tanjore_paint", "peacock_mayura", "kente"),
        accentHex = 0xFF8C2032,
        secondaryAccentHex = 0xFFDDA834
    ),

    // --- ARCHITECTURE ---
    HeritageItem(
        id = "mahabalipuram",
        title = "Mahabalipuram Shore Temple",
        nativeOrAltName = "Mamallapuram (மாமல்லபுரம் கடற்கரைக் கோவில்)",
        pronunciation = "mah-hah-bah-lee-POO-ram",
        category = Category.HERITAGE,
        region = Region.ASIA,
        origin = "Chengalpattu Coast, Tamil Nadu",
        eraLabel = "c. 700 CE (Pallava Dynasty)",
        sortYear = 700,
        shortTagline = "Twin granite spires sculpted beside Bay of Bengal surf",
        coreMeaning = "Standing resilient against salt spray for over 1,300 years, Mahabalipuram's Shore Temple and rock-cut monolithic Pancha Rathas mark the poetic dawn of Dravidian stone architecture in South India.",
        historicalContext = "Built under Pallava King Narasimhavarman II (Rajasimha) along an ancient bustling port trading with Rome, Southeast Asia, and China, artisans transitioned from excavating cave shrines into sculpting soaring free-standing granite temples and the massive 'Descent of the Ganges' open-air bas-relief.",
        traditionsAndUsage = "Every winter, the Mamallapuram Dance Festival fills the open coastal courtyard with classical Bharatanatyam, Odissi, and Kathakalis silhouetted beneath softly lit stone towers—uniting living performance with ancient sculpture.",
        funFacts = listOf(
            "Inscribed as a UNESCO World Heritage Site in 1984, the monument group includes over 40 distinct rock-cut sanctuaries.",
            "The surrounding carved stone bull (Nandi) wall shields the inner sanctum gracefully from monsoon tides.",
            "Even the 2004 Indian Ocean tsunami uncovered submerged sculpted shoreline boulders echoing local legend."
        ),
        colorSymbolism = listOf(
            ColorMeaning("Coastal Granite", 0xFFC29F74, "Sun-weathered salt-kissed stone"),
            ColorMeaning("Bay Indigo", 0xFF1D4E6E, "Endless horizon of the Bay of Bengal"),
            ColorMeaning("Seafoam Ivory", 0xFFF2ECE1, "Rolling surf meeting ancient walls")
        ),
        tags = listOf("tamil nadu", "tamil", "india", "architecture", "unesco", "temple", "pallava", "coast"),
        relatedIds = listOf("brihadeeswarar", "yazhi", "chettinad", "meenakshi_temple"),
        accentHex = 0xFF1D4E6E,
        secondaryAccentHex = 0xFFC29F74,
        unescoOrStatus = "UNESCO World Heritage Site (1984)"
    ),
    HeritageItem(
        id = "chettinad",
        title = "Chettinad Mansions & Athangudi Tiles",
        nativeOrAltName = "Chettinad Veedu (செட்டிநாடு வீடு & ஆத்தங்குடி ஓடு)",
        pronunciation = "CHET-tee-nahd",
        category = Category.HERITAGE,
        region = Region.ASIA,
        origin = "Karaikudi & Sivaganga, Tamil Nadu",
        eraLabel = "c. 1850 CE",
        sortYear = 1850,
        shortTagline = "Sunlit pillared courtyards & hand-poured floral cement tiles",
        coreMeaning = "Designed gracefully for hospitality, rainwater harvesting, and natural cross-ventilation across Tamil Nadu's warm plains, Chettinad mansions blend Burma teak pillars, lime-egg-white polished walls, and jewel-like Athangudi floor tiles.",
        historicalContext = "Built by merchant families of the Nagarathar community in Karaikudi and surrounding villages, these palatial homes feature long axial courtyards (mutram) linking street porches to grand banquet halls where entire communities celebrated weddings together.",
        traditionsAndUsage = "In the village of Athangudi, master makers still pour natural mineral oxides into glass-framed brass stencils by hand, curing each tile in water baths so it stays blissfully cool beneath bare feet—zero industrial kilns required.",
        funFacts = listOf(
            "Traditional Chettinad walls were buffed with sea-shell lime, egg white, and gallnut paste until they gleamed softly like marble.",
            "Sloped terracotta courtyard roofs guide every drop of monsoon rain straight into underground storage tanks.",
            "Over 10,000 historic mansions and heritage townhouses dot the peaceful 75-village Chettinad region."
        ),
        colorSymbolism = listOf(
            ColorMeaning("Athangudi Terracotta", 0xFFAA3E2C, "Handmade floral oxide tile pigment"),
            ColorMeaning("Burma Teak", 0xFF5A3722, "Hand-carved entrance colonnades"),
            ColorMeaning("Mustard Ochre", 0xFFD49B34, "Warm geometric courtyard borders"),
            ColorMeaning("Cool Slate", 0xFF3E4E5E, "Shaded breezy stone verandas")
        ),
        tags = listOf("tamil nadu", "tamil", "india", "architecture", "tiles", "athangudi", "craft", "heritage"),
        relatedIds = listOf("mahabalipuram", "brihadeeswarar", "zellige", "kyoto_machiya"),
        accentHex = 0xFFAA3E2C,
        secondaryAccentHex = 0xFFD49B34
    ),

    // --- TAMIL CULTURAL SYMBOL ---
    HeritageItem(
        id = "annapakshi",
        title = "Annapakshi (Sacred Swan)",
        nativeOrAltName = "Annam / Annapakshi (அன்னபக்ஷி)",
        pronunciation = "ahn-nah-PAHK-shee",
        category = Category.SYMBOL,
        region = Region.ASIA,
        origin = "Tamil Nadu, India",
        eraLabel = "c. 6th Century CE",
        sortYear = 600,
        shortTagline = "Mythic Tamil swan symbolizing discernment, wisdom & grace",
        coreMeaning = "Revered in classical Tamil art and legend, the Annapakshi is a graceful celestial swan celebrated for the mythical gift of separating pure milk from water—serving as an enduring metaphor for discerning truth from illusion and walking gently through life.",
        historicalContext = "Flourishing across Chola bronze lamps, Pallava stone friezes, wooden temple doorways, and Kanchipuram zari borders, the Annapakshi pairs regal curved wings with swirling foliate tail plumes echoing eternal flourishing nature.",
        traditionsAndUsage = "Perched atop authentic Nachiarkoil Kuthu Vilakku brass lamps, woven proudly along bridal Kanchipuram saris, and framed across Thanjavur woodwork, the Annapakshi blesses new ventures, scholars, and artistic recitals with quiet clarity.",
        funFacts = listOf(
            "In Tamil literary tradition, poets compare wise thinkers to swans who embrace truth gracefully while letting falsehood drift away.",
            "Authentic Kanchipuram 'Annam' sari motifs remain one of the most treasured bridal weaves in South India.",
            "The soaring curved beak and ornate tail plume merge bird elegance with stylized botanical lotus vines."
        ),
        colorSymbolism = listOf(
            ColorMeaning("Swan Ivory", 0xFFF7F2E8, "Pure clarity & truthful discernment"),
            ColorMeaning("Lamp Brass", 0xFFE0B04A, "Luminous temple finial gleam"),
            ColorMeaning("Silk Maroon", 0xFF8C2032, "Woven Kanjeevaram heritage backdrop")
        ),
        tags = listOf("tamil nadu", "tamil", "india", "symbol", "swan", "wisdom", "discernment", "vilakku"),
        relatedIds = listOf("vilakku", "kancheevaram", "yazhi", "bharatanatyam_mudra"),
        accentHex = 0xFFC48F2A,
        secondaryAccentHex = 0xFF8C2032
    )
)
