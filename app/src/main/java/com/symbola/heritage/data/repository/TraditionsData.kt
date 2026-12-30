package com.symbola.heritage.data.repository

import com.symbola.heritage.data.model.Category
import com.symbola.heritage.data.model.ColorMeaning
import com.symbola.heritage.data.model.HeritageItem
import com.symbola.heritage.data.model.Region

internal val traditionItems: List<HeritageItem> = listOf(
    HeritageItem(
        id = "diwali",
        title = "Diwali (Deepavali)",
        nativeOrAltName = "Festival of Lights (दीपावली)",
        pronunciation = "dee-VAH-lee",
        category = Category.TRADITION,
        region = Region.ASIA,
        origin = "India & South Asia",
        eraLabel = "Over 2,500 Years",
        sortYear = -500,
        shortTagline = "Rows of clay lamps welcoming light over shadow",
        coreMeaning = "Celebrated across five radiant days by Hindu, Jain, Sikh, and many Buddhist communities, Diwali honors the triumph of light over darkness, knowledge over ignorance, and compassion over despair.",
        historicalContext = "Its Sanskrit root 'Deepavali' means 'row of lighted lamps.' Traditions recall varied cherished stories: the return of Rama, Sita, and Lakshmana to Ayodhya; Lord Mahavira's attainment of liberation; and Guru Hargobind Ji's release symbolizing freedom and solidarity (Bandi Chhor Divas).",
        traditionsAndUsage = "Families cleanse homes, draw intricate floral rangolis, light hand-molded earthen diyas filled with sesame oil or ghee, exchange handmade sweets (mithai), wear festive silk attire, and gather for warm evening prayers and music.",
        funFacts = listOf(
            "In Varanasi, Dev Deepavali illuminates more than a million earthen lamps along the river ghats beneath the full moon.",
            "South Indian households traditionally begin Diwali morning with a restorative warm sesame-oil bath before sunrise.",
            "Diwali also marks the start of the traditional financial New Year for many merchant families."
        ),
        colorSymbolism = listOf(
            ColorMeaning("Diya Amber", 0xFFE39B28, "Warm glow of hope & wisdom"),
            ColorMeaning("Marigold", 0xFFD96D1E, "Auspicious welcome & festivity"),
            ColorMeaning("Royal Magenta", 0xFF9C2C55, "Celebration, joy & prosperity")
        ),
        tags = listOf("india", "festival", "lights", "diya", "rangoli", "autumn", "sweets"),
        relatedIds = listOf("kolam_star", "lotus", "holi", "mid_autumn"),
        accentHex = 0xFFD9821E,
        secondaryAccentHex = 0xFF9C2C55,
        seasonOrTiming = "October – November (Kartik Amavasya)"
    ),
    HeritageItem(
        id = "hanami",
        title = "Hanami Cherry Viewing",
        nativeOrAltName = "Hanami (花見)",
        pronunciation = "hah-NAH-mee",
        category = Category.TRADITION,
        region = Region.ASIA,
        origin = "Japan",
        eraLabel = "c. 710 CE (Nara Period)",
        sortYear = 710,
        shortTagline = "Gathering beneath fleeting spring blossoms",
        coreMeaning = "Hanami celebrates 'mono no aware'—the tender awareness that life's most radiant moments are brief. By pausing together beneath clouds of cherry blossoms (sakura), communities welcome spring and savor shared presence.",
        historicalContext = "Early Nara-period aristocrats originally admired plum blossoms (ume), inspired by Tang-dynasty poetry. By the Heian period, cherry blossoms captivated the imperial court, and farmers simultaneously read sakura bloom timing as an auspicious signal to plant rice seedlings.",
        traditionsAndUsage = "Friends, families, and colleagues spread picnic sheets beneath park canopies from Okinawa to Hokkaido, sharing seasonal bento boxes, sakura mochi wrapped in salted leaves, and warm tea. After dusk, illuminated lanterns turn parks into glowing 'yozakura' (night sakura) gardens.",
        funFacts = listOf(
            "Japan's meteorological agencies publish an annual 'sakura front' forecast tracking the northward bloom wave across islands.",
            "Sakura flowers typically peak for only about one week before drifting gently to the ground like pink snow.",
            "Hanami inspired Washington D.C.'s famous Tidal Basin cherry trees, gifted by Tokyo Mayor Yukio Ozaki in 1912."
        ),
        colorSymbolism = listOf(
            ColorMeaning("Sakura Blush", 0xFFE5A4B4, "Gentle renewal & fleeting beauty"),
            ColorMeaning("Indigo Dusk", 0xFF283A52, "Quiet lantern-lit yozakura nights"),
            ColorMeaning("Matcha Green", 0xFF5D7A4C, "Spring vitality & tea gatherings")
        ),
        tags = listOf("japan", "spring", "sakura", "nature", "picnic", "festival", "impermanence"),
        relatedIds = listOf("torii", "tea_ceremony", "enso", "songkran"),
        accentHex = 0xFFD27B93,
        secondaryAccentHex = 0xFF283A52,
        seasonOrTiming = "Late March – Early May"
    ),
    HeritageItem(
        id = "dia_de_los_muertos",
        title = "Día de los Muertos",
        nativeOrAltName = "Day of the Dead",
        pronunciation = "DEE-ah deh lohs MWEHR-tohs",
        category = Category.TRADITION,
        region = Region.AMERICAS,
        origin = "Mexico",
        eraLabel = "Pre-Hispanic Roots (c. 1300 CE)",
        sortYear = 1300,
        shortTagline = "Vibrant reunion honoring beloved ancestors with love",
        coreMeaning = "Far from somber mourning, Día de los Muertos celebrates memory and ongoing kinship. Families welcome the spirits of departed loved ones home for a joyful night of storytelling, favorite meals, marigold scent, and music.",
        historicalContext = "Blending ancient Nahua, Maya, and Purépecha reverence for ancestors with Catholic All Saints' and All Souls' Day customs, the celebration honors death as a natural companion to life rather than a tragic ending.",
        traditionsAndUsage = "Households build multi-tiered ofrendas (altars) adorned with photographs, flickering candles, glowing orange cempasúchil (marigolds), cut tissue-paper banners (papel picado), pan de muerto sweet bread, and the favorite dishes of ancestors.",
        funFacts = listOf(
            "Bright cempasúchil marigolds are scattered into glowing petal pathways so spirits can follow their vivid color and fragrance home.",
            "Papel picado banners flutter gently in the breeze, symbolizing the delicate veil of air connecting worlds.",
            "UNESCO inscribed Mexico's Indigenous Festivity Dedicated to the Dead on its Intangible Heritage list."
        ),
        colorSymbolism = listOf(
            ColorMeaning("Cempasúchil Gold", 0xFFE38219, "Guiding sunlight for returning spirits"),
            ColorMeaning("Papel Magenta", 0xFFC2306E, "Joyful celebration of memory"),
            ColorMeaning("Nocturne Violet", 0xFF4F2F5E, "Sacred dignity of twilight vigils")
        ),
        tags = listOf("mexico", "ancestors", "marigold", "americas", "festival", "altar", "memory"),
        relatedIds = listOf("talavera", "chakana", "obon", "dreamcatcher"),
        accentHex = 0xFFE38219,
        secondaryAccentHex = 0xFF4F2F5E,
        seasonOrTiming = "November 1 – November 2",
        unescoOrStatus = "UNESCO Intangible Cultural Heritage (2008)"
    ),
    HeritageItem(
        id = "lunar_new_year",
        title = "Lunar New Year",
        nativeOrAltName = "Chūnjié (春節) / Seollal / Tết",
        pronunciation = "choon-JYEH",
        category = Category.TRADITION,
        region = Region.ASIA,
        origin = "China, Korea, Vietnam & East Asia",
        eraLabel = "Over 3,500 Years",
        sortYear = -1500,
        shortTagline = "Sweeping away the old to welcome spring reunion",
        coreMeaning = "Anchored by the first new moon of the lunisolar calendar, Lunar New Year celebrates family reunion, fresh beginnings, gratitude toward elders, and hopes for peaceful abundance in the coming zodiac year.",
        historicalContext = "Rooted in ancient Shang-dynasty harvest gratitude rituals, customs spread and blossomed into distinct national celebrations—China's Spring Festival (Chūnjié), Korea's Seollal, Vietnam's Tết Nguyên Đán, and Mongolia's Tsagaan Sar.",
        traditionsAndUsage = "Families sweep homes thoroughly before New Year's Eve, paste poetic red couplets on doorways, gather for auspicious reunion feasts (dumplings, sticky rice cakes, or bánh chưng), gift red envelopes (hongbao/lì xì) or silk pouches, and celebrate beneath glowing lantern processions and dragon dances.",
        funFacts = listOf(
            "Each year belongs to one of twelve zodiac animals rotating alongside five natural elements in a sixty-year cycle.",
            "In Vietnam, peach blossoms brighten northern homes while golden apricot blossoms herald Tết in the warm south.",
            "The festivities conclude 15 days later under the first full moon with the luminous Lantern Festival."
        ),
        colorSymbolism = listOf(
            ColorMeaning("Auspicious Red", 0xFFC0282A, "Joy, protection & welcoming warmth"),
            ColorMeaning("Imperial Gold", 0xFFD9A129, "Harvest abundance & shared prosperity"),
            ColorMeaning("Jade Green", 0xFF2D6E59, "Fresh spring vitality")
        ),
        tags = listOf("china", "korea", "vietnam", "new year", "family", "lanterns", "spring"),
        relatedIds = listOf("yin_yang", "mid_autumn", "diwali", "nowruz"),
        accentHex = 0xFFC0282A,
        secondaryAccentHex = 0xFFD9A129,
        seasonOrTiming = "Late January – February (First New Moon)"
    ),
    HeritageItem(
        id = "nowruz",
        title = "Nowruz (Persian New Year)",
        nativeOrAltName = "Nowrūz (نوروز)",
        pronunciation = "noh-ROOZ",
        category = Category.TRADITION,
        region = Region.MIDDLE_EAST,
        origin = "Iran, Central Asia & Caucasus",
        eraLabel = "Over 3,000 Years",
        sortYear = -1000,
        shortTagline = "Welcoming the exact second of the spring equinox",
        coreMeaning = "Translating to 'New Day,' Nowruz begins at the astronomical moment of the vernal equinox when day and night stand in perfect balance. It celebrates renewal, reconciliation, generosity, and the awakening earth.",
        historicalContext = "Rooted in ancient Zoroastrian heritage and honored across the Persian Empire, Nowruz transcends religious and linguistic borders—joyfully celebrated today from Iran and Afghanistan to Azerbaijan, Tajikistan, Uzbekistan, Kurdistan, and Parsi communities in India.",
        traditionsAndUsage = "Families arrange a poetic 'Haft-Seen' table displaying seven symbolic items starting with the Persian letter 'S' (such as sabzeh wheat sprouts for rebirth, samanu sweet pudding for strength, and seeb apples for health), visit elders, leap gently over small celebratory fires on Chaharshanbe Suri, and picnic outdoors on the 13th day (Sizdah Bedar).",
        funFacts = listOf(
            "Even the exact minute and second of the equinox is counted down live so families can celebrate simultaneously across time zones.",
            "On the 13th day, people release their sprouted sabzeh ribbons into running streams to return spring energy to nature.",
            "Over 300 million people worldwide observe Nowruz every March."
        ),
        colorSymbolism = listOf(
            ColorMeaning("Sprout Green", 0xFF3E7D4A, "Renewal of earth & living hope"),
            ColorMeaning("Saffron Gold", 0xFFD99824, "Warm sunlight & hospitality"),
            ColorMeaning("Turquoise", 0xFF288E96, "Clarity, peace & springtime skies")
        ),
        tags = listOf("iran", "middle east", "equinox", "spring", "new year", "persia", "haft-seen"),
        relatedIds = listOf("persian_carpet", "zellige", "scarab", "lunar_new_year"),
        accentHex = 0xFF3E7D4A,
        secondaryAccentHex = 0xFFD99824,
        seasonOrTiming = "March 20 – March 21 (Vernal Equinox)",
        unescoOrStatus = "UNESCO Intangible Cultural Heritage"
    ),
    HeritageItem(
        id = "inti_raymi",
        title = "Inti Raymi",
        nativeOrAltName = "Festival of the Sun (Quechua)",
        pronunciation = "IN-tee RY-mee",
        category = Category.TRADITION,
        region = Region.AMERICAS,
        origin = "Cusco, Peru (Inca Heritage)",
        eraLabel = "c. 1412 CE",
        sortYear = 1412,
        shortTagline = "Andean winter solstice tribute honoring the returning sun",
        coreMeaning = "Marking the Southern Hemisphere's winter solstice—the shortest day of the year—Inti Raymi gathers Andean communities in gratitude to Inti (the Sun) and Pachamama (Mother Earth), celebrating resilience and the renewal of agricultural cycles.",
        historicalContext = "Established during the reign of Inca emperor Pachacuti in Cusco, Inti Raymi was the grandest ceremony of the Tawantinsuyu empire. Revived in 1944 from historical chronicles and living Quechua oral memory, it draws tens of thousands back to the monumental stone terraces of Sacsayhuamán.",
        traditionsAndUsage = "Festivals unfold with vibrant woven processions, panpipe (zampoña) and drum ensembles, ceremonial offerings of golden chicha maize beverage, and dramatic Quechua blessings greeting the warming year ahead.",
        funFacts = listOf(
            "Because Cusco sits south of the equator, June 24 marks winter solstice—when the sun rests farthest north before turning homeward.",
            "Ancient Inca priests tracked the exact solstice angle using finely carved stone sundials called Intihuatana.",
            "The colorful Wiphala and rainbow Cusco banners flutter prominently throughout the celebration."
        ),
        colorSymbolism = listOf(
            ColorMeaning("Solar Gold", 0xFFD99A1E, "Radiance of Inti & sacred harvest"),
            ColorMeaning("Cochineal Red", 0xFFA22F32, "Strength & ancestral dignity"),
            ColorMeaning("Andean Indigo", 0xFF28436A, "High-altitude solstice sky")
        ),
        tags = listOf("peru", "inca", "solstice", "sun", "andes", "americas", "festival"),
        relatedIds = listOf("chakana", "dia_de_los_muertos", "nowruz", "timkat"),
        accentHex = 0xFFD99A1E,
        secondaryAccentHex = 0xFF6B3E52,
        seasonOrTiming = "June 24 (Southern Winter Solstice)"
    ),
    HeritageItem(
        id = "timkat",
        title = "Timkat",
        nativeOrAltName = "Ethiopian Epiphany (ጥምቀት)",
        pronunciation = "TIM-kaht",
        category = Category.TRADITION,
        region = Region.AFRICA,
        origin = "Ethiopia",
        eraLabel = "Over 1,500 Years",
        sortYear = 500,
        shortTagline = "Luminous candlelit processions celebrating living waters",
        coreMeaning = "Timkat is Ethiopia's most joyous three-day religious and cultural festival, honoring baptism, spiritual renewal, and communal unity around sacred waters accompanied by ancient liturgical chant and rhythmic drumming.",
        historicalContext = "Rooted in Ethiopia's centuries-old Orthodox Tewahedo heritage, priests gently carry reverently draped replicas of the Ark of the Covenant (Tabot) from local churches to nearby rivers or historic pools such as Fasilides' Bath in Gondar.",
        traditionsAndUsage = "Pilgrims dress in handwoven crisp white cotton shammas with vividly embroidered borders (tibeb). Overnight vigils glow with beeswax tapers, traditional kebero drums echo through dawn mist, and joyful singing accompanies the blessing of waters at sunrise.",
        funFacts = listOf(
            "Ethiopia follows its own ancient 13-month calendar, placing Timkat on Tir 11 (January 19 in Gregorian years, or January 20 in leap years).",
            "Every parish's ceremonial procession is preceded by ornate velvet umbrellas glimmering with gold embroidery.",
            "In Lalibela, processions wind dramatically between monumental 12th-century rock-hewn churches."
        ),
        colorSymbolism = listOf(
            ColorMeaning("Shamma White", 0xFFF7F3EC, "Purity, renewal & shared peace"),
            ColorMeaning("Umbrella Gold", 0xFFD19A2A, "Sacred dignity & sunlit processions"),
            ColorMeaning("Crimson Silk", 0xFF9F2C2A, "Vibrant heritage & devotion")
        ),
        tags = listOf("ethiopia", "africa", "festival", "water", "procession", "unity", "music"),
        relatedIds = listOf("songkran", "griot", "ankh", "diwali"),
        accentHex = 0xFF9F2C2A,
        secondaryAccentHex = 0xFFD19A2A,
        seasonOrTiming = "January 19 – January 20",
        unescoOrStatus = "UNESCO Intangible Cultural Heritage (2019)"
    ),
    HeritageItem(
        id = "holi",
        title = "Holi Festival of Colors",
        nativeOrAltName = "Holi / Phagwah (होली)",
        pronunciation = "HOH-lee",
        category = Category.TRADITION,
        region = Region.ASIA,
        origin = "India & Nepal",
        eraLabel = "c. 4th Century CE",
        sortYear = 400,
        shortTagline = "Spring bonfire & clouds of color dissolving social divides",
        coreMeaning = "Welcoming the warmth of spring and the blossoming of harvests, Holi celebrates forgiveness, equality, and uninhibited joy. Under drifting clouds of pigment (gulal), strangers and friends greet one another as equals.",
        historicalContext = "Old Sanskrit dramas and stone carvings already describe spring color festivities more than 1,600 years ago. The eve of Holi (Holika Dahan) centers on glowing bonfires symbolizing inner kindness outlasting arrogance, followed next morning by exuberant color play inspired by playful legends of Radha and Krishna.",
        traditionsAndUsage = "Communities prepare organic pigments from turmeric, hibiscus, beetroot, and palash blossoms. Homes share flaky sweet gujiya dumplings, cool spiced thandai drinks, and lively folk songs (dholak drums) welcoming the new season.",
        funFacts = listOf(
            "In Vrindavan and Barsana, weeks-long celebrations include Phoolon Ki Holi—showering joyous crowds purely with fragrant flower petals.",
            "In Punjab, Sikhs observe Hola Mohalla immediately afterward, highlighting martial artistry, music, and communal kitchens (langar).",
            "Traditional herbal tesu flower water naturally glows golden-orange and soothes skin."
        ),
        colorSymbolism = listOf(
            ColorMeaning("Palash Orange", 0xFFE36A1E, "Warm spring sunrise & zest"),
            ColorMeaning("Gulal Rose", 0xFFC93B6B, "Affection, friendship & laughter"),
            ColorMeaning("Turmeric Yellow", 0xFFE0B224, "Health, harvest & optimism"),
            ColorMeaning("Peacock Teal", 0xFF1F7A7A, "Harmony & renewing rains")
        ),
        tags = listOf("india", "nepal", "spring", "color", "festival", "community", "harvest"),
        relatedIds = listOf("diwali", "kolam_star", "songkran", "block_printing"),
        accentHex = 0xFFC93B6B,
        secondaryAccentHex = 0xFFE0B224,
        seasonOrTiming = "February – March (Phalguna Full Moon)"
    ),
    HeritageItem(
        id = "obon",
        title = "Obon Lantern Festival",
        nativeOrAltName = "Obon (お盆)",
        pronunciation = "oh-BOHN",
        category = Category.TRADITION,
        region = Region.ASIA,
        origin = "Japan",
        eraLabel = "Over 500 Years",
        sortYear = 1500,
        shortTagline = "Glowing river lanterns guiding ancestral spirits gently home",
        coreMeaning = "Obon is Japan's contemplative summer homecoming honoring ancestors. Families return to ancestral towns to tend memory, share quiet gratitude, dance beneath night lanterns, and wish peaceful farewells.",
        historicalContext = "Combining Buddhist expressions of filial gratitude with older Japanese folk reverence for ancestral spirits, Obon evolved over centuries into regional expressions—from Kyoto's luminous hillside bonfires (Gozan no Okuribi) to graceful riverside lantern releases (tōrō nagashi).",
        traditionsAndUsage = "Households light welcoming lanterns (mukaebi) at dusk, arrange small cucumber 'horses' and eggplant 'cows' symbolizing swift arrivals and unhurried departures, gather in joyful circles for Bon Odori folk dances, and float glowing paper lanterns down calm streams.",
        funFacts = listOf(
            "Tokushima's Awa Odori draws over a million visitors dancing in rhythmic summer troupes through lantern-lined streets.",
            "The Bon Odori circle welcomes everyone—no formal costume or experience is required to step into the rhythm.",
            "Many paper tōrō nagashi lanterns are crafted cleanly from biodegradable materials collected downstream afterward."
        ),
        colorSymbolism = listOf(
            ColorMeaning("Lantern Glow", 0xFFE8A438, "Gentle guidance for visiting spirits"),
            ColorMeaning("Indigo Yukata", 0xFF23395B, "Cool summer evening cotton"),
            ColorMeaning("Vermilion", 0xFFB83A2D, "Warm gratitude & celebration")
        ),
        tags = listOf("japan", "ancestors", "lanterns", "dance", "summer", "festival", "gratitude"),
        relatedIds = listOf("dia_de_los_muertos", "hanami", "torii", "mid_autumn"),
        accentHex = 0xFF23395B,
        secondaryAccentHex = 0xFFE8A438,
        seasonOrTiming = "Mid-August (or Mid-July in Eastern Japan)"
    ),
    HeritageItem(
        id = "mid_autumn",
        title = "Mid-Autumn Festival",
        nativeOrAltName = "Zhōngqiūjié (中秋節) / Chuseok / Tết Trung Thu",
        pronunciation = "johng-CHYOH-jeh",
        category = Category.TRADITION,
        region = Region.ASIA,
        origin = "China, Vietnam & Korea",
        eraLabel = "c. 1000 BCE",
        sortYear = -1000,
        shortTagline = "Mooncakes and glowing lanterns beneath the harvest moon",
        coreMeaning = "Celebrated when the autumn full moon shines brightest and roundest, the Mid-Autumn Festival honors completeness, harvest thanksgiving, and the quiet comfort of families united even when gazing at the same moon from afar.",
        historicalContext = "Early Zhou-dynasty autumn moon offerings grew into cherished Song-dynasty poetry, folklore (such as Chang'e and the Jade Rabbit), and lively neighborhood lantern parades. In Korea, the parallel harvest celebration Chuseok centers on ancestral rites and crescent rice cakes (songpyeon).",
        traditionsAndUsage = "Families share richly embossed round mooncakes filled with lotus seed paste, red bean, or salted egg yolk; sip fragrant oolong or chrysanthemum tea; and stroll through parks carrying glowing silk or bamboo star-shaped lanterns.",
        funFacts = listOf(
            "In Vietnam, Tết Trung Thu is warmly cherished as a children's festival filled with star lanterns and lively lion dances.",
            "Wooden mooncake molds are intricately carved with auspicious patterns signifying longevity, harmony, and abundance.",
            "The roundness of both the full moon and the mooncake symbolizes unbroken family togetherness."
        ),
        colorSymbolism = listOf(
            ColorMeaning("Moon Gold", 0xFFE0B44A, "Luminous full moon & harvest warmth"),
            ColorMeaning("Midnight Blue", 0xFF1A2D4C, "Clear crisp autumn sky"),
            ColorMeaning("Lantern Scarlet", 0xFFB8352C, "Festive neighborhood glow")
        ),
        tags = listOf("china", "vietnam", "korea", "moon", "harvest", "lanterns", "autumn"),
        relatedIds = listOf("lunar_new_year", "diwali", "obon", "yin_yang"),
        accentHex = 0xFF1A2D4C,
        secondaryAccentHex = 0xFFE0B44A,
        seasonOrTiming = "September – October (8th Lunar Month, Day 15)"
    ),
    HeritageItem(
        id = "waitangi",
        title = "Waitangi Day & Kapa Haka",
        nativeOrAltName = "Te Rā o Waitangi (Māori & Aotearoa)",
        pronunciation = "why-TAHN-gee",
        category = Category.TRADITION,
        region = Region.OCEANIA,
        origin = "Aotearoa (New Zealand)",
        eraLabel = "1840 CE (Ancient Māori Arts)",
        sortYear = 1840,
        shortTagline = "Living treaty reflection through song, welcome, and haka",
        coreMeaning = "Waitangi Day commemorates the 1840 signing of Te Tiriti o Waitangi (the Treaty of Waitangi), inviting nationwide reflection on partnership, identity, and the enduring vitality of Māori language and performing arts (Kapa Haka).",
        historicalContext = "Hosted each February on the historic Waitangi Treaty Grounds in the Bay of Islands, commemorations blend formal pōwhiri welcome ceremonies, carved waka (war canoe) voyages across tranquil harbors, and powerful community dialogues.",
        traditionsAndUsage = "Kapa Haka ensembles unite melodic harmony (waiata), graceful poi spinning, and synchronized posture dance to pass ancestral stories, values, and humor across generations with unmistakable pride.",
        funFacts = listOf(
            "In te reo Māori, 'kapa' means 'group' or 'row' and 'haka' means 'dance'—evoking unified collective breath.",
            "The iconic Ngāti Rangiwewehi carved meeting house welcomes visitors through living stories carved into every timber.",
            "Māori pōwhiri hospitality ensures guests are welcomed respectfully as kin before any formal speeches begin."
        ),
        colorSymbolism = listOf(
            ColorMeaning("Pounamu Green", 0xFF2A6F5B, "Living land & stewardship"),
            ColorMeaning("Kōkōwai Ochre", 0xFF9C3E2A, "Sacred red earth & ancestry"),
            ColorMeaning("Obsidian", 0xFF1F1D1B, "Strength, balance & stillness")
        ),
        tags = listOf("new zealand", "maori", "oceania", "haka", "treaty", "song", "community"),
        relatedIds = listOf("koru", "griot", "georgian_polyphony", "tree_of_life"),
        accentHex = 0xFF2A6F5B,
        secondaryAccentHex = 0xFF9C3E2A,
        seasonOrTiming = "February 6"
    ),
    HeritageItem(
        id = "songkran",
        title = "Songkran Water Festival",
        nativeOrAltName = "Songkran (สงกรานต์)",
        pronunciation = "sohng-KRAHN",
        category = Category.TRADITION,
        region = Region.ASIA,
        origin = "Thailand & Mainland Southeast Asia",
        eraLabel = "Over 700 Years",
        sortYear = 1300,
        shortTagline = "Gentle scented water washing in a blessed New Year",
        coreMeaning = "Marking the sun's shift into Aries at the height of the warm dry season, Songkran symbolizes purification, respect for elders, and refreshing new beginnings. Water—poured gracefully over palms or splashed joyfully in streets—washes away past worries.",
        historicalContext = "Parallel New Year water traditions flourish across Southeast Asia—Thingyan in Myanmar, Pi Mai in Laos, and Choul Chnam Thmey in Cambodia—reflecting shared astronomical calendars and deep agrarian reverence for incoming monsoon rains.",
        traditionsAndUsage = "Mornings begin quietly as families visit temples, offer food to monks, and gently pour jasmine-scented water over the cupped hands of parents and grandparents (Rod Nam Dam Hua) to receive blessings. By afternoon, neighborhoods erupt in joyful, sun-drenched water celebrations.",
        funFacts = listOf(
            "In Northern Thailand's Chiang Mai, families sculpt miniature sandy pagodas inside temple courtyards symbolizing grains of dust returned respectfully.",
            "The word 'Songkran' derives from Sanskrit 'saṅkrānti,' meaning 'astrological passage' or 'transformation.'",
            "UNESCO inscribed Thailand's Songkran tradition for its emphasis on family reunion and intergenerational respect."
        ),
        colorSymbolism = listOf(
            ColorMeaning("River Turquoise", 0xFF228C96, "Purifying water & fresh start"),
            ColorMeaning("Jasmine White", 0xFFF5F1E8, "Fragrant respect for elders"),
            ColorMeaning("Marigold Sun", 0xFFE39E24, "Joyful tropical warmth")
        ),
        tags = listOf("thailand", "water", "new year", "asia", "respect", "spring", "temple"),
        relatedIds = listOf("timkat", "holi", "hanami", "subak"),
        accentHex = 0xFF228C96,
        secondaryAccentHex = 0xFFE39E24,
        seasonOrTiming = "April 13 – April 15",
        unescoOrStatus = "UNESCO Intangible Cultural Heritage (2023)"
    )
)
