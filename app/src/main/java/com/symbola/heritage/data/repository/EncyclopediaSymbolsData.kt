package com.symbola.heritage.data.repository

import com.symbola.heritage.data.model.Category
import com.symbola.heritage.data.model.ColorMeaning
import com.symbola.heritage.data.model.HeritageItem
import com.symbola.heritage.data.model.Region

/**
 * Expanded encyclopedia entries celebrating Tamil, Indian, Asian, African,
 * European, and wider world cultural symbols.
 */
internal val encyclopediaExtraSymbols: List<HeritageItem> = listOf(
    // --- TAMIL HERITAGE SYMBOLS ---
    HeritageItem(
        id = "vilakku",
        title = "Kuthu Vilakku",
        nativeOrAltName = "Kuthu Vilakku (குத்து விளக்கு)",
        pronunciation = "KOO-thoo VEE-lah-koo",
        category = Category.SYMBOL,
        region = Region.ASIA,
        origin = "Tamil Nadu, India",
        eraLabel = "c. 300 BCE (Sangam Era)",
        sortYear = -300,
        shortTagline = "Standing brass lamp inviting warmth, wisdom, and auspicious light",
        coreMeaning = "The Kuthu Vilakku is a cherished Tamil standing oil lamp symbolizing clarity over ignorance, gracious hospitality, and serene auspiciousness. Its slender brass stem rises from a broad base toward a five-wick crown radiating gentle golden light.",
        historicalContext = "Sangam-era Tamil poetry over 2,000 years ago celebrates households glowing with oil lamps at twilight. Generations of master bell-metal casters in Nachiarkoil (near Kumbakonam) have perfected the sand-cast brass vilakku crowned with a graceful annam (swan) motif.",
        traditionsAndUsage = "Ceremonies, weddings, Bharatanatyam recitals, housewarmings, and Pongal mornings begin with the lighting of a Kuthu Vilakku using sesame oil and cotton wicks. Its glowing flame is traditionally greeted as an honored witness marking harmonious beginnings.",
        funFacts = listOf(
            "Nachiarkoil lamps receive the Geographical Indication (GI) tag protecting centuries-old hollow brass casting craft.",
            "The lamp's five distinct wicks traditionally represent virtues such as purity, affection, patience, duty, and determination.",
            "The swan finial (annapakshi) perched atop many lamps symbolizes discernment—separating truth from illusion."
        ),
        colorSymbolism = listOf(
            ColorMeaning("Aged Brass", 0xFFD09C34, "Enduring warmth & ancestral craft"),
            ColorMeaning("Lamp Flame", 0xFFF39C12, "Illuminated knowledge & welcome"),
            ColorMeaning("Kumkum Red", 0xFFA62F2B, "Auspicious devotion & celebration")
        ),
        tags = listOf("tamil", "india", "lamp", "light", "brass", "sangam", "auspicious", "nachiarkoil"),
        relatedIds = listOf("kolam_star", "diwali", "lotus", "yazhi"),
        accentHex = 0xFFC48F2A,
        secondaryAccentHex = 0xFF9E3E2A
    ),
    HeritageItem(
        id = "yazhi",
        title = "Temple Yazhi",
        nativeOrAltName = "Yāḻi (யாழி)",
        pronunciation = "YAH-zhee",
        category = Category.SYMBOL,
        region = Region.ASIA,
        origin = "Tamil Nadu & South India",
        eraLabel = "c. 6th Century CE",
        sortYear = 600,
        shortTagline = "Sculpted Dravidian guardian uniting lion strength and grace",
        coreMeaning = "The Yazhi is a mythic guardian creature carved prominently on Dravidian temple pillars—blending the vigor of a lion, the wisdom of an elephant, and the agility of a horse. It symbolizes fearless protection, cosmic vitality, and mastery over nature's elements.",
        historicalContext = "Flourishing across Pallava, Chola, Pandya, and Vijayanagara stone architecture—from Mahabalipuram to Madurai Meenakshi and Thanjavur temples—master sthapathis chiseled rearing Yazhis from single solid granite monoliths.",
        traditionsAndUsage = "Temple architects placed rows of Yazhi columns at entry mandapams to welcome devotees with awe and serenity. Some sculptures hold a smooth granite sphere inside their open jaws that rotates freely yet can never be removed.",
        funFacts = listOf(
            "Three classical forms exist: Simha Yazhi (lion-faced), Gaja Yazhi (elephant-trunked), and Ashva Yazhi (horse-headed).",
            "The stone ball carved inside a Yazhi's mouth demonstrates extraordinary precision—chiseled in place from a single granite block.",
            "Ancient Tamil literature describes the Yazhi as a noble protector wandering forested highlands."
        ),
        colorSymbolism = listOf(
            ColorMeaning("Granite Gold", 0xFFC99D4C, "Monumental carved endurance"),
            ColorMeaning("Temple Ochre", 0xFFA24D2D, "Warm Dravidian gopuram sandstone"),
            ColorMeaning("Charcoal Stone", 0xFF2B2521, "Grounding majesty of ancient pillars")
        ),
        tags = listOf("tamil", "india", "architecture", "guardian", "chola", "madurai", "sculpture"),
        relatedIds = listOf("vilakku", "kolam_star", "bharatanatyam_mudra", "dragon_east_asia"),
        accentHex = 0xFF8E412E,
        secondaryAccentHex = 0xFFD09C34
    ),
    HeritageItem(
        id = "bharatanatyam_mudra",
        title = "Alapadma Lotus Mudra",
        nativeOrAltName = "Alapadma Hastā (அலபத்ம முத்திரை)",
        pronunciation = "ah-lah-PAHD-mah",
        category = Category.SYMBOL,
        region = Region.ASIA,
        origin = "Tamil Nadu, India",
        eraLabel = "c. 2nd Century BCE",
        sortYear = -200,
        shortTagline = "Fanned classical hand gesture blooming like a full lotus",
        coreMeaning = "Part of Tamil Nadu's classical Bharatanatyam dance vocabulary, Alapadma arranges the fingers in a radiant blooming arc—expressing a full lotus flower, moonlight, joy, beauty, and poetic wonder without a single spoken word.",
        historicalContext = "Codified in ancient treatises such as the Natya Shastra and Abhinaya Darpana, mudras (hasta abhinaya) turn human hands into a vivid living script preserved across centuries in Tamil temple dance traditions.",
        traditionsAndUsage = "Dancers rotate the Alapadma hand gracefully alongside expressive eye movements (drishti) to evoke blooming ponds, radiant full moons, village beauty, or deep gratitude during recitals and festival performances.",
        funFacts = listOf(
            "Bharatanatyam distinguishes 28 single-hand gestures (Asamyuta Hastas) and 24 two-hand gestures (Samyuta Hastas).",
            "In Sanskrit and Tamil dance theory, the word 'alapadma' literally translates to 'fully blossomed lotus.'",
            "Many temple bronzes from the Chola era preserve identical mudra hand shapes cast over 1,000 years ago."
        ),
        colorSymbolism = listOf(
            ColorMeaning("Kanjeevaram Maroon", 0xFF8E2434, "Classical silk stage elegance"),
            ColorMeaning("Alta Crimson", 0xFFC2322F, "Traditional painted fingertips highlighting form"),
            ColorMeaning("Zari Gold", 0xFFD9A334, "Luminous temple jewelry & rhythm")
        ),
        tags = listOf("tamil", "india", "dance", "mudra", "bharatanatyam", "lotus", "classical art"),
        relatedIds = listOf("lotus", "vilakku", "thirukkural_palm", "peacock_mayura"),
        accentHex = 0xFF8E2434,
        secondaryAccentHex = 0xFFD9A334
    ),
    HeritageItem(
        id = "thirukkural_palm",
        title = "Olai Chuvadi Manuscript",
        nativeOrAltName = "Ōlai Cuvaṭi (ஓலைச் சுவடி)",
        pronunciation = "OH-lai CHOO-vah-dee",
        category = Category.SYMBOL,
        region = Region.ASIA,
        origin = "Tamil Nadu & South Asia",
        eraLabel = "c. 300 BCE",
        sortYear = -300,
        shortTagline = "Cured palm leaves preserving timeless poetry & ethics",
        coreMeaning = "Bound gently between carved wooden boards with cord, Olai Chuvadi palm-leaf manuscripts symbolize the enduring devotion to literacy, ethics, medicine, and poetry across ancient Tamil and South Asian scholarship.",
        historicalContext = "Using dried palmyra palm fronds (panai olai) inscribed with a slender iron stylus (ezhuthani) and rubbed with turmeric or charcoal soot for contrast, scribes preserved masterpieces such as the Thirukkural, Silappathikaram, and classical Sangam anthologies.",
        traditionsAndUsage = "Even today, Tamil cultural institutions, astrologers, and Siddha heritage libraries honor palm-leaf archives during Saraswati Puja and Tamil literary festivals—connecting digital generations with hand-etched wisdom.",
        funFacts = listOf(
            "The Thirukkural contains 1,330 concise two-line couplets covering virtue, wealth, and love—translated into over 40 languages.",
            "Natural turmeric paste and sweet flag oil were rubbed onto leaves to repel insects and preserve ink cleanly for centuries.",
            "Traditional bundles are kept wrapped in saffron or crimson silk cloth to shield them from humidity."
        ),
        colorSymbolism = listOf(
            ColorMeaning("Palmyra Ochre", 0xFFC79B5A, "Sun-dried natural leaf surface"),
            ColorMeaning("Soot Ink", 0xFF231D18, "Crisp etched classical script"),
            ColorMeaning("Turmeric Gold", 0xFFD9A129, "Preservation & scholarly reverence")
        ),
        tags = listOf("tamil", "india", "literature", "wisdom", "thirukkural", "palm leaf", "heritage"),
        relatedIds = listOf("vilakku", "bharatanatyam_mudra", "ashoka_chakra", "griot"),
        accentHex = 0xFF8C6239,
        secondaryAccentHex = 0xFFD9A129
    ),

    // --- INDIAN SYMBOLS ---
    HeritageItem(
        id = "peacock_mayura",
        title = "Sacred Peacock (Mayura)",
        nativeOrAltName = "Mayūra (मयूर / மயில்)",
        pronunciation = "mah-YOO-rah",
        category = Category.SYMBOL,
        region = Region.ASIA,
        origin = "India",
        eraLabel = "c. 2000 BCE",
        sortYear = -2000,
        shortTagline = "Iridescent plume heralding monsoon rain, grace & beauty",
        coreMeaning = "Revered as India's national bird and an emblem of joyful grace, the Mayura heralds the arrival of life-giving monsoon rains. Its eye-patterned feathers symbolize watchful wisdom, dignity, and artistic harmony.",
        historicalContext = "Depictions of peacocks grace Indus Valley pottery, Ajanta cave murals, Mauryan sandstone capitals, Mughal miniature paintings, and South Indian bronze lamps. Across Tamil and Hindu lore, the peacock is honored as the graceful companion of Kartikeya (Murugan) and Saraswati.",
        traditionsAndUsage = "Peacock motifs dance across Kanjeevaram and Banarasi silks, Madhubani folk paintings, Meenakari jewelry, and carved wooden doorways—inviting abundance, renewal, and serenity.",
        funFacts = listOf(
            "A peacock's shimmering blues and greens come from microscopic feather structures reflecting light rather than liquid pigment.",
            "Peacocks shed their tail train naturally after monsoon season—making fallen feathers cherished auspicious keepsakes.",
            "In Madhubani art, paired peacocks symbolize enduring affection and harmony."
        ),
        colorSymbolism = listOf(
            ColorMeaning("Peacock Teal", 0xFF1A6B73, "Monsoon grace & vitality"),
            ColorMeaning("Royal Indigo", 0xFF1D3F73, "Depth of watchful insight"),
            ColorMeaning("Emerald Shimmer", 0xFF2B8C5E, "Lush post-rain renewal"),
            ColorMeaning("Copper Gold", 0xFFD09C34, "Radiant eye of each plume")
        ),
        tags = listOf("india", "tamil", "bird", "rain", "beauty", "art", "monsoon", "textile"),
        relatedIds = listOf("lotus", "bharatanatyam_mudra", "kolam_star", "block_printing"),
        accentHex = 0xFF1A6B73,
        secondaryAccentHex = 0xFFD09C34
    ),
    HeritageItem(
        id = "ashoka_chakra",
        title = "Dharma Chakra Wheel",
        nativeOrAltName = "Ashoka Chakra (अशोक चक्र)",
        pronunciation = "ah-SHOH-kah CHAHK-rah",
        category = Category.SYMBOL,
        region = Region.ASIA,
        origin = "India (Sarnath)",
        eraLabel = "c. 250 BCE",
        sortYear = -250,
        shortTagline = "24-spoke wheel celebrating righteous motion & civic harmony",
        coreMeaning = "The 24-spoke wheel carved by Emperor Ashoka symbolizes Dharma—ethical living, fairness, peaceful progress, and continuous motion. Each spoke reminds citizens that forward growth must stay anchored in justice and compassion.",
        historicalContext = "Originally adorning the polished sandstone Lion Capital erected at Sarnath around 250 BCE, the wheel inspired the centerpiece of India's national flag—honoring timeless principles of law, peace, and unity across diverse languages and faiths.",
        traditionsAndUsage = "Displayed respectfully on civic monuments, archival seals, and national commemorations including Independence Day and Republic Day, the Dharma Chakra also echoes broadly across Buddhist monasteries worldwide as the Wheel of Teachings.",
        funFacts = listOf(
            "Its 24 spokes correspond symbolically to the 24 hours of a day—reminding people to act rightly in every hour.",
            "The original Sarnath Lion Capital sits on display today at the Sarnath Museum in Uttar Pradesh.",
            "Navy blue on India's flag honors the boundlessness of sky and ocean."
        ),
        colorSymbolism = listOf(
            ColorMeaning("Sarnath Navy", 0xFF183068, "Steadfast truth & oceanic depth"),
            ColorMeaning("Sandstone Gold", 0xFFD4A244, "Ancient Mauryan craftsmanship"),
            ColorMeaning("Ivory White", 0xFFF5F2EC, "Peace & clarity of purpose")
        ),
        tags = listOf("india", "wheel", "dharma", "justice", "history", "buddhism", "peace"),
        relatedIds = listOf("lotus", "mandala", "thirukkural_palm", "endless_knot"),
        accentHex = 0xFF183068,
        secondaryAccentHex = 0xFFD4A244
    ),

    // --- ASIAN SYMBOLS ---
    HeritageItem(
        id = "origami_crane",
        title = "Paper Crane (Orizuru)",
        nativeOrAltName = "Orizuru / Senbazuru (折り鶴)",
        pronunciation = "oh-ree-ZOO-roo",
        category = Category.SYMBOL,
        region = Region.ASIA,
        origin = "Japan",
        eraLabel = "c. 17th Century CE",
        sortYear = 1680,
        shortTagline = "Single folded square carrying wishes of peace & longevity",
        coreMeaning = "Folded from one uncut square of washi paper, the Orizuru crane embodies peace, endurance, healing, and heartfelt hope. Folklore treasures the crane (tsuru) as a noble creature living a thousand gentle years.",
        historicalContext = "First documented in the 1797 manual 'Hiden Senbazuru Orikata,' folding a thousand cranes strung together (senbazuru) evolved into a global gesture of solidarity and remembrance—deeply moved by the story of Sadako Sasaki and Hiroshima's Children's Peace Monument.",
        traditionsAndUsage = "Families fold bright paper cranes to wish swift recovery to hospitalized loved ones, celebrate weddings, and decorate Peace Memorial parks around the world with cascading ribbons of color.",
        funFacts = listOf(
            "An authentic senbazuru joins exactly 1,000 paper cranes on colorful cords, traditionally folded without scissors or glue.",
            "Every August, millions of cranes arrive in Hiroshima from classrooms on every continent.",
            "Traditional origami mathematics now inspires real spacecraft solar panels that unfold smoothly in orbit."
        ),
        colorSymbolism = listOf(
            ColorMeaning("Vermilion Paper", 0xFFC93D32, "Warm wish of health & strength"),
            ColorMeaning("Washi Ivory", 0xFFF7F2E8, "Pure serenity & peace"),
            ColorMeaning("Gold Foil", 0xFFE0B04A, "Enduring hope & blessing")
        ),
        tags = listOf("japan", "asia", "peace", "origami", "crane", "hope", "craft", "longevity"),
        relatedIds = listOf("hanami", "enso", "daruma", "kintsugi"),
        accentHex = 0xFFC93D32,
        secondaryAccentHex = 0xFFE0B04A
    ),
    HeritageItem(
        id = "dragon_east_asia",
        title = "Auspicious Cloud Dragon",
        nativeOrAltName = "Lóng (龍 / 龙)",
        pronunciation = "LOHNG",
        category = Category.SYMBOL,
        region = Region.ASIA,
        origin = "China & East Asia",
        eraLabel = "c. 4000 BCE",
        sortYear = -4000,
        shortTagline = "Benevolent sky guardian bringing rain, wisdom & renewal",
        coreMeaning = "Unlike fire-breathing Western monsters, the East Asian dragon is a noble, auspicious spirit of rivers, clouds, and spring rainfall—symbolizing wisdom, vitality, generous strength, and harmonious leadership.",
        historicalContext = "Jade dragon carvings from the Hongshan culture predate recorded dynasties by millennia. Over centuries, the Lóng blended features of nine revered animals and became the treasured emblem of imperial architecture, silk robes, and seasonal harvest festivals.",
        traditionsAndUsage = "During Lunar New Year and the Dragon Boat Festival, synchronized teams animate shimmering silk dragons through lantern-lit streets to chase away misfortune and celebrate renewal for the entire neighborhood.",
        funFacts = listOf(
            "Traditional lore says a classic Chinese dragon unites attributes of a camel, deer, carp, eagle, tiger, and serpent.",
            "In East Asian astrology, the Year of the Dragon is consistently the most eagerly celebrated zodiac year.",
            "Dragon Boat racing commemorates the ancient poet Qu Yuan through rhythmic drumming and teamwork."
        ),
        colorSymbolism = listOf(
            ColorMeaning("Imperial Crimson", 0xFFB82A25, "Auspicious warmth & celebration"),
            ColorMeaning("Jade Emerald", 0xFF2B7A62, "Flowing rivers & living vitality"),
            ColorMeaning("Burnished Gold", 0xFFDCA32E, "Nobility & radiant cloud light")
        ),
        tags = listOf("china", "asia", "dragon", "rain", "wisdom", "festival", "lunar new year"),
        relatedIds = listOf("yin_yang", "lunar_new_year", "mid_autumn", "yazhi"),
        accentHex = 0xFFB82A25,
        secondaryAccentHex = 0xFF2B7A62
    ),

    // --- AFRICAN SYMBOLS ---
    HeritageItem(
        id = "adinkra_dwennimmen",
        title = "Dwennimmen (Ram's Horns)",
        nativeOrAltName = "Adinkra Symbol (Akan)",
        pronunciation = "dwen-nee-MEN",
        category = Category.SYMBOL,
        region = Region.AFRICA,
        origin = "Ghana (Akan People)",
        eraLabel = "c. 1600 CE",
        sortYear = 1600,
        shortTagline = "True strength lives gracefully beside humility and learning",
        coreMeaning = "Stylized as four curling ram's horns meeting symmetrically, Dwennimmen teaches that even the strongest leader relies on humility, wisdom, and respect. Strength without gentleness misses its true purpose.",
        historicalContext = "Created within the Akan Adinkra stamped-cloth tradition of Ghana and Côte d'Ivoire, Dwennimmen condenses a vivid moral proverb into unmistakable geometric balance: 'It is the heart, not the horns, that makes a ram strong.'",
        traditionsAndUsage = "Stamped onto ceremonial fabrics, forged into courtyard gates, carved onto royal stools, and featured on university crests across West Africa, Dwennimmen celebrates courageous character tempered by kindness.",
        funFacts = listOf(
            "Its four spiral corners mirror natural symmetry while symbolizing firmness paired with graceful flexibility.",
            "In Akan storytelling, the ram fights boldly only when needed—yet bows gently without arrogance.",
            "Together with Sankofa and Gye Nyame, Dwennimmen ranks among the most recognizable Adinkra icons globally."
        ),
        colorSymbolism = listOf(
            ColorMeaning("Ochre Gold", 0xFFD49A2A, "Dignity & moral courage"),
            ColorMeaning("Bark Charcoal", 0xFF1F1A17, "Steadfast humility & heritage"),
            ColorMeaning("Terracotta Earth", 0xFF9E3E2A, "Warmth of community bonds")
        ),
        tags = listOf("africa", "ghana", "adinkra", "strength", "humility", "wisdom", "proverb"),
        relatedIds = listOf("sankofa", "gye_nyame", "kente", "griot"),
        accentHex = 0xFF9E3E2A,
        secondaryAccentHex = 0xFFD49A2A
    ),

    // --- EUROPEAN SYMBOLS ---
    HeritageItem(
        id = "laurel_wreath",
        title = "Greek Laurel Wreath",
        nativeOrAltName = "Stephanos (Στέφανος)",
        pronunciation = "STEH-fah-nohs",
        category = Category.SYMBOL,
        region = Region.EUROPE,
        origin = "Ancient Greece & Mediterranean",
        eraLabel = "c. 776 BCE",
        sortYear = -776,
        shortTagline = "Woven bay-leaf crown honoring achievement, poetry & peace",
        coreMeaning = "Twined from fragrant evergreen bay laurel branches, the Greek Stephanos honors excellence earned through patience, creativity, and civic peace—crowning poets, scholars, peacemakers, and athletic champions.",
        historicalContext = "Sacred to Apollo—patron of music, healing, and truth—laurel crowns were presented at the ancient Pythian Games at Delphi and later echoed across Roman triumphal arches, Renaissance academies, and modern Olympic ceremonies.",
        traditionsAndUsage = "Graduates, laureates (whose very title derives from 'laurel'), and international peace emblems still bear sweeping twin laurel sprigs framing achievement grounded in wisdom.",
        funFacts = listOf(
            "The English word 'poet laureate' and 'baccalaureate' both trace directly back to ancient bay-laurel wreaths.",
            "In 2004, medal winners at the Athens Olympic Games once again received woven olive and laurel wreaths.",
            "Evergreen bay leaves stay glossy year-round—symbolizing lasting reputation outliving fleeting seasons."
        ),
        colorSymbolism = listOf(
            ColorMeaning("Olive Laurel", 0xFF4A6B46, "Evergreen honor & peace"),
            ColorMeaning("Antique Gold", 0xFFD4A244, "Timeless poetic achievement"),
            ColorMeaning("Marble Ivory", 0xFFF5F1E8, "Classical Mediterranean grace")
        ),
        tags = listOf("europe", "greece", "peace", "honor", "olympics", "poetry", "wreath"),
        relatedIds = listOf("triquetra", "fleur_de_lis", "ouroboros", "tree_of_life"),
        accentHex = 0xFF4A6B46,
        secondaryAccentHex = 0xFFD4A244
    ),

    // --- OTHER WORLD SYMBOLS (PACIFIC & AMERICAS) ---
    HeritageItem(
        id = "kaveinga_star",
        title = "Polynesian Compass Star",
        nativeOrAltName = "Kaveinga / Star Compass",
        pronunciation = "kah-vay-ING-ah",
        category = Category.SYMBOL,
        region = Region.OCEANIA,
        origin = "Polynesia & Pacific Islands",
        eraLabel = "c. 1000 CE",
        sortYear = 1000,
        shortTagline = "Mental celestial map guiding canoes across vast blue oceans",
        coreMeaning = "The Polynesian Star Compass embodies courage, observation, and living trust between humanity and nature. By memorizing rising and setting star houses around the horizon, master navigators crossed thousands of miles of open Pacific without metal compasses.",
        historicalContext = "Shared across Tahiti, Samoa, Tonga, Hawai'i, and Aotearoa, wayfinding traditions taught young navigators to read star paths, gentle ocean swells, cloud reflections above distant atolls, and homing seabirds.",
        traditionsAndUsage = "Modern double-hulled voyaging canoes such as Hōkūle'a have sailed around the entire globe solely by traditional star compass knowledge—reviving ancestral pride across every Pacific island.",
        funFacts = listOf(
            "Classic Pacific star compasses divide the horizon into 32 precise directional 'houses' named for stars and winds.",
            "Master navigators sometimes lie flat against canoe hulls to feel subtle refracted wave patterns bouncing off unseen islands.",
            "The word 'kaveinga' conveys both celestial star guidance and moral direction."
        ),
        colorSymbolism = listOf(
            ColorMeaning("Pacific Deep", 0xFF16425B, "Boundless open ocean horizons"),
            ColorMeaning("Starlight Gold", 0xFFF2C86B, "Guiding constellations overhead"),
            ColorMeaning("Lagoon Teal", 0xFF2F8A8C, "Shallows reflecting distant islands")
        ),
        tags = listOf("oceania", "polynesia", "pacific", "navigation", "star", "voyaging", "world"),
        relatedIds = listOf("koru", "waitangi", "chakana", "fleur_de_lis"),
        accentHex = 0xFF16425B,
        secondaryAccentHex = 0xFFF2C86B
    ),
    HeritageItem(
        id = "quetzal_feather",
        title = "Quetzal Plume Crest",
        nativeOrAltName = "Quetzalli (Nahuatl / Maya)",
        pronunciation = "ket-ZAHL-lee",
        category = Category.SYMBOL,
        region = Region.AMERICAS,
        origin = "Mesoamerica (Guatemala & Mexico)",
        eraLabel = "c. 600 CE",
        sortYear = 600,
        shortTagline = "Emerald cloud-forest crest symbolizing sky, liberty & artistry",
        coreMeaning = "Sweeping iridescent tail plumes of the resplendent quetzal represent precious beauty, freedom, sky-earth harmony, and noble artistry across ancient Maya, Aztec, and highland Central American heritage.",
        historicalContext = "In cloud forests from southern Mexico to Costa Rica, Indigenous artisans treasured shed quetzal feathers more highly than gold—carefully crafting luminous headdresses, cloaks, and murals celebrating the feathered serpent deity Quetzalcoatl (Kukulkan).",
        traditionsAndUsage = "Today the quetzal stands proudly as the national bird and cultural emblem of Guatemala, inspiring vibrant backstrap-loom textiles, highland folk dances, and cloud-forest conservation efforts.",
        funFacts = listOf(
            "In Nahuatl, 'quetzalli' means both 'precious green feather' and 'gracefully upright.'",
            "A male quetzal's shimmering emerald tail streamers can grow over twice as long as its entire body.",
            "Ancient artisans gathered shed feathers gently rather than harming the revered cloud-forest bird."
        ),
        colorSymbolism = listOf(
            ColorMeaning("Cloud Emerald", 0xFF1E7D5C, "Sacred highland forests & life"),
            ColorMeaning("Quetzal Scarlet", 0xFFB83232, "Vibrant heart & sunlit courage"),
            ColorMeaning("Jade Gold", 0xFFD9A638, "Precious craftsmanship & sky light")
        ),
        tags = listOf("americas", "maya", "mexico", "guatemala", "feather", "freedom", "world", "nature"),
        relatedIds = listOf("chakana", "dia_de_los_muertos", "dreamcatcher", "peacock_mayura"),
        accentHex = 0xFF1E7D5C,
        secondaryAccentHex = 0xFFB83232
    )
)
