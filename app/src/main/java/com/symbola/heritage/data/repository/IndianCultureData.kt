package com.symbola.heritage.data.repository

import com.symbola.heritage.data.model.Category
import com.symbola.heritage.data.model.ColorMeaning
import com.symbola.heritage.data.model.HeritageItem
import com.symbola.heritage.data.model.Region

/**
 * Curated Indian Cultural Categories spanning National Symbols, Traditional Clothing,
 * Regional Food & Cuisine, Classical Music, Classical Dance, and Harvest Festivals.
 */
internal val indianCultureItems: List<HeritageItem> = listOf(
    // --- NATIONAL SYMBOLS ---
    HeritageItem(
        id = "bengal_tiger",
        title = "Royal Bengal Tiger",
        nativeOrAltName = "Panthera tigris tigris (बाघ / வங்கப் புலி)",
        pronunciation = "BEN-gal TY-ger",
        category = Category.SYMBOL,
        region = Region.ASIA,
        origin = "India",
        eraLabel = "National Animal (1973)",
        sortYear = 1973,
        shortTagline = "Emblem of grace, agility, strength & forest stewardship",
        coreMeaning = "Designated India's National Animal in 1973 alongside the launch of Project Tiger, the Royal Bengal Tiger embodies courage, quiet poise, and the vital ecological health of India's diverse forests and mangrove deltas.",
        historicalContext = "Revered since Indus Valley seals (c. 2500 BCE) and sculpted across temple reliefs and royal emblems, Bengal tigers once roamed vast plains from the Himalayan foothills to the Sundarbans. Modern conservation partnerships helped India become home to over 70% of the world's wild tiger population.",
        traditionsAndUsage = "Celebrated in wildlife conservation education, eco-tourism sanctuaries like Jim Corbett, Ranthambore, and Bandipur, and folk arts including Warli and Gond storytelling paintings.",
        funFacts = listOf(
            "Every tiger's stripe pattern is as unique as a human fingerprint—even its skin beneath the fur carries the same pattern.",
            "Unlike most big cats, Bengal tigers are confident swimmers and comfortably cross wide Sundarbans tidal rivers.",
            "India's Project Tiger operates over 50 protected reserves safeguarding entire forest ecosystems."
        ),
        colorSymbolism = listOf(
            ColorMeaning("Ochre Saffron", 0xFFD97222, "Radiant vitality & bold courage"),
            ColorMeaning("Obsidian Stripe", 0xFF1F1A17, "Stealth, balance & forest camouflage"),
            ColorMeaning("Sal Forest Green", 0xFF2E6B47, "Thriving protected wilderness")
        ),
        tags = listOf("india", "national symbol", "tiger", "wildlife", "strength", "conservation"),
        relatedIds = listOf("banyan_tree", "peacock_mayura", "ashoka_chakra", "lotus"),
        accentHex = 0xFFD97222,
        secondaryAccentHex = 0xFF1F1A17
    ),
    HeritageItem(
        id = "banyan_tree",
        title = "Sacred Banyan Tree",
        nativeOrAltName = "Vata Vriksha (वटवृक्ष / ஆலமரம்)",
        pronunciation = "BAN-yan",
        category = Category.SYMBOL,
        region = Region.ASIA,
        origin = "India",
        eraLabel = "c. 1500 BCE (National Tree)",
        sortYear = -1500,
        shortTagline = "Enduring canopy of aerial roots sheltering village gatherings",
        coreMeaning = "India's National Tree, the banyan symbolizes immortality, wisdom, hospitality, and community unity. Its aerial roots drop downward to become sturdy trunks—allowing one single tree to grow into an entire living grove.",
        historicalContext = "Called 'Kalpavriksha' (wish-fulfilling tree) in ancient literature, the banyan shaded rural assemblies (panchayats), wandering scholars, and travelers across centuries. Its expansive shelter inspired philosophical metaphors of interconnection from the Upanishads onward.",
        traditionsAndUsage = "Even today, rural elders gather beneath village banyans for dialogue and rest, while festivals like Vat Purnima honor its enduring strength and ecological generosity.",
        funFacts = listOf(
            "The Great Banyan near Kolkata spans over 3.5 acres with thousands of aerial prop roots resembling a small forest.",
            "In Tamil Nadu, the village 'Aalamaram' remains an iconic emblem of shade, patience, and community counsel.",
            "Banyan trees shelter dozens of bird, bat, and pollinator species throughout every season."
        ),
        colorSymbolism = listOf(
            ColorMeaning("Canopy Emerald", 0xFF2D6E46, "Evergreen resilience & shelter"),
            ColorMeaning("Aerial Bark", 0xFF6B4226, "Deep interconnected ancestry"),
            ColorMeaning("Sunlit Amber", 0xFFD49A2A, "Warm morning light through leaves")
        ),
        tags = listOf("india", "national symbol", "tree", "banyan", "community", "nature", "wisdom"),
        relatedIds = listOf("tree_of_life", "bengal_tiger", "ashoka_chakra", "lotus"),
        accentHex = 0xFF2D6E46,
        secondaryAccentHex = 0xFF6B4226
    ),

    // --- TRADITIONAL CLOTHING ---
    HeritageItem(
        id = "banarasi_silk",
        title = "Banarasi Silk & Brocade",
        nativeOrAltName = "Banarasi Sari (बनारसी साड़ी)",
        pronunciation = "bah-NAH-rah-see",
        category = Category.HERITAGE,
        region = Region.ASIA,
        origin = "Varanasi, Uttar Pradesh, India",
        eraLabel = "c. 16th Century CE",
        sortYear = 1570,
        shortTagline = "Luminous handloom silk woven with floral gold & silver zari",
        coreMeaning = "Celebrated as a pinnacle of North Indian textile mastery, the Banarasi sari weaves delicate Mughal floral vines (jaal), paisleys (buti), and scalloped arches directly into supple silk brocade—turning heirloom garments into wearable poetry.",
        historicalContext = "Flourishing in ancient Varanasi (Banaras) since the Mughal era, hereditary weavers harmonized Persian botanical symmetry with Indian festive palettes using intricate Jacquard-style handlooms and finely twisted gold and silver zari threads.",
        traditionsAndUsage = "Prized at weddings, Diwali gatherings, and cultural ceremonies across India and the global diaspora, authentic Banarasi weaves span four beloved traditions: Katan silk, Organza (Kora), Georgette, and Shattir.",
        funFacts = listOf(
            "Authentic handwoven Banarasi saris hold a Geographical Indication (GI) tag protecting Varanasi's craft clusters.",
            "Every motif begins on hand-punched cardboard pattern cards guiding thousands of warp and weft threads.",
            "An heirloom bridal Banarasi brocade can carry more than 5,000 shimmering hand-placed zari threads."
        ),
        colorSymbolism = listOf(
            ColorMeaning("Sindoor Crimson", 0xFF9E222E, "Classic joyous bridal celebration"),
            ColorMeaning("Zari Gold", 0xFFDCA638, "Timeless woven brocade gleam"),
            ColorMeaning("Indigo Brocade", 0xFF1E3C66, "Regal twilight silk sheen")
        ),
        tags = listOf("india", "clothing", "sari", "silk", "textile", "varanasi", "weaving", "craft"),
        relatedIds = listOf("kancheevaram", "kurta_sherwani", "block_printing", "diwali"),
        accentHex = 0xFF9E222E,
        secondaryAccentHex = 0xFFDCA638
    ),
    HeritageItem(
        id = "kurta_sherwani",
        title = "Indian Kurta & Sherwani",
        nativeOrAltName = "Kurta-Pyjama / Sherwani (कुर्ता / शेरवानी)",
        pronunciation = "KOOR-tah / sher-WAH-nee",
        category = Category.HERITAGE,
        region = Region.ASIA,
        origin = "India & South Asia",
        eraLabel = "Over 1,000 Years",
        sortYear = 1000,
        shortTagline = "Tailored elegance uniting breezy comfort & festive embroidery",
        coreMeaning = "From airy handloom cotton kurtas worn daily in warm Indian summers to richly embroidered silk sherwanis gracing weddings, traditional Indian menswear and unisex tunics balance timeless grace, regional craft, and effortless movement.",
        historicalContext = "Rooted in early South Asian draped and stitched tunics (angarkha and jama), the kurta evolved across regions—adorned with Lucknowi Chikankari, Rajasthani Bandhani, Kashmiri Sozni, or Bengali Kantha stitchwork—while the structured sherwani flourished in 19th-century courtly tailoring.",
        traditionsAndUsage = "Worn warmly across Eid, Diwali, Pongal, weddings, and Republic Day receptions, kurtas pair gracefully with churidars, dhotis (veshti), or modern jackets—celebrating breathable handspun khadi cotton and artisan embroidery.",
        funFacts = listOf(
            "In Lucknow, delicate shadow-work Chikankari embroidery uses over 30 distinct traditional hand stitches.",
            "Handspun Khadi cotton became a powerful 20th-century symbol of self-reliance and sustainable craft.",
            "Paired with a hand-dyed silk dupatta or angavastram, regional variants reflect climate and local flora."
        ),
        colorSymbolism = listOf(
            ColorMeaning("Ivory Khadi", 0xFFF5EFE4, "Cool breathability & dignity"),
            ColorMeaning("Peacock Navy", 0xFF1F3859, "Festive evening elegance"),
            ColorMeaning("Antique Gold", 0xFFD4A244, "Fine embroidered collar & cuffs")
        ),
        tags = listOf("india", "clothing", "fashion", "kurta", "sherwani", "khadi", "embroidery", "heritage"),
        relatedIds = listOf("banarasi_silk", "kancheevaram", "block_printing", "diwali"),
        accentHex = 0xFF1F3859,
        secondaryAccentHex = 0xFFD4A244
    ),

    // --- FOOD & CUISINE ---
    HeritageItem(
        id = "masala_thali",
        title = "Traditional Indian Thali",
        nativeOrAltName = "Thali / Bhojanam (थाली / சாப்பாடு)",
        pronunciation = "THAH-lee",
        category = Category.TRADITION,
        region = Region.ASIA,
        origin = "India (Regional Variations)",
        eraLabel = "Over 2,000 Years",
        sortYear = -100,
        shortTagline = "Six balanced flavors served harmoniously on one platter",
        coreMeaning = "More than a meal, the Indian Thali is a culinary philosophy celebrating Ayurvedic balance and generous hospitality ('Atithi Devo Bhava'—the guest is sacred). One circular platter harmoniously unites sweet, salty, sour, bitter, pungent, and astringent notes.",
        historicalContext = "From South India's lush emerald banana-leaf Sadya and Tamil Sappadu to Gujarat's vibrant vegetarian thali, Rajasthan's dal baati churma, and Bengal's ceremonial brass kansa platter, every region tailors grains, lentils, chutneys, and pickles to local climate and harvest.",
        traditionsAndUsage = "During weddings, Onam, Pongal, and joyous family feasts, dishes are arranged systematically around fragrant rice or warm flatbreads (roti/chapati), finished with cooling yogurt, crispy papad, and delicate handmade sweets (payasam or gulab jamun).",
        funFacts = listOf(
            "Eating off fresh green banana leaves in South India adds subtle natural aroma and leaves zero plastic waste.",
            "Ayurvedic tradition teaches that tasting all six flavors ('shad rasa') satisfies both palate and well-being.",
            "Over 25 distinct regional thali styles flourish across India's states and coastal communities."
        ),
        colorSymbolism = listOf(
            ColorMeaning("Banana Leaf Green", 0xFF3E7D44, "Fresh eco-friendly festive platter"),
            ColorMeaning("Turmeric Dal", 0xFFE5A928, "Golden warming lentil comfort"),
            ColorMeaning("Chutney Terracotta", 0xFFB8472E, "Spiced tangy regional pickles"),
            ColorMeaning("Brass Kansa", 0xFFD4A244, "Traditional heirloom dining ware")
        ),
        tags = listOf("india", "food", "cuisine", "thali", "spices", "hospitality", "ayurveda", "festival"),
        relatedIds = listOf("masala_chai", "onam_sadya", "pongal", "diwali"),
        accentHex = 0xFFD9821E,
        secondaryAccentHex = 0xFF3E7D44
    ),
    HeritageItem(
        id = "masala_chai",
        title = "Spiced Masala Chai",
        nativeOrAltName = "Masala Chai (मसाला चाय / மசாலா டீ)",
        pronunciation = "mah-SAH-lah CHY",
        category = Category.TRADITION,
        region = Region.ASIA,
        origin = "India",
        eraLabel = "c. 19th Century (Ancient Spice Roots)",
        sortYear = 1880,
        shortTagline = "Fragrant Assam tea simmered with ginger, cardamom & warmth",
        coreMeaning = "Piping hot masala chai is India's universal invitation to pause, share laughter, and welcome strangers as friends. Every bubbling cup blends robust black tea with aromatic household spices passed gently down generations.",
        historicalContext = "Spiced herbal decoctions (kadha) have nourished Indian households for millennia under Ayurveda. When Assam and Darjeeling tea cultivation expanded in the 19th and 20th centuries, ingenious street vendors ('chaiwalas') simmered tea leaves straight with milk, crushed ginger, green cardamom, cinnamon, cloves, and jaggery.",
        traditionsAndUsage = "Served across rainy monsoon afternoons, bustling railway platforms, and warm morning verandas—especially in earthy unglazed clay cups (kulhads) that release a gentle petrichor aroma when kissed by hot tea.",
        funFacts = listOf(
            "In Hindi, 'chai' simply means 'tea'—so saying 'chai tea' playfully translates to 'tea tea!'",
            "Every Indian household keeps its own signature chai spice ratio depending on season and weather.",
            "Clay kulhad cups are completely biodegradable and impart a subtle earthy mineral warmth."
        ),
        colorSymbolism = listOf(
            ColorMeaning("Assam Amber", 0xFF9C542C, "Rich malty simmered tea"),
            ColorMeaning("Cardamom Green", 0xFF5A8A52, "Cooling fragrant spice pods"),
            ColorMeaning("Kulhad Clay", 0xFFC27244, "Earthy handcrafted railway cup")
        ),
        tags = listOf("india", "food", "tea", "chai", "spices", "hospitality", "culture"),
        relatedIds = listOf("masala_thali", "tea_ceremony", "holi", "diwali"),
        accentHex = 0xFF9C542C,
        secondaryAccentHex = 0xFFD49A2A
    ),

    // --- CLASSICAL MUSIC ---
    HeritageItem(
        id = "sitar_raga",
        title = "Sitar & Classical Raga",
        nativeOrAltName = "Sitar (सितार / சித்தார்)",
        pronunciation = "sih-TAHR",
        category = Category.HERITAGE,
        region = Region.ASIA,
        origin = "India",
        eraLabel = "c. 13th Century CE",
        sortYear = 1300,
        shortTagline = "Shimmering plucked strings weaving timeless seasonal ragas",
        coreMeaning = "With its graceful long neck, gourd resonator, and shimmering sympathetic strings (taraf), the Sitar voices the soul of Indian classical music—improvising melodic ragas crafted to evoke exact emotions, hours of the day, and passing seasons.",
        historicalContext = "Flourishing across North Indian (Hindustani) classical courts and refined by master musicians across centuries, the Sitar pairs effortlessly with South India's Carnatic Veena heritage. In the 20th century, maestros like Pandit Ravi Shankar carried raga artistry across global concert halls.",
        traditionsAndUsage = "Listeners gather at intimate dawn and twilight recitals ('baithaks') where musicians unfold each raga calmly—moving from serene meditative alap into radiant rhythmic improvisation guided by delicate pitch bends (meend).",
        funFacts = listOf(
            "A concert sitar typically carries 18 to 21 strings—only 6 or 7 are plucked directly while the rest resonate magically in sympathy.",
            "Different ragas traditionally match specific times of day, such as serene dawn (Raga Bhairav) or glowing twilight (Raga Yaman).",
            "Master luthiers in Miraj hand-carve every sitar resonator from seasoned hollow gourds."
        ),
        colorSymbolism = listOf(
            ColorMeaning("Seasoned Teak", 0xFF8C4A26, "Warm hand-rubbed acoustic wood"),
            ColorMeaning("Bone Ivory", 0xFFF5EFE4, "Inlaid floral fretwork accents"),
            ColorMeaning("Concert Gold", 0xFFE5B34A, "Resonant brass tuning strings")
        ),
        tags = listOf("india", "music", "sitar", "raga", "classical", "instrument", "heritage"),
        relatedIds = listOf("tabla_rhythm", "kathak_dance", "bharatanatyam_mudra", "griot"),
        accentHex = 0xFF8C4A26,
        secondaryAccentHex = 0xFFE5B34A
    ),
    HeritageItem(
        id = "tabla_rhythm",
        title = "Tabla & Tala Rhythm",
        nativeOrAltName = "Tabla (तबला / தபலா)",
        pronunciation = "TAHB-lah",
        category = Category.HERITAGE,
        region = Region.ASIA,
        origin = "India",
        eraLabel = "c. 18th Century CE",
        sortYear = 1750,
        shortTagline = "Twin expressive drums speaking poetry through cyclic beats",
        coreMeaning = "The Tabla unites two finely tuned hand drums—the crisp treble Dayan and resonant bass Bayan—to weave intricate rhythmic cycles (talas). Master percussionists literally recite musical syllables (bols) aloud before echoing them cleanly through fingertip nuance.",
        historicalContext = "Emerging prominently in 18th-century North India and rooted in older pakhawaj and mridangam drumming lineages, six celebrated regional schools (gharanas)—including Delhi, Lucknow, and Punjab—preserved distinct tonal vocabularies.",
        traditionsAndUsage = "Accompanying vocalists, sitar recitals, Kathak dancers, and contemporary global fusion ensembles, the Tabla bridges mathematics, emotion, and joyful spontaneity—anchored by the central black tuning spot (syahi).",
        funFacts = listOf(
            "Every single stroke on the tabla has its own spoken syllable—like 'Dha,' 'Dhin,' 'Na,' and 'Tin'—creating a living rhythmic language.",
            "The black circular syahi spot in the center is carefully layered from iron-oxide paste to produce harmonic bell-like clarity.",
            "The famed 16-beat cycle Teental mirrors symmetrical poise across four steady quadrants."
        ),
        colorSymbolism = listOf(
            ColorMeaning("Sheesham Wood", 0xFF6E3B23, "Warm carved Dayan drum shell"),
            ColorMeaning("Copper Bayan", 0xFFB87333, "Deep resonant bass chamber"),
            ColorMeaning("Syahi Black", 0xFF1E1916, "Iconic centered tuning disc")
        ),
        tags = listOf("india", "music", "tabla", "rhythm", "drums", "classical", "heritage"),
        relatedIds = listOf("sitar_raga", "kathak_dance", "georgian_polyphony", "griot"),
        accentHex = 0xFF6E3B23,
        secondaryAccentHex = 0xFFB87333
    ),

    // --- CLASSICAL DANCE ---
    HeritageItem(
        id = "kathak_dance",
        title = "Kathak Storytelling Dance",
        nativeOrAltName = "Kathak (कथक)",
        pronunciation = "KAH-thahk",
        category = Category.HERITAGE,
        region = Region.ASIA,
        origin = "North India (Lucknow, Jaipur & Banaras)",
        eraLabel = "c. 4th Century BCE",
        sortYear = -400,
        shortTagline = "Spinning grace & chiming ankle bells telling living stories",
        coreMeaning = "Named after the Sanskrit word 'katha' (story), Kathak transforms traveling bardic storytelling into exhilarating rhythmic footwork (tatkar), crisp graceful spins (chakkars), and tender expressive gestures (abhinaya).",
        historicalContext = "Born among wandering North Indian storytellers ('kathakars') in ancient temple courtyards, Kathak later blossomed in Mughal royal courts—fusing devotional Krishna tales with breathtaking mathematical speed and poised elegance.",
        traditionsAndUsage = "Dancers wear up to 100–150 braided brass ankle bells (ghungroos) tuned to match the accompanying tabla cycle, pausing instantaneously on the dramatic returning beat ('sam') to audible gasps of delight.",
        funFacts = listOf(
            "The motto 'Katha kahe so kathak kahave' means: 'One who tells a story is called a Kathak.'",
            "Accomplished dancers can execute dozens of crisp high-speed spins in sequence while stopping cleanly on a single chime.",
            "Flowing embroidered anarkali costumes flare like blooming lotus petals mid-spin."
        ),
        colorSymbolism = listOf(
            ColorMeaning("Anarkali Crimson", 0xFF9C2C46, "Swirling royal court silk"),
            ColorMeaning("Ghungroo Brass", 0xFFE0B04A, "Musical ankle bells keeping tala"),
            ColorMeaning("Ivory Gold", 0xFFF5EFE4, "Delicate embroidered bodice borders")
        ),
        tags = listOf("india", "dance", "kathak", "storytelling", "classical", "music", "heritage"),
        relatedIds = listOf("tabla_rhythm", "sitar_raga", "bharatanatyam_mudra", "kathakali_mask"),
        accentHex = 0xFF9C2C46,
        secondaryAccentHex = 0xFFE0B04A
    ),
    HeritageItem(
        id = "kathakali_mask",
        title = "Kathakali Dance-Drama",
        nativeOrAltName = "Kathakaḷi (കഥകളി)",
        pronunciation = "kah-thah-KAH-lee",
        category = Category.HERITAGE,
        region = Region.ASIA,
        origin = "Kerala, India",
        eraLabel = "c. 17th Century CE",
        sortYear = 1650,
        shortTagline = "Luminous emerald makeup & expressive eyes bringing epics alive",
        coreMeaning = "Kerala's monumental night-long classical dance-drama, Kathakali combines towering gilded crowns, vivid natural-mineral face painting (chutti), billowing skirts, and astonishingly nuanced eye expressions to perform timeless epics without speaking a word.",
        historicalContext = "Synthesized in 17th-century Malabar courts from earlier Krishnanattam, Koodiyattam, and Kalaripayattu martial movement traditions, performers train for years strengthening eyes, hands, and posture before stepping into candlelit courtyards.",
        traditionsAndUsage = "Make-up artists spend hours carefully building white rice-paste jaw frames and painting symbolic character palettes—green (pacha) for noble heroes, red-and-green (kathi) for complex ambition—while chenda drums echo dramatically into the dawn.",
        funFacts = listOf(
            "Traditional Kathakali face pigments are mixed naturally from rice flour, lime, turmeric, indigo, and soot.",
            "Every single eyebrow twitch and gaze shift conveys one of the nine classical emotional flavors (Navarasas).",
            "A single glowing brass lamp (nilavilakku) casts dramatic flickering warmth across the entire courtyard stage."
        ),
        colorSymbolism = listOf(
            ColorMeaning("Pacha Emerald", 0xFF28824B, "Noble heroes & quiet virtue"),
            ColorMeaning("Crown Gold", 0xFFE5B34A, "Ornate carved kireedam headgear"),
            ColorMeaning("Chutti White", 0xFFFAF4EA, "Framed rice-paste sculpted mask"),
            ColorMeaning("Kathi Vermilion", 0xFFB8322C, "Fierce passion & dramatic intensity")
        ),
        tags = listOf("india", "kerala", "dance", "kathakali", "drama", "classical", "makeup", "heritage"),
        relatedIds = listOf("onam_sadya", "bharatanatyam_mudra", "kathak_dance", "vilakku"),
        accentHex = 0xFF28824B,
        secondaryAccentHex = 0xFFE5B34A
    ),

    // --- FESTIVALS ---
    HeritageItem(
        id = "onam_sadya",
        title = "Onam Harvest Festival",
        nativeOrAltName = "Onam (ഓണം)",
        pronunciation = "OH-nahm",
        category = Category.TRADITION,
        region = Region.ASIA,
        origin = "Kerala, India",
        eraLabel = "Over 1,000 Years",
        sortYear = 900,
        shortTagline = "Ten days of floral Pookalam rings, boat races & grand feasts",
        coreMeaning = "Celebrated across Kerala by communities of every faith, Onam welcomes the mythical golden age of generous King Mahabali—honoring harmony, abundance, equality, and lush post-monsoon greenery.",
        historicalContext = "Rooted in ancient Malayalam harvest celebrations referenced in early temple inscriptions, Onam unfolds over ten joyous days culminating on Thiruvonam—blending artistry, river athletics, and hospitality.",
        traditionsAndUsage = "Every morning families craft expanding geometric floral carpets (Pookalam) from marigold, jasmine, and hibiscus petals. Backwaters burst alive with synchronized Vallam Kali snake-boat races, rhythmic Pulikali tiger dances, and the legendary 26-dish vegetarian Onam Sadya feast served on crisp green banana leaves.",
        funFacts = listOf(
            "Over 100 oarsmen paddle giant 100-foot wooden Chundan Vallam snake boats in unison to lively Vanchipattu boat songs.",
            "Fresh floral Pookalam circles grow wider day by day—culminating in intricate 10-ring mandala designs.",
            "Onam unites Hindu, Christian, and Muslim neighbors across Kerala in shared feasts and songs."
        ),
        colorSymbolism = listOf(
            ColorMeaning("Kasavu Ivory", 0xFFFAF4EA, "Signature crisp Kerala cotton & gold"),
            ColorMeaning("Marigold Gold", 0xFFE59E24, "Expanding Pookalam floral rings"),
            ColorMeaning("Backwater Green", 0xFF2D7D4E, "Lush coconut groves & banana leaf")
        ),
        tags = listOf("india", "kerala", "festival", "onam", "harvest", "food", "pookalam", "boat race"),
        relatedIds = listOf("kathakali_mask", "masala_thali", "pongal", "kolam_star"),
        accentHex = 0xFF2D7D4E,
        secondaryAccentHex = 0xFFE59E24,
        seasonOrTiming = "August – September (Malayalam Month of Chingam)"
    ),
    HeritageItem(
        id = "navratri_garba",
        title = "Navratri & Garba Circle Dance",
        nativeOrAltName = "Navratri / Garba (नवरात्रि / ગરબા)",
        pronunciation = "nahv-RAH-tree / GAHR-bah",
        category = Category.TRADITION,
        region = Region.ASIA,
        origin = "Gujarat & Across India",
        eraLabel = "Over 1,000 Years",
        sortYear = 1000,
        shortTagline = "Nine glowing nights of spinning concentric rhythm & dandiya sticks",
        coreMeaning = "Honoring the nurturing energy of the divine feminine (Shakti), Navratri transforms autumn evenings into exuberant communal circles. As dancers clap and twirl around a glowing perforated clay lamp (garbha deep), every step celebrates cycles of life, courage, and shared joy.",
        historicalContext = "Derived from Sanskrit 'nava ratri' ('nine nights') and 'garba' (meaning 'womb' or 'inner vessel of light'), Gujarat's luminous Garba circles evolved alongside Bengal's grand Durga Puja, Karnataka's Mysuru Dasara, and South India's artistic Golu doll displays.",
        traditionsAndUsage = "Dressed in mirrored chaniya cholis and vibrant kediyus, communities gather beneath twinkling lights to dance concentric Garba rings followed by lively rhythmic Dandiya Raas pairs tapping painted wooden sticks to folk dhol beats.",
        funFacts = listOf(
            "In 2023, UNESCO inscribed Gujarat's Garba tradition on its Representative List of Intangible Cultural Heritage of Humanity.",
            "The concentric circular motion honors continuous cosmic rhythm around a single steady inner flame.",
            "In Tamil Nadu and Karnataka, parallel Navratri celebrations brighten homes with artistic multi-tiered Golu doll displays."
        ),
        colorSymbolism = listOf(
            ColorMeaning("Bandhani Magenta", 0xFFC2306E, "Vibrant swirling festival skirts"),
            ColorMeaning("Mirror Gold", 0xFFE5B34A, "Shimmering abhla embroidery reflecting lamps"),
            ColorMeaning("Peacock Teal", 0xFF1F7A82, "Radiant dhol-lit autumn nights")
        ),
        tags = listOf("india", "gujarat", "festival", "dance", "garba", "navratri", "unesco", "music"),
        relatedIds = listOf("diwali", "holi", "kathak_dance", "kolam_star"),
        accentHex = 0xFFC2306E,
        secondaryAccentHex = 0xFFE5B34A,
        seasonOrTiming = "September – October (Nine Autumn Nights)",
        unescoOrStatus = "UNESCO Intangible Cultural Heritage (2023)"
    )
)
