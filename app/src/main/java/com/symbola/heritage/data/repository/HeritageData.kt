package com.symbola.heritage.data.repository

import com.symbola.heritage.data.model.Category
import com.symbola.heritage.data.model.ColorMeaning
import com.symbola.heritage.data.model.HeritageItem
import com.symbola.heritage.data.model.Region

internal val heritageItems: List<HeritageItem> = listOf(
    HeritageItem(
        id = "zellige",
        title = "Moroccan Zellige Tilework",
        nativeOrAltName = "Zellij (الزليج)",
        pronunciation = "zel-LEEZH",
        category = Category.HERITAGE,
        region = Region.MIDDLE_EAST,
        origin = "Fez & Marrakech, Morocco",
        eraLabel = "c. 10th Century CE",
        sortYear = 1000,
        shortTagline = "Hand-chiseled geometric mosaics shimmering in sunlight",
        coreMeaning = "Zellige transforms humble clay tiles into breathtaking mathematical tapestries radiating unity, infinity, and serene order. Every star polygon grows silently from compass circles without a single wasted angle.",
        historicalContext = "Flourishing across Moorish Andalusia and Marinid Morocco from the 10th to 14th centuries, master artisans (maâlems) in Fez still preserve techniques passed hand-to-hand across generations—working entirely by memory and trained intuition.",
        traditionsAndUsage = "Enamelled clay slabs are baked in olive-pit kilns, hand-chiseled piece by piece with a sharp iron hammer (menqach), and laid face-down inside wooden frames before plaster binds them together into fountains, courtyard walls, and mosque arches.",
        funFacts = listOf(
            "Authentic Fez zellige displays subtle organic variation in shade and angle, allowing sunlight to dance softly across the surface.",
            "Master craftsmen can spend decades training to lay complex 16-, 24-, and 48-point star rosettes cleanly.",
            "Some historic courtyards contain more than 300 hand-cut tiles within a single square meter."
        ),
        colorSymbolism = listOf(
            ColorMeaning("Fez Cobalt", 0xFF1A4F8B, "Cool skies & tranquil contemplation"),
            ColorMeaning("Emerald Glaze", 0xFF1E6E58, "Oasis greenery & renewal"),
            ColorMeaning("Saffron Clay", 0xFFD49228, "Warmth of sunlit earth"),
            ColorMeaning("Chalk White", 0xFFF5F0E6, "Clarity reflecting desert light")
        ),
        tags = listOf("morocco", "mosaic", "geometry", "craft", "architecture", "tile", "fez"),
        relatedIds = listOf("hamsa", "nazar", "persian_carpet", "talavera"),
        accentHex = 0xFF1A4F8B,
        secondaryAccentHex = 0xFF1E6E58
    ),
    HeritageItem(
        id = "block_printing",
        title = "Indian Hand Block Printing",
        nativeOrAltName = "Chhipa / Ajrakh / Bagru",
        pronunciation = "ahj-RAHK",
        category = Category.HERITAGE,
        region = Region.ASIA,
        origin = "Rajasthan & Gujarat, India",
        eraLabel = "Over 1,000 Years",
        sortYear = 1000,
        shortTagline = "Hand-carved teak stamps dancing in natural indigo & madder",
        coreMeaning = "Every meter of hand-block-printed cotton holds the steady heartbeat of artisan hands—carving botanical blooms in teakwood and aligning dozens of natural dye passes in rhythmic harmony with sun, river, and soil.",
        historicalContext = "Archaeological textile fragments trace resist-dyed Indian block prints back millennia along ancient Red Sea and Silk Road trade networks. Communities in Bagru, Sanganer, Kutch (Ajrakhpur), and Machilipatnam honed distinct signatures from deep star-indigo geometries to delicate floral vines.",
        traditionsAndUsage = "Craftsmen carve separate wooden stamps for outline, background, and accent petals. Fabrics are washed, treated with iron, pomegranate rind, or myrobalan, stamped rhythmically in sequence, and sun-cured across sandy riverbeds.",
        funFacts = listOf(
            "Authentic Ajrakh printing can involve 14 to 16 separate washing, dyeing, and stamping stages across several weeks.",
            "Artisans test alignment purely by eye and slight carved notch marks along each block's edge.",
            "Soft faint overlaps between stamp edges are prized signatures verifying genuine hand-pressed heritage."
        ),
        colorSymbolism = listOf(
            ColorMeaning("Natural Indigo", 0xFF1F3B68, "Deep night sky & enduring craft"),
            ColorMeaning("Madder Root", 0xFF9E3A2C, "Warm terracotta earth"),
            ColorMeaning("Turmeric Ochre", 0xFFD4962C, "Sunlit riverbanks & renewal")
        ),
        tags = listOf("india", "textile", "craft", "indigo", "rajasthan", "ajrakh", "artisan"),
        relatedIds = listOf("kolam_star", "holi", "kente", "persian_carpet"),
        accentHex = 0xFF1F3B68,
        secondaryAccentHex = 0xFF9E3A2C
    ),
    HeritageItem(
        id = "talavera",
        title = "Mexican Talavera Pottery",
        nativeOrAltName = "Talavera Poblana",
        pronunciation = "tah-lah-VEH-rah",
        category = Category.HERITAGE,
        region = Region.AMERICAS,
        origin = "Puebla & Tlaxcala, Mexico",
        eraLabel = "c. 16th Century CE",
        sortYear = 1550,
        shortTagline = "Luminous tin-glazed ceramics fusing Indigenous & global craft",
        coreMeaning = "Born from a vivid cross-cultural dialogue in 16th-century Puebla, Talavera weaves Spanish majolica glazing, Moorish geometric rhythm, Chinese porcelain poise, and Indigenous Mexican botanical artistry into unmistakable heirloom ceramics.",
        historicalContext = "Using mineral-rich clays excavated solely from local valleys, master workshops follow strict 16th-century guild standards verified by geographic origin protection—hand-throwing each vessel, brushing creamy tin glaze, and painting natural mineral pigments freehand.",
        traditionsAndUsage = "Iconic cobalt-blue, terracotta, emerald, and warm golden tiles dress Puebla's historic church domes, kitchen backsplashes, courtyard benches, and celebratory serving platters.",
        funFacts = listOf(
            "Authentic certified Talavera may only use six traditional mineral colors: blue, yellow, black, green, orange, and mauve.",
            "Each vessel is kiln-fired twice, fusing painted pigments directly beneath a glassy protective glaze.",
            "UNESCO inscribed Puebla and Tlaxcala's Talavera artisanal processes as Intangible Cultural Heritage."
        ),
        colorSymbolism = listOf(
            ColorMeaning("Puebla Cobalt", 0xFF1A4B84, "Signature heirloom glaze"),
            ColorMeaning("Marigold Yellow", 0xFFD99622, "Warm sunlit Mexican courtyards"),
            ColorMeaning("Cream Tin Glaze", 0xFFF7F2E8, "Pure luminous porcelain surface")
        ),
        tags = listOf("mexico", "ceramics", "pottery", "craft", "americas", "cobalt", "tile"),
        relatedIds = listOf("dia_de_los_muertos", "zellige", "kintsugi", "chakana"),
        accentHex = 0xFF1A4B84,
        secondaryAccentHex = 0xFFD99622,
        unescoOrStatus = "UNESCO Intangible Cultural Heritage (2019)"
    ),
    HeritageItem(
        id = "tartan",
        title = "Scottish Tartan",
        nativeOrAltName = "Breacan (Scottish Gaelic)",
        pronunciation = "TAHR-tun",
        category = Category.HERITAGE,
        region = Region.EUROPE,
        origin = "Scottish Highlands, Europe",
        eraLabel = "c. 3rd Century CE",
        sortYear = 250,
        shortTagline = "Crisscrossing woven setts echoing clan land & memory",
        coreMeaning = "Formed by interlocking horizontal and vertical bands of colored wool threads (a 'sett'), Scottish Tartan expresses regional heritage, natural dye craft, and collective identity across families and communities.",
        historicalContext = "The oldest surviving plaid fragment in Scotland—the Falkirk tartan—dates back roughly 1,800 years. Early Highland weavers derived rich moss, heather, birch, and lichen tones from plants gathered directly in their surrounding glens.",
        traditionsAndUsage = "Worn today as pleated kilts, ceremonial sashes, scarves, and contemporary tailoring at weddings, Highland Games, and ceilidh dances, every registered sett carries an archival story recorded in the Scottish Register of Tartans.",
        funFacts = listOf(
            "Over 7,000 officially recorded tartan patterns exist today—from ancient clan designs to city, university, and commemorative setts.",
            "In authentic twill tartan, crossing two different colors naturally creates a balanced third blended hue.",
            "The word 'tartan' may link to the Gaelic 'tarsuinn,' meaning 'across' or 'crisscrossed.'"
        ),
        colorSymbolism = listOf(
            ColorMeaning("Glen Moss", 0xFF285943, "Highland valleys & pine forests"),
            ColorMeaning("Heather Crimson", 0xFF8F2A32, "Warm resolve & wild blossoms"),
            ColorMeaning("Loch Navy", 0xFF1F3859, "Deep northern waters & dusk")
        ),
        tags = listOf("scotland", "europe", "textile", "weaving", "clan", "wool", "craft"),
        relatedIds = listOf("triquetra", "kente", "fleur_de_lis", "block_printing"),
        accentHex = 0xFF285943,
        secondaryAccentHex = 0xFF8F2A32
    ),
    HeritageItem(
        id = "tea_ceremony",
        title = "Japanese Tea Ceremony",
        nativeOrAltName = "Chadō / Chanoyu (茶道)",
        pronunciation = "CHAH-doh",
        category = Category.HERITAGE,
        region = Region.ASIA,
        origin = "Japan",
        eraLabel = "c. 16th Century CE",
        sortYear = 1560,
        shortTagline = "Harmony, respect, purity, and tranquility in one bowl",
        coreMeaning = "Literally 'The Way of Tea,' Chadō elevates sharing a simple bowl of whisked matcha into a quiet choreography of hospitality and mindfulness—anchored by four principles: Wa (harmony), Kei (respect), Sei (purity), and Jaku (tranquility).",
        historicalContext = "Codified by 16th-century tea master Sen no Rikyū, Chanoyu brought Zen awareness into rustic small tearooms where guests entered through a low sliding door (nijiriguchi), temporarily setting aside social rank to meet simply as equals.",
        traditionsAndUsage = "Every detail reflects the passing season—hanging scroll calligraphy, a single bud arranged gracefully in a vase (chabana), handcrafted ceramic bowls (chawan), bamboo whisk (chasen), and delicate seasonal sweets (wagashi) preceding the emerald tea.",
        funFacts = listOf(
            "Guests gently rotate the tea bowl twice before sipping so they avoid placing their lips on the artwork's treasured front face.",
            "The quiet 'kintsugi' mending craft flourished deeply alongside historic tearoom appreciation.",
            "Tearoom kettles are tuned to produce a soft whistling hiss reminiscent of wind stirring through pine trees ('matsukaze')."
        ),
        colorSymbolism = listOf(
            ColorMeaning("Matcha Emerald", 0xFF4F7A44, "Vital calm & grounded presence"),
            ColorMeaning("Bamboo Ochre", 0xFFB8965A, "Humble natural craft"),
            ColorMeaning("Iron Kettle", 0xFF2B2724, "Quiet endurance & warmth")
        ),
        tags = listOf("japan", "tea", "hospitality", "zen", "mindfulness", "ceremony", "heritage"),
        relatedIds = listOf("enso", "kintsugi", "hanami", "yin_yang"),
        accentHex = 0xFF4F7A44,
        secondaryAccentHex = 0xFF2B2724
    ),
    HeritageItem(
        id = "subak",
        title = "Balinese Subak Irrigation",
        nativeOrAltName = "Subak System (Bali)",
        pronunciation = "SOO-bahk",
        category = Category.HERITAGE,
        region = Region.ASIA,
        origin = "Bali, Indonesia",
        eraLabel = "c. 9th Century CE",
        sortYear = 900,
        shortTagline = "Emerald rice terraces sustained by sacred shared water",
        coreMeaning = "Subak is a living thousand-year-old cooperative water-sharing system rooted in Tri Hita Karana—harmony between people, nature, and the sacred realm. Rather than competing for mountain streams, neighboring villages share water equitably through terraced shrines and canals.",
        historicalContext = "Carved along volcanic river valleys of Bali since the 9th century, interlocking bamboo channels, stone tunnels, and water temples link hundreds of farming families across breathtaking cascading emerald paddies like Jatiluwih and Tegallalang.",
        traditionsAndUsage = "Farmers gather regularly at water temples to synchronize planting calendars—naturally managing pests and conserving mountain springs through collective trust rather than heavy chemicals.",
        funFacts = listOf(
            "Anthropologists demonstrated that temple-coordinated planting cycles naturally starve rice pests across entire watersheds.",
            "Each Subak cooperative operates democratically, granting equal voice regardless of farm size.",
            "UNESCO inscribed Bali's Cultural Landscape of Subak Water Temples as a World Heritage Site."
        ),
        colorSymbolism = listOf(
            ColorMeaning("Terrace Jade", 0xFF3A7D44, "Living volcanic fertility"),
            ColorMeaning("Spring Aqua", 0xFF2E8B96, "Shared sacred mountain water"),
            ColorMeaning("Volcanic Basalt", 0xFF3A3532, "Resilient carved stone shrines")
        ),
        tags = listOf("bali", "indonesia", "ecology", "water", "farming", "heritage", "community"),
        relatedIds = listOf("songkran", "lotus", "tree_of_life", "mandala"),
        accentHex = 0xFF3A7D44,
        secondaryAccentHex = 0xFF2E8B96,
        unescoOrStatus = "UNESCO World Heritage Site (2012)"
    ),
    HeritageItem(
        id = "griot",
        title = "West African Griot Tradition",
        nativeOrAltName = "Jeli / Griot (Mande Heritage)",
        pronunciation = "GREE-oh",
        category = Category.HERITAGE,
        region = Region.AFRICA,
        origin = "Mali, Senegal, Gambia & Guinea",
        eraLabel = "c. 13th Century CE",
        sortYear = 1235,
        shortTagline = "Living libraries carrying centuries of history in song",
        coreMeaning = "Known locally as jeliw, West African griots are hereditary historians, poets, peacemakers, and master musicians—entrusted with safeguarding genealogies, epics, and civic wisdom entirely through voice, memory, and rhythm.",
        historicalContext = "Rising to prominence in the medieval Mali Empire, griots chronicled legendary figures such as Sundiata Keita across generations—proving that oral libraries can preserve subtle history with extraordinary poise and emotional depth.",
        traditionsAndUsage = "Accompanying storytelling on the 21-string kora harp-lute, resonant wooden balafon, or plucked ngoni, griots grace naming ceremonies, weddings, reconciliations, and festivals—weavers of community memory.",
        funFacts = listOf(
            "An oft-quoted West African proverb says: 'When an old griot dies, a library burns down.'",
            "The kora's glowing gourd resonator and 21 hand-strung chords bridge melody, bass, and percussive rhythm simultaneously.",
            "Famed Mali Empire epics preserved by jeliw continue to be performed publicly at cultural gatherings today."
        ),
        colorSymbolism = listOf(
            ColorMeaning("Calabash Ochre", 0xFFC27A2C, "Resonant wood & warm voice"),
            ColorMeaning("Kente Gold", 0xFFD9A129, "Treasured ancestral knowledge"),
            ColorMeaning("Indigo Dusk", 0xFF233B5E, "Fireside evening storytelling")
        ),
        tags = listOf("africa", "mali", "senegal", "music", "storytelling", "history", "oral tradition"),
        relatedIds = listOf("sankofa", "gye_nyame", "kente", "georgian_polyphony"),
        accentHex = 0xFFB86B22,
        secondaryAccentHex = 0xFF233B5E
    ),
    HeritageItem(
        id = "georgian_polyphony",
        title = "Georgian Polyphonic Singing",
        nativeOrAltName = "Mravalzhamieri (მრავალჟამიერი)",
        pronunciation = "mrah-vahl-zhah-mee-EH-ree",
        category = Category.HERITAGE,
        region = Region.EUROPE,
        origin = "Georgia (Caucasus)",
        eraLabel = "Over 2,000 Years",
        sortYear = 100,
        shortTagline = "Interlocking three-voice mountain harmonies built to echo",
        coreMeaning = "Without a single instrument, Georgian polyphonic singing intertwines three distinct melodic voices—creating crystalline resonance that reflects rugged alpine hospitality, shared joy, and resilient community spirit.",
        historicalContext = "Flourishing across isolated valleys of the Caucasus Mountains before spreading into ancient church liturgy and harvest feasts (supra), distinct regional styles range from bold drone harmonies in Kartli-Kakheti to agile soaring yodels (krimanchuli) in Guria.",
        traditionsAndUsage = "Songs accompany every milestone of life: lullabies, threshing wheat, healing prayers, wedding toasts led by a tamada (toastmaster), and celebratory farewell blessings ('Mravalzhamieri'—'Wishing you many long years').",
        funFacts = listOf(
            "In 1977, the traditional Georgian folk song 'Chakrulo' was selected among 27 human musical treasures placed aboard NASA's Voyager Golden Record.",
            "Every region in Georgia maintains its own harmonic dialect shaped by surrounding valleys and acoustics.",
            "Three singers standing close shoulder-to-shoulder tune naturally into shimmering overtones rarely heard in piano-tempered music."
        ),
        colorSymbolism = listOf(
            ColorMeaning("Saperavi Wine", 0xFF6B2737, "Ancient supra hospitality & toast"),
            ColorMeaning("Caucasus Slate", 0xFF3E4E5E, "Echoing alpine stone peaks"),
            ColorMeaning("Harvest Wheat", 0xFFD4A244, "Warm communal celebration")
        ),
        tags = listOf("georgia", "europe", "music", "harmony", "voice", "hospitality", "heritage"),
        relatedIds = listOf("griot", "waitangi", "triquetra", "nowruz"),
        accentHex = 0xFF6B2737,
        secondaryAccentHex = 0xFF3E4E5E,
        unescoOrStatus = "UNESCO Intangible Cultural Heritage"
    ),
    HeritageItem(
        id = "persian_carpet",
        title = "Persian Carpet Weaving",
        nativeOrAltName = "Farsh-e Irani (فرش ایرانی)",
        pronunciation = "FAHRSH-eh ee-RAH-nee",
        category = Category.HERITAGE,
        region = Region.MIDDLE_EAST,
        origin = "Iran (Persia)",
        eraLabel = "c. 500 BCE (Pazyryk Carpet)",
        sortYear = -500,
        shortTagline = "Hand-knotted wool gardens echoing paradise courtyards",
        coreMeaning = "A hand-knotted Persian carpet is literally a portable sanctuary—translating walled paradise gardens, lotus medallions, flowing streams, and woven poetry into warm architectural textiles built to outlast centuries.",
        historicalContext = "The world's oldest surviving knotted pile rug, the Pazyryk Carpet (c. 400 BCE), already displays remarkable fine Persian knot density and stylized deer borders. Historic cities including Tabriz, Isfahan, Kashan, Nain, and Qashqai nomadic looms each preserve iconic palettes and storytelling motifs.",
        traditionsAndUsage = "Weavers tie thousands of individual wool or silk knots row by row across vertical looms, guided by rhythmic sung chants ('naqsheh-khani') reading encoded pattern charts. A celebrated 'Garden Carpet' mirrors four sunlit quadrants crossed by water channels.",
        funFacts = listOf(
            "Museum-grade silk carpets can contain over 1,000 tiny hand-tied knots inside a single square inch.",
            "Natural dyes extracted from saffron, pomegranate peel, walnut hull, indigo, and madder deepen gracefully into richer luster as decades pass.",
            "Traditional weavers occasionally include a tiny deliberate imperfection—honoring humility before nature's perfection."
        ),
        colorSymbolism = listOf(
            ColorMeaning("Madder Crimson", 0xFF8F2D28, "Warm courtyard hospitality"),
            ColorMeaning("Isfahan Indigo", 0xFF1F3C63, "Twilight skies & stillness"),
            ColorMeaning("Saffron Gold", 0xFFD0982C, "Luminous garden lanterns"),
            ColorMeaning("Olive Sage", 0xFF4A6B4C, "Evergreen cypress endurance")
        ),
        tags = listOf("iran", "persia", "carpet", "weaving", "craft", "garden", "heritage"),
        relatedIds = listOf("nowruz", "zellige", "block_printing", "tree_of_life"),
        accentHex = 0xFF8F2D28,
        secondaryAccentHex = 0xFFD0982C,
        unescoOrStatus = "UNESCO Intangible Cultural Heritage"
    ),
    HeritageItem(
        id = "kyoto_machiya",
        title = "Kyoto Machiya Townhouses",
        nativeOrAltName = "Kyōmachiya (京町家)",
        pronunciation = "kyoh-MAH-chee-yah",
        category = Category.HERITAGE,
        region = Region.ASIA,
        origin = "Kyoto, Japan",
        eraLabel = "c. 17th Century CE",
        sortYear = 1620,
        shortTagline = "Wooden lattice homes breathing naturally with every season",
        coreMeaning = "Traditional Kyoto machiya townhouses harmonize architecture, craft, and climate. Delicate cedar lattice screens (kōshi), pocket moss gardens (tsuboniwa), and earthen walls let cooling breezes drift gracefully through narrow urban lots without noisy machinery.",
        historicalContext = "Historically housing Kyoto's kimono weavers, incense blenders, tea merchants, and ceramicists, machiya feature a front storefront blending seamlessly into calm tatami living quarters overlooking a quiet inner courtyard garden.",
        traditionsAndUsage = "During seasonal transitions, residents swap heavy winter paper screens for breezy split-bamboo sudare blinds—continuing an urban rhythm tuned delicately to summer heat, autumn foliage, and winter hush.",
        funFacts = listOf(
            "Because historic city taxes were assessed by street frontage width, clever merchants built deep narrow lots nicknamed 'unagi no nedoko' ('eel's bed').",
            "Traditional wooden joinery fits structural cedar beams together tightly with interlocking notches rather than steel nails.",
            "Moss-carpeted pocket gardens draw cool air softly across shaded corridors on humid July afternoons."
        ),
        colorSymbolism = listOf(
            ColorMeaning("Aged Cedar", 0xFF5E402E, "Warm timber patina over centuries"),
            ColorMeaning("Moss Garden", 0xFF4A6B46, "Quiet tsuboniwa coolness"),
            ColorMeaning("Shoji Paper", 0xFFF5EFE4, "Soft diffused daylight")
        ),
        tags = listOf("japan", "kyoto", "architecture", "woodcraft", "garden", "heritage", "design"),
        relatedIds = listOf("torii", "tea_ceremony", "hanami", "subak"),
        accentHex = 0xFF5E402E,
        secondaryAccentHex = 0xFF4A6B46
    )
)
