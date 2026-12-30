package com.symbola.heritage.data.repository

import com.symbola.heritage.data.model.Category
import com.symbola.heritage.data.model.ColorMeaning
import com.symbola.heritage.data.model.HeritageItem
import com.symbola.heritage.data.model.Region

internal val symbolItems: List<HeritageItem> = listOf(
    HeritageItem(
        id = "lotus",
        title = "Sacred Lotus",
        nativeOrAltName = "Padma (पद्म) / Nelumbo nucifera",
        pronunciation = "PAHD-mah",
        category = Category.SYMBOL,
        region = Region.ASIA,
        origin = "India & Ancient Egypt",
        eraLabel = "c. 2500 BCE",
        sortYear = -2500,
        shortTagline = "Purity rising unstained from muddy waters",
        coreMeaning = "The lotus embodies spiritual awakening, purity, resilience, and renewal. Because its roots grow in dark silt yet its blossoms open immaculate above the waterline, it became a timeless metaphor for rising above hardship with grace.",
        historicalContext = "In South Asia, the lotus is woven deeply into Hindu, Buddhist, and Jain iconography, serving as the sacred seat of deities such as Lakshmi, Saraswati, Brahma, and the Buddha. Simultaneously, in Ancient Egypt, the blue water lily (Nymphaea caerulea) symbolized the rising sun, rebirth, and the union of Upper and Lower Egypt.",
        traditionsAndUsage = "Lotus motifs crown temple domes, inspire rangoli and kolam courtyard designs, and adorn silk saris and bridal jewelry. During Diwali, devotees offer fresh lotus blooms to invite prosperity and clarity of mind. In East Asian gardens and Zen monasteries, lotus ponds encourage quiet contemplation.",
        funFacts = listOf(
            "Lotus petals have a microscopic wax structure that repels water and mud — scientists call this the 'lotus effect'.",
            "A lotus seed excavated from a dry lakebed in China successfully germinated after roughly 1,300 years.",
            "In Buddhist symbolism, the color of a lotus conveys a distinct stage: white for purity, pink for the Buddha, red for compassion, and blue for wisdom."
        ),
        colorSymbolism = listOf(
            ColorMeaning("White", 0xFFF5EFE6, "Spiritual perfection & quiet mind"),
            ColorMeaning("Rose Pink", 0xFFD97281, "Supreme devotion & inner harmony"),
            ColorMeaning("Gold", 0xFFC48F2A, "Enlightenment & divine grace"),
            ColorMeaning("Deep Teal", 0xFF1E4D4E, "Still waters & infinite wisdom")
        ),
        tags = listOf("purity", "awakening", "buddhism", "hinduism", "egypt", "flower", "resilience"),
        relatedIds = listOf("mandala", "kolam_star", "ankh", "diwali"),
        accentHex = 0xFFB84C65,
        secondaryAccentHex = 0xFFC48F2A
    ),
    HeritageItem(
        id = "yin_yang",
        title = "Yin & Yang",
        nativeOrAltName = "Taijitu (太極圖)",
        pronunciation = "TY-jee-too",
        category = Category.SYMBOL,
        region = Region.ASIA,
        origin = "Ancient China",
        eraLabel = "c. 4th Century BCE",
        sortYear = -350,
        shortTagline = "Complementary opposites in dynamic harmony",
        coreMeaning = "The Taijitu represents the ceaseless interplay of dual forces in nature: Yin (shadow, stillness, cool, receptive) and Yang (light, motion, warmth, active). Neither exists in isolation; each holds the seed of the other and transforms into it continuously.",
        historicalContext = "Rooted in early Chinese cosmology and the I Ching (Book of Changes), the concept of Yin and Yang matured during the Warring States period and was formalized by Daoist thinkers. The familiar swirling black-and-white circle appeared in Song Dynasty Neo-Confucian philosophy around the 11th century CE.",
        traditionsAndUsage = "Yin-Yang principles shape traditional Chinese medicine (balancing warmth and coolness), feng shui spatial design, culinary pairings, and martial arts such as Tai Chi. Calligraphers, architects, and landscape painters arrange empty space (Yin) and solid ink or stone (Yang) to evoke living balance.",
        funFacts = listOf(
            "The S-curve dividing the circle shows movement rather than a rigid wall, reminding viewers that harmony is always shifting.",
            "Originally, 'yin' referred to the shady north slope of a hill and 'yang' to the sunlit south slope.",
            "The Taegeuk emblem at the center of South Korea's national flag evolved from the same cosmological tradition."
        ),
        colorSymbolism = listOf(
            ColorMeaning("Ink Black", 0xFF1E1B18, "Yin — depth, rest & hidden potential"),
            ColorMeaning("Rice Paper", 0xFFF7F2E7, "Yang — clarity, warmth & expression"),
            ColorMeaning("Vermilion", 0xFF9E3E2A, "Vital qi energy connecting both halves")
        ),
        tags = listOf("balance", "daoism", "china", "harmony", "philosophy", "tai chi", "duality"),
        relatedIds = listOf("enso", "endless_knot", "lunar_new_year", "tea_ceremony"),
        accentHex = 0xFF2B2724,
        secondaryAccentHex = 0xFF9E3E2A
    ),
    HeritageItem(
        id = "ankh",
        title = "The Ankh",
        nativeOrAltName = "Key of Life (ꜥnḫ)",
        pronunciation = "AHNK",
        category = Category.SYMBOL,
        region = Region.AFRICA,
        origin = "Ancient Egypt",
        eraLabel = "c. 3000 BCE",
        sortYear = -3000,
        shortTagline = "Eternal breath, vitality, and the living Nile",
        coreMeaning = "The Ankh is the ancient Egyptian hieroglyph for 'life.' Combining a tear-drop loop above a cross bar, it signified both mortal vitality and the eternal breath of the gods, linking heaven, earth, and the waters of the Nile.",
        historicalContext = "Appearing as early as the First Dynasty (c. 3000 BCE), the Ankh is one of the oldest continuously recognizable symbols in human history. Temple reliefs depict deities such as Isis, Osiris, and Aten extending the Ankh toward a pharaoh's nostrils to bestow divine breath. Later, early Egyptian Coptic Christians adapted its form as the 'crux ansata.'",
        traditionsAndUsage = "Ancient Egyptians carried Ankh amulets, crafted bronze mirrors in its shape, and painted it inside tomb chambers to safeguard souls on their journey to the afterlife. Today, it remains a celebrated emblem of African heritage, continuity, and life force across art, literature, and jewelry.",
        funFacts = listOf(
            "The word 'ankh' also meant 'mirror' and 'floral bouquet' in ancient Egyptian, symbolizing reflection and flourishing life.",
            "In hieroglyphs, the Ankh sits at the root of phrases like 'Ankh-Udja-Seneb' (May you have life, prosperity, and health).",
            "Tutankhamun's gilded mirror case was sculpted directly in the silhouette of a monumental Ankh."
        ),
        colorSymbolism = listOf(
            ColorMeaning("Sun Gold", 0xFFC48F2A, "Imperishable divine radiance"),
            ColorMeaning("Lapis Blue", 0xFF1F4E79, "Celestial heavens & the Nile"),
            ColorMeaning("Carnelian", 0xFFA63D2B, "Warmth of living blood & energy")
        ),
        tags = listOf("egypt", "life", "eternity", "hieroglyph", "africa", "protection", "nile"),
        relatedIds = listOf("eye_of_horus", "scarab", "ouroboros", "lotus"),
        accentHex = 0xFFC48F2A,
        secondaryAccentHex = 0xFF1F4E79
    ),
    HeritageItem(
        id = "torii",
        title = "Torii Gate",
        nativeOrAltName = "Torii (鳥居)",
        pronunciation = "TOH-ree-ee",
        category = Category.SYMBOL,
        region = Region.ASIA,
        origin = "Japan",
        eraLabel = "c. 900 CE",
        sortYear = 900,
        shortTagline = "Threshold between the everyday and the sacred",
        coreMeaning = "Standing at the entrance to Shinto shrines, a Torii marks the ceremonial boundary between the mundane world and the dwelling place of kami (sacred spirits). Passing beneath it invites mindfulness, respect, and quiet renewal.",
        historicalContext = "Literary records from the Heian period (922 CE) mention Torii, though wooden ceremonial gates likely predate written chronicles. The name translates literally to 'bird perch,' linked to myths in which roosters sang to coax the sun goddess Amaterasu back from a cave, restoring light to the world.",
        traditionsAndUsage = "Visitors customarily bow slightly before stepping through a Torii and walk along the sides of the path rather than the exact center, which is reserved for the kami. At Fushimi Inari Taisha in Kyoto, thousands of vermilion Senbon Torii form winding glowing tunnels donated by grateful communities.",
        funFacts = listOf(
            "Vermilion red (shu-iro) is painted on many Torii to ward off misfortune and echo the vibrancy of sunrise.",
            "The iconic floating Torii of Itsukushima Shrine is built from decay-resistant camphor wood and appears suspended at high tide.",
            "More than twenty distinct architectural Torii styles exist, broadly grouped into straight-beamed Shinmei and gracefully curved Myojin."
        ),
        colorSymbolism = listOf(
            ColorMeaning("Vermilion", 0xFFC0392B, "Protection, vitality & dawn"),
            ColorMeaning("Charcoal", 0xFF221E1B, "Grounding stability of base stones"),
            ColorMeaning("Hinoki Wood", 0xFFD9BA8C, "Natural purity & reverence for forests")
        ),
        tags = listOf("japan", "shinto", "architecture", "gate", "sacred", "kyoto", "threshold"),
        relatedIds = listOf("enso", "daruma", "hanami", "kintsugi"),
        accentHex = 0xFFC0392B,
        secondaryAccentHex = 0xFF231F1C
    ),
    HeritageItem(
        id = "nazar",
        title = "Evil Eye (Nazar)",
        nativeOrAltName = "Nazar Boncuğu / Mati (Μάτι)",
        pronunciation = "NAH-zar",
        category = Category.SYMBOL,
        region = Region.MIDDLE_EAST,
        origin = "Anatolia, Greece & Levant",
        eraLabel = "c. 1500 BCE",
        sortYear = -1500,
        shortTagline = "Watchful cobalt talisman guarding against envy",
        coreMeaning = "The Nazar is a protective eye-shaped amulet believed to deflect the gaze of jealousy or unintended ill will (the 'evil eye'). Rather than cursing others, it absorbs negative energy so homes, newborns, and journeys remain blessed.",
        historicalContext = "Beads resembling watchful eyes date back to Mesopotamia and Phoenicia over 3,500 years ago. As Aegean and Silk Road trade expanded, glassmakers in Anatolia and the Mediterranean perfected the concentric cobalt-blue glass bead known in Turkish as 'nazar boncuğu' and in Greek as 'mati.'",
        traditionsAndUsage = "In Turkey, Greece, Cyprus, Armenia, and across the Levant, Nazars hang above front doorways, dangle inside vehicles, and are pinned delicately to newborn babies' clothing. If a glass Nazar cracks spontaneously, tradition says it has successfully shielded its owner from misfortune.",
        funFacts = listOf(
            "Master glass artisans in İzmir, Turkey still hand-form molten cobalt glass beads in wood-fired furnaces using iron rods.",
            "The word 'nazar' traces back to Arabic meaning 'sight,' 'surveillance,' or 'attention.'",
            "Blue glass was historically prized in arid Mediterranean climates because it evoked cooling skies and scarce freshwater."
        ),
        colorSymbolism = listOf(
            ColorMeaning("Cobalt Blue", 0xFF14468E, "Shielding sky & calm energy"),
            ColorMeaning("Aegean Cyan", 0xFF2FA4C7, "Clear truth & refreshing balance"),
            ColorMeaning("Porcelain White", 0xFFF7F4EE, "Pure intention & clarity"),
            ColorMeaning("Obsidian", 0xFF14181F, "Grounding focus of the pupil")
        ),
        tags = listOf("protection", "talisman", "turkey", "greece", "mediterranean", "glass", "eye"),
        relatedIds = listOf("hamsa", "eye_of_horus", "zellige", "nowruz"),
        accentHex = 0xFF14468E,
        secondaryAccentHex = 0xFF2FA4C7
    ),
    HeritageItem(
        id = "hamsa",
        title = "Hamsa Hand",
        nativeOrAltName = "Khamsa / Hand of Fatima / Hand of Miriam",
        pronunciation = "HAHM-sah",
        category = Category.SYMBOL,
        region = Region.MIDDLE_EAST,
        origin = "North Africa & Levant",
        eraLabel = "c. 800 BCE",
        sortYear = -800,
        shortTagline = "Open palm of blessing, hospitality, and defense",
        coreMeaning = "The Hamsa is a symmetrical five-fingered palm symbolizing protection, generosity, and divine watchfulness. Shared peacefully across Muslim, Jewish, and Christian communities, its open hand welcomes peace while turning away envy.",
        historicalContext = "Archaeologists have uncovered open-hand motifs carved into Phoenician steles and Carthaginian monuments in modern-day Tunisia. Named after the Semitic word for 'five' (khamsa/hamesh), it became deeply cherished in Maghrebi, Sephardic, and Levantine art—known variously as the Hand of Fatima, the Hand of Miriam, or the Hand of Mary.",
        traditionsAndUsage = "Brass door knockers shaped like a Hamsa greet guests in Moroccan riads and Tunisian courtyards. Families hang ceramic Hamsa plaques in kitchens and living rooms, often inscribed with blessings of peace or adorned with delicate turquoise glass beads.",
        funFacts = listOf(
            "When pointed downward, many traditions view the Hamsa as inviting abundance and kindness; pointed upward, it stands guard as a shield.",
            "Its five fingers are interpreted differently across faiths: the Five Pillars of Islam, the five books of the Torah, or the five human senses united in gratitude.",
            "Carthaginian 'Sign of Tanit' carvings feature a raised hand closely echoing the Hamsa's silhouette."
        ),
        colorSymbolism = listOf(
            ColorMeaning("Turquoise", 0xFF2A9D8F, "Healing protection & serene joy"),
            ColorMeaning("Antique Brass", 0xFFC59B38, "Warm hospitality & endurance"),
            ColorMeaning("Deep Indigo", 0xFF1D3557, "Nighttime shelter & wisdom")
        ),
        tags = listOf("protection", "hospitality", "morocco", "middle east", "hand", "peace", "shared heritage"),
        relatedIds = listOf("nazar", "zellige", "persian_carpet", "eye_of_horus"),
        accentHex = 0xFF1D4E6E,
        secondaryAccentHex = 0xFFC59B38
    ),
    HeritageItem(
        id = "sankofa",
        title = "Sankofa",
        nativeOrAltName = "Adinkra Symbol (Akan)",
        pronunciation = "sahn-KOH-fah",
        category = Category.SYMBOL,
        region = Region.AFRICA,
        origin = "Ghana (Akan People)",
        eraLabel = "c. 1600 CE",
        sortYear = 1600,
        shortTagline = "Go back and fetch what wisdom you left behind",
        coreMeaning = "Sankofa teaches that learning from the past is essential for building a wise future. Often depicted as a bird turning its head backward to lift a precious egg from its back, or as an ornate double-spiral heart, it honors memory, ancestry, and humility.",
        historicalContext = "Sankofa belongs to the celebrated Adinkra visual language created by the Akan peoples of Ghana and Côte d'Ivoire. Each Adinkra stamp condenses an entire proverb, moral ethic, or historical truth into a bold, memorable geometric silhouette.",
        traditionsAndUsage = "Traditional artisans carve Sankofa motifs into calabash stamps and press them onto handwoven mourning, ceremonial, and festival cloths using dark dye boiled from badie tree bark. Today it appears in Ghanaian architecture, university crests, ironwork, and global diaspora literature.",
        funFacts = listOf(
            "In Twi, 'se wo were fi na wosankofa a yenkyi' translates as 'It is not wrong to go back for that which you have forgotten.'",
            "The egg resting on the bird's back symbolizes the promise of future generations held safely by past wisdom.",
            "Sankofa has two equally revered designs: the mythic bird form and the symmetrical stylized heart emblem."
        ),
        colorSymbolism = listOf(
            ColorMeaning("Kente Gold", 0xFFD49A2A, "Nobility, heritage & enduring truth"),
            ColorMeaning("Ebony Bark", 0xFF1E1916, "Ancestral memory & grounding strength"),
            ColorMeaning("Terracotta", 0xFF9E3E2A, "Sacred earth & life's continuity")
        ),
        tags = listOf("ghana", "adinkra", "wisdom", "ancestry", "africa", "proverb", "akan"),
        relatedIds = listOf("gye_nyame", "kente", "griot", "tree_of_life"),
        accentHex = 0xFFB86B22,
        secondaryAccentHex = 0xFF1E1916
    ),
    HeritageItem(
        id = "triquetra",
        title = "Triquetra",
        nativeOrAltName = "Trinity Knot",
        pronunciation = "try-KET-rah",
        category = Category.SYMBOL,
        region = Region.EUROPE,
        origin = "Celtic & Nordic Europe",
        eraLabel = "c. 700 CE",
        sortYear = 700,
        shortTagline = "Three unbroken arcs woven as one eternal loop",
        coreMeaning = "The Triquetra's single continuous line looping into three interlocking points symbolizes unity, interdependence, and cycles of three—mind, body, and spirit; past, present, and future; or land, sea, and sky.",
        historicalContext = "Derived from Latin meaning 'three-cornered,' the Triquetra appears on early medieval Celtic illuminated manuscripts such as the 9th-century Book of Kells, carved standing crosses in Ireland and Scotland, and Norse runestones in Scandinavia. Historians note it flourished as both a geometric marvel and a sacred Christian emblem of the Trinity.",
        traditionsAndUsage = "Modern Irish and Scottish jewelers weave the Triquetra into silver pendants, wedding bands, and hand-embroidered tartans. Stone carvers and bookbinders still prize its rhythmic symmetry as a hallmark of insular Celtic craft.",
        funFacts = listOf(
            "When encircled by a ring, the Triquetra emphasizes infinity—no single point begins or ends.",
            "In the Book of Kells, scribes drew interlaced knots so finely that some patterns require magnification to count each strand.",
            "The symbol closely echoes Germanic and Norse valknut geometries carved centuries earlier."
        ),
        colorSymbolism = listOf(
            ColorMeaning("Forest Moss", 0xFF2D5A43, "Living emerald landscapes & growth"),
            ColorMeaning("Burnished Silver", 0xFFB8BEC2, "Clarity, loyalty & moonlight"),
            ColorMeaning("Sea Slate", 0xFF2B4C59, "Depth of the northern Atlantic")
        ),
        tags = listOf("celtic", "ireland", "knot", "unity", "europe", "cycles", "manuscript"),
        relatedIds = listOf("fleur_de_lis", "tartan", "endless_knot", "tree_of_life"),
        accentHex = 0xFF2D5A43,
        secondaryAccentHex = 0xFFB08D57
    ),
    HeritageItem(
        id = "koru",
        title = "The Koru",
        nativeOrAltName = "Piko / Silver Fern Spiral (Māori)",
        pronunciation = "KOH-roo",
        category = Category.SYMBOL,
        region = Region.OCEANIA,
        origin = "Aotearoa (New Zealand)",
        eraLabel = "c. 1300 CE",
        sortYear = 1300,
        shortTagline = "Unfurling fern frond promising new beginnings",
        coreMeaning = "Inspired by the unfurling spiral of the native silver fern frond (pikopiko), the Koru represents new life, personal growth, harmony, and peaceful strength. Its inward curl honors origins even as the stem stretches outward.",
        historicalContext = "Central to Māori carving (whakairo), painting (kōwhaiwhai), and tattooing (tā moko), the Koru embodies the living link between people and the lush forests of Aotearoa. Meeting-house rafters frequently display flowing red, black, and white Koru scrolls recording tribal genealogy and natural rhythms.",
        traditionsAndUsage = "Artisans carve Koru pendants from pounamu (New Zealand jade/greenstone) and bone, often gifted to mark graduations, births, or new journeys. Its clean spiral curve is also celebrated across contemporary Pacific architecture and graphic art.",
        funFacts = listOf(
            "Because the silver fern's underside glimmers white in moonlight, Māori travelers historically used flipped fronds to mark forest trails at night.",
            "In kōwhaiwhai rafter patterns, paired Koru curls reflect balanced relationships between ancestors and descendants.",
            "Pounamu Koru carvings are traditionally given as gifts rather than bought for oneself, carrying the giver's blessing."
        ),
        colorSymbolism = listOf(
            ColorMeaning("Pounamu Jade", 0xFF2E6F56, "Vitality, reverence & earth"),
            ColorMeaning("Obsidian Black", 0xFF1F1D1B, "Potential of Te Kore (the unseen)"),
            ColorMeaning("Bone Ivory", 0xFFF2ECE1, "Light, clarity & unfolding peace")
        ),
        tags = listOf("maori", "new zealand", "oceania", "fern", "growth", "jade", "spiral"),
        relatedIds = listOf("waitangi", "tree_of_life", "lotus", "enso"),
        accentHex = 0xFF2A6F5B,
        secondaryAccentHex = 0xFF1D2824
    ),
    HeritageItem(
        id = "dreamcatcher",
        title = "Dreamcatcher",
        nativeOrAltName = "Asabikeshiinh (Ojibwe)",
        pronunciation = "ah-sah-bee-KAY-sheen",
        category = Category.SYMBOL,
        region = Region.AMERICAS,
        origin = "Ojibwe (Anishinaabe) Nations",
        eraLabel = "c. 17th Century CE",
        sortYear = 1650,
        shortTagline = "Woven willow web filtering night dreams",
        coreMeaning = "Traditionally hung above a child's cradleboard, the Ojibwe dreamcatcher acts as a gentle protector during sleep. Bad dreams catch in the sinew web and dissolve with the morning light, while good dreams glide down the hanging feathers to the sleeper.",
        historicalContext = "Originating with the Ojibwe (Anishinaabe) people of the Great Lakes region of North America, the legend speaks of Asibikaashi (Spider Woman), who cared for infants and children across the nation. As families migrated farther apart, mothers and grandmothers wove miniature willow hoops imitating her protective web.",
        traditionsAndUsage = "Traditional hoops are bent from fresh red willow twigs and laced tightly with plant cordage or sinew, accented with a single bead or natural stone. Cultural educators emphasize honoring its specific Ojibwe roots and supporting Indigenous makers rather than treating it as a generic ornament.",
        funFacts = listOf(
            "An authentic Ojibwe hoop is often left small (around 3–5 inches) and naturally dries over time, symbolizing the fleeting cycle of childhood.",
            "The woven spiral mirrors the geometric web of real spiders, honored in Anishinaabe stories as patient protectors.",
            "A central opening allows peaceful visions to pass gently toward the resting person."
        ),
        colorSymbolism = listOf(
            ColorMeaning("Red Willow", 0xFF8E412E, "Warmth of living earth & craft"),
            ColorMeaning("Rawhide Sand", 0xFFD9BE95, "Natural harmony with the forest"),
            ColorMeaning("Feather Slate", 0xFF5A6973, "Breath of morning air & calm")
        ),
        tags = listOf("ojibwe", "indigenous", "americas", "dreams", "protection", "weaving", "willow"),
        relatedIds = listOf("chakana", "dia_de_los_muertos", "tree_of_life", "hamsa"),
        accentHex = 0xFF8E412E,
        secondaryAccentHex = 0xFFC9A66B,
        culturalNote = "Respectful heritage note: The dreamcatcher originated specifically with the Ojibwe (Anishinaabe) people. Learning its story and purchasing from Indigenous artisans honors the living community behind it."
    ),
    HeritageItem(
        id = "chakana",
        title = "Chakana (Andean Cross)",
        nativeOrAltName = "Tawa Chakana (Quechua)",
        pronunciation = "chah-KAH-nah",
        category = Category.SYMBOL,
        region = Region.AMERICAS,
        origin = "Andean Civilizations (Peru & Bolivia)",
        eraLabel = "c. 1000 BCE",
        sortYear = -1000,
        shortTagline = "Stepped cosmic bridge linking three Andean worlds",
        coreMeaning = "The Chakana is a symmetrical stepped cross whose geometry maps the Andean cosmos: the three stepped corners mirror the underworld (Ukhu Pacha), earthly realm (Kay Pacha), and celestial sky (Hanan Pacha), while the central opening serves as the sacred axis uniting all life.",
        historicalContext = "Early stepped motifs appear at Tiwanaku near Lake Titicaca and Chavín de Huántar long before the Inca Empire. Its twelve outer corners mirror the twelve months of the lunar year, and its silhouette echoes the Southern Cross constellation (Crux) used by highland astronomers to guide planting and harvest cycles.",
        traditionsAndUsage = "Andean weavers embed Chakanas into vibrant alpaca textiles (awayos), stone masons carve them into sunlit plazas like Ollantaytambo, and communities honor the cross on May 3 during Cruz Velacuy—when the Southern Cross shines upright at midnight.",
        funFacts = listOf(
            "Its three stepped levels are paired with three revered Andean animals: the serpent (inner earth), puma (present world), and condor (upper sky).",
            "It also embodies the three core Inca ethical precepts: Ama Sua (do not steal), Ama Llulla (do not lie), Ama Quella (do not be lazy).",
            "The word 'chakana' means 'bridge' or 'crossing over' in Quechua."
        ),
        colorSymbolism = listOf(
            ColorMeaning("Andean Ochre", 0xFFC47F2D, "Golden corn & Inti the sun"),
            ColorMeaning("Cinnabar Red", 0xFF9C322A, "Pachamama (Mother Earth) vitality"),
            ColorMeaning("Highland Plum", 0xFF6B3E52, "Mountain twilight & ceremony"),
            ColorMeaning("Sky Turquoise", 0xFF2F8084, "Sacred highland lakes & rain")
        ),
        tags = listOf("inca", "peru", "andes", "cosmos", "americas", "astronomy", "cross"),
        relatedIds = listOf("inti_raymi", "dia_de_los_muertos", "dreamcatcher", "mandala"),
        accentHex = 0xFF6B3E52,
        secondaryAccentHex = 0xFFC47F2D
    ),
    HeritageItem(
        id = "ouroboros",
        title = "Ouroboros",
        nativeOrAltName = "Ourobóros (Οὐροβόρος)",
        pronunciation = "oo-roh-BOH-rohs",
        category = Category.SYMBOL,
        region = Region.EUROPE,
        origin = "Ancient Egypt & Greece",
        eraLabel = "c. 14th Century BCE",
        sortYear = -1350,
        shortTagline = "Serpent encircling eternity, renewal, and wholeness",
        coreMeaning = "Depicting a serpent or dragon curving gently to meet its own tail, the Ouroboros symbolizes cyclical time, eternal renewal, and the unity of beginning and end—reminding observers that life continually reshapes itself out of what came before.",
        historicalContext = "The earliest known Ouroboros engraving adorns a golden shrine in the tomb of Pharaoh Tutankhamun (c. 1330 BCE). Centuries later, Hellenistic Greek philosophers named it 'tail-devourer,' and medieval scholars and natural philosophers adopted it to illustrate the self-sustaining rhythms of the cosmos and seasons.",
        traditionsAndUsage = "In historical manuscripts, the Ouroboros framed astronomical charts and philosophical treatises on unity. Today it echoes across literature, ecology emblems, and jewelry celebrating circular thinking and resilience.",
        funFacts = listOf(
            "In Tutankhamun's tomb, two encircling serpents frame the mummified king—one circling the head and one the feet—marking the renewal of time.",
            "Chemists in the 19th century recalled the Ouroboros when Friedrich August Kekulé famously dreamed of a snake biting its tail while unraveling the ring structure of benzene.",
            "Similar self-biting cosmic serpents appear independently in Norse myth (Jörmungandr) and Mesoamerican relief art."
        ),
        colorSymbolism = listOf(
            ColorMeaning("Verdigris Bronze", 0xFF3E6F64, "Ancient patina & enduring memory"),
            ColorMeaning("Alchemical Gold", 0xFFC99B35, "Perpetual light & wisdom"),
            ColorMeaning("Slate Stone", 0xFF343A40, "Timeless mystery of cycles")
        ),
        tags = listOf("eternity", "cycle", "greece", "egypt", "serpent", "philosophy", "renewal"),
        relatedIds = listOf("ankh", "endless_knot", "yin_yang", "eye_of_horus"),
        accentHex = 0xFF3E6F64,
        secondaryAccentHex = 0xFFC99B35
    ),
    HeritageItem(
        id = "kolam_star",
        title = "Rangoli & Kolam Star",
        nativeOrAltName = "Kolam (கோலம்) / Rangoli (रंगोली)",
        pronunciation = "KOH-lum",
        category = Category.SYMBOL,
        region = Region.ASIA,
        origin = "India",
        eraLabel = "c. 500 CE",
        sortYear = 500,
        shortTagline = "Dawn geometry welcoming light, guests, and harmony",
        coreMeaning = "Drawn freshly across home thresholds at sunrise using rice flour or colored powders, Kolam and Rangoli stars symbolize auspicious hospitality, mathematical symmetry, and gratitude toward all living creatures.",
        historicalContext = "Rooted in ancient Tamil Nadu (Kolam) and wider Indian traditions (Rangoli, Alpana, Mandana), these ephemeral artworks link devotion with daily discipline. Traditional rice-flour Kolams are intentionally drawn so birds, ants, and tiny creatures can feed upon them—a daily act of quiet kindness.",
        traditionsAndUsage = "Every morning in South India, thresholds blossom with sweeping geometric loops around dot grids (pulli kolam). During Diwali, Onam, and Pongal, vibrant festival Rangolis brighten courtyards with marigolds, lamp flames, and eight-pointed lotus stars.",
        funFacts = listOf(
            "Mathematicians and computer scientists study traditional Tamil pulli kolams as elegant examples of graph theory, symmetry groups, and fractal rules.",
            "In Kerala's Onam festival, floral 'Pookalam' rings expand daily for ten consecutive days using fresh blossoms.",
            "Because each design is walked across and swept away by nightfall, it honors beauty without attachment."
        ),
        colorSymbolism = listOf(
            ColorMeaning("Marigold", 0xFFE38E1D, "Auspicious energy & warm welcome"),
            ColorMeaning("Vermilion", 0xFFBA3426, "Celebration & vitality"),
            ColorMeaning("Rice Flour", 0xFFFAF5EA, "Purity, nourishment & generosity"),
            ColorMeaning("Indigo", 0xFF28466E, "Night sky grounding dawn light")
        ),
        tags = listOf("india", "kolam", "rangoli", "geometry", "hospitality", "festival", "star"),
        relatedIds = listOf("lotus", "diwali", "holi", "mandala"),
        accentHex = 0xFFD97222,
        secondaryAccentHex = 0xFF9E3E2A
    ),
    HeritageItem(
        id = "daruma",
        title = "Daruma Doll",
        nativeOrAltName = "Daruma (達磨)",
        pronunciation = "dah-ROO-mah",
        category = Category.SYMBOL,
        region = Region.ASIA,
        origin = "Japan",
        eraLabel = "c. 17th Century CE",
        sortYear = 1650,
        shortTagline = "Seven times down, eight times rise again",
        coreMeaning = "Weighted round at the base so it always springs upright when tipped, the Daruma embodies perseverance, courage, and goal-setting. Its bold unpainted eyes invite its owner to make a solemn vow and follow through with steady effort.",
        historicalContext = "Modeled after Bodhidharma (Daruma Daishi), the monk credited with introducing Zen meditation to East Asia, hollow papier-mâché Daruma dolls flourished in Takasaki, Gunma Prefecture during the Edo period. Farmers initially kept them for auspicious silk harvests before they became beloved household emblems nationwide.",
        traditionsAndUsage = "When setting an ambitious goal, a person paints in the doll's left pupil (the viewer's right) as a pledge. Only once the goal is fulfilled is the second eye painted in, completing Daruma's gaze of accomplishment. Many families return completed dolls to temples during New Year rituals.",
        funFacts = listOf(
            "Daruma's stylized eyebrows resemble soaring cranes and his whiskers echo tortoises—traditional Japanese icons of longevity.",
            "The Japanese proverb 'Nanakorobi yaoki' ('Fall down seven times, stand up eight') captures the doll's spirit.",
            "Takasaki still produces roughly 80% of Japan's hand-painted traditional Daruma dolls."
        ),
        colorSymbolism = listOf(
            ColorMeaning("Crimson Red", 0xFFB82A25, "Fortune, courage & warding off illness"),
            ColorMeaning("Sumi Gold", 0xFFD09C34, "Dedicated effort & bright outcome"),
            ColorMeaning("Ink Black", 0xFF1E1B18, "Resolute focus of painted pupils")
        ),
        tags = listOf("japan", "perseverance", "goals", "zen", "craft", "fortune", "doll"),
        relatedIds = listOf("torii", "enso", "kintsugi", "hanami"),
        accentHex = 0xFFB82A25,
        secondaryAccentHex = 0xFFD09C34
    ),
    HeritageItem(
        id = "eye_of_horus",
        title = "Eye of Horus",
        nativeOrAltName = "Wedjat (wḏꜣt)",
        pronunciation = "WEH-jat",
        category = Category.SYMBOL,
        region = Region.AFRICA,
        origin = "Ancient Egypt",
        eraLabel = "c. 2200 BCE",
        sortYear = -2200,
        shortTagline = "Restored royal sight symbolizing healing and wholeness",
        coreMeaning = "The Eye of Horus ('Wedjat,' meaning 'that which is made whole') represents healing, watchful protection, and restored balance. Its distinctive markings combine a human eye and brow with the bold cheek lines of a peregrine falcon.",
        historicalContext = "In Egyptian mythology, the sky god Horus lost his eye during a battle to avenge his father Osiris; the wisdom deity Thoth miraculously restored it, turning the healed eye into the nation's premier emblem of recovery and regal care.",
        traditionsAndUsage = "Craftsmen inlaid Wedjat eyes in lapis lazuli, faience, and gold inside amulets, necklaces, and royal coffins. Mediterranean seafarers even painted protective eyes on wooden ship prows to watch for safe passages—a tradition still echoed on traditional Maltese luzzu boats.",
        funFacts = listOf(
            "Ancient Egyptian scribes traditionally associated the six separate pieces of the Eye with fractional measurements (1/2, 1/4, 1/8, 1/16, 1/32, 1/64).",
            "Modern pharmacists still trace a distant stylistic lineage between historical apothecary emblems and ancient healing eye symbols.",
            "The curling mark below the eye mirrors the teardrop feather pattern beneath a lanner falcon's gaze."
        ),
        colorSymbolism = listOf(
            ColorMeaning("Faience Teal", 0xFF28898C, "Renewal, health & rebirth"),
            ColorMeaning("Royal Gold", 0xFFCFA13A, "Solar protection & dignity"),
            ColorMeaning("Kohl Black", 0xFF1A1918, "Sharp discernment & focus")
        ),
        tags = listOf("egypt", "healing", "falcon", "protection", "africa", "mythology", "eye"),
        relatedIds = listOf("ankh", "scarab", "nazar", "ouroboros"),
        accentHex = 0xFF226D73,
        secondaryAccentHex = 0xFFCFA13A
    ),
    HeritageItem(
        id = "fleur_de_lis",
        title = "Fleur-de-lis",
        nativeOrAltName = "Flower of the Lily / Iris",
        pronunciation = "flur-duh-LEE",
        category = Category.SYMBOL,
        region = Region.EUROPE,
        origin = "France & Medieval Europe",
        eraLabel = "c. 1147 CE",
        sortYear = 1147,
        shortTagline = "Stylized threefold bloom of elegance and craft",
        coreMeaning = "Resembling a stylized wild iris rather than a true lily, the Fleur-de-lis represents grace, light, civic pride, and enduring heritage. Its balanced three petals often symbolize faith, wisdom, and valor.",
        historicalContext = "Though stylized blossom motifs appeared in Mesopotamian and Byzantine art earlier, the Fleur-de-lis became iconic in 12th-century France under King Louis VII. It subsequently adorned heraldry across Florence, Quebec, New Orleans, and historic European guilds.",
        traditionsAndUsage = "Today the emblem graces historic wrought-iron balconies, stained-glass windows, woven tapestries, and compass roses—where its crisp spearhead traditionally points true north.",
        funFacts = listOf(
            "Botanists believe the motif actually models the golden-yellow marsh iris (Iris pseudacorus), which thrived along the Lys River.",
            "Early Renaissance mapmakers painted a Fleur-de-lis atop compass roses to honor the guiding northern wind.",
            "In Florence, the crimson lily ('Giglio') remains the beloved civic symbol of the city."
        ),
        colorSymbolism = listOf(
            ColorMeaning("Royal Ultramarine", 0xFF1F3C6E, "Clear horizon & steadfast pride"),
            ColorMeaning("Gilded Iris", 0xFFCBA03B, "Light, artistry & heritage"),
            ColorMeaning("Limestone Ivory", 0xFFF2EDE2, "Classic carved stonework")
        ),
        tags = listOf("france", "europe", "iris", "heraldry", "compass", "architecture", "flower"),
        relatedIds = listOf("triquetra", "tartan", "lotus", "tree_of_life"),
        accentHex = 0xFF1F3C6E,
        secondaryAccentHex = 0xFFCBA03B
    ),
    HeritageItem(
        id = "enso",
        title = "Ensō Circle",
        nativeOrAltName = "Ensō (円相)",
        pronunciation = "EN-soh",
        category = Category.SYMBOL,
        region = Region.ASIA,
        origin = "Japan (Zen Calligraphy)",
        eraLabel = "c. 13th Century CE",
        sortYear = 1250,
        shortTagline = "One unhurried brushstroke capturing the present moment",
        coreMeaning = "Painted in a single continuous sweep of sumi ink on washi paper, the Ensō expresses clarity, mindfulness, and the beauty of imperfection (wabi-sabi). Often left deliberately open, the gap reminds us that growth and learning are never closed.",
        historicalContext = "Rooted in Zen Buddhist brushwork (hitsuzendō, 'the way of the brush'), the Ensō cannot be erased or retouched. Every curve records the artist's breath, posture, and state of mind at that exact second in time.",
        traditionsAndUsage = "Master calligraphers paint Ensō scrolls to hang inside tearoom alcoves (tokonoma), inviting guests to pause and notice light, silence, and seasonal change. Some Zen practitioners draw an Ensō daily as a calm morning reflection.",
        funFacts = listOf(
            "An open Ensō leaves room for change and humility; a closed circle signifies completeness and inner stillness.",
            "True Ensō calligraphy is painted without sketching first—the brush moves once, guided by exhalation.",
            "Its philosophy pairs closely with 'ichigo ichie': treasuring every encounter as once-in-a-lifetime."
        ),
        colorSymbolism = listOf(
            ColorMeaning("Sumi Charcoal", 0xFF201D1B, "Direct honesty of ink & breath"),
            ColorMeaning("Washi Cream", 0xFFF6F0E4, "Open stillness surrounding form"),
            ColorMeaning("Hanko Seal Red", 0xFFB23A2E, "Artist's mindful signature")
        ),
        tags = listOf("zen", "japan", "calligraphy", "mindfulness", "wabi-sabi", "circle", "ink"),
        relatedIds = listOf("kintsugi", "tea_ceremony", "yin_yang", "torii"),
        accentHex = 0xFF2C2623,
        secondaryAccentHex = 0xFFB23A2E
    ),
    HeritageItem(
        id = "mandala",
        title = "Cosmic Mandala",
        nativeOrAltName = "Maṇḍala (मण्डल / དཀྱིལ་འཁོར།)",
        pronunciation = "MAHN-dah-lah",
        category = Category.SYMBOL,
        region = Region.ASIA,
        origin = "India, Tibet & Himalayas",
        eraLabel = "c. 4th Century CE",
        sortYear = 400,
        shortTagline = "Sacred geometric universe radiating from a calm center",
        coreMeaning = "Sanskrit for 'circle,' a Mandala maps a harmonious cosmos unfolding outward from a single point. Its balanced rings, petals, and directional gateways invite focused meditation, balance, and wonder.",
        historicalContext = "Flourishing across Hindu, Buddhist, and Jain temples from Ajanta to Lhasa and Borobudur, Mandalas evolved into both architectural floor plans and intricate painted scrolls (thangkas). In Tibetan monasteries, monks craft breathtaking sand mandalas grain by grain over days of quiet concentration.",
        traditionsAndUsage = "Once a Tibetan sand mandala is finished, monks ceremonially sweep the vivid grains inward and pour them into flowing water—honoring impermanence and sharing beauty with the world. Across cultures, radial rose windows and geometric courtyards echo similar meditative symmetry.",
        funFacts = listOf(
            "Monks apply colored marble sand using slender metal funnels called chakpur, tapped softly with another rod.",
            "Indonesia's monumental 9th-century Borobudur temple is designed as a giant three-dimensional stone mandala viewed from above.",
            "The four cardinal gates in traditional mandalas face north, south, east, and west to represent openness to all directions."
        ),
        colorSymbolism = listOf(
            ColorMeaning("Saffron Gold", 0xFFD99527, "Warm clarity & generosity"),
            ColorMeaning("Lapis Blue", 0xFF214A7A, "Calm vastness & wisdom"),
            ColorMeaning("Crimson", 0xFFA2332F, "Compassion & vital warmth"),
            ColorMeaning("Emerald", 0xFF2B6F57, "Peaceful harmony & renewal")
        ),
        tags = listOf("tibet", "india", "meditation", "geometry", "sand art", "cosmos", "circle"),
        relatedIds = listOf("lotus", "endless_knot", "kolam_star", "chakana"),
        accentHex = 0xFF214A7A,
        secondaryAccentHex = 0xFFD99527
    ),
    HeritageItem(
        id = "tree_of_life",
        title = "Tree of Life",
        nativeOrAltName = "Yggdrasil / Arbor Vitae / Kalpavriksha",
        pronunciation = "AR-bor VY-tay",
        category = Category.SYMBOL,
        region = Region.EUROPE,
        origin = "Global (Norse, Mesopotamia & India)",
        eraLabel = "c. 2200 BCE",
        sortYear = -2200,
        shortTagline = "Deep roots and reaching branches uniting all life",
        coreMeaning = "Appearing independently across nearly every continent, the Tree of Life portrays kinship between earth, sky, and generations: deep roots honor ancestors and nourishment, a sturdy trunk anchors the present, and branching leaves shelter future growth.",
        historicalContext = "Ancient Mesopotamian seals show kings tending sacred stylized date palms; Norse eddas speak of Yggdrasil, the immense ash tree cradling nine realms; Indian tradition reveres the wish-fulfilling Kalpavriksha; and Mesoamerican steles portray a cosmic Ceiba tree holding up the heavens.",
        traditionsAndUsage = "Embroidered across Hungarian textiles, carved into Celtic stone, painted on Mexican ceramic candelabras (Árbol de la Vida), and crafted in Gujarati brass filigree, the motif endures as one of humanity's most unifying visual stories.",
        funFacts = listOf(
            "Metepec, Mexico is renowned worldwide for intricately sculpted clay Trees of Life bursting with tiny painted flowers and birds.",
            "In ancient Iran, the cypress motif echoed in carpets and reliefs symbolizes graceful endurance.",
            "Its balanced crown and roots remind viewers that strength above ground depends on hidden care beneath."
        ),
        colorSymbolism = listOf(
            ColorMeaning("Olive Canopy", 0xFF3A6B4C, "Vitality, growth & shelter"),
            ColorMeaning("Cedar Bark", 0xFF6B4226, "Resilient heritage & roots"),
            ColorMeaning("Warm Gold", 0xFFC79532, "Sunlight nourishing every branch")
        ),
        tags = listOf("universal", "nature", "ancestry", "norse", "mesopotamia", "roots", "growth"),
        relatedIds = listOf("triquetra", "koru", "sankofa", "persian_carpet"),
        accentHex = 0xFF3A6B4C,
        secondaryAccentHex = 0xFF8A5A36
    ),
    HeritageItem(
        id = "gye_nyame",
        title = "Gye Nyame",
        nativeOrAltName = "Adinkra Symbol (Ghana)",
        pronunciation = "jeh-NYAH-meh",
        category = Category.SYMBOL,
        region = Region.AFRICA,
        origin = "Ghana (Akan People)",
        eraLabel = "c. 1600 CE",
        sortYear = 1600,
        shortTagline = "Enduring symbol of reverence, humility, and grace",
        coreMeaning = "Translating roughly to 'except for God,' Gye Nyame expresses awe before the vastness of creation, reminding communities to walk with humility, gratitude, and courage in the face of life's mysteries.",
        historicalContext = "Arguably the most widely cherished emblem in Ghana's Adinkra heritage, Gye Nyame developed among the Ashanti and broader Akan kingdoms as a visual philosophy stamped on royal and ceremonial textiles.",
        traditionsAndUsage = "Gye Nyame graces carved wooden stools, architectural gates, hand-dyed cloth, jewelry, and community centers across West Africa and worldwide. Its unmistakable sculptural curves convey both upward strength and protective embrace.",
        funFacts = listOf(
            "In Akan artistry, Gye Nyame's twin curved horns echo strength balanced by calm reflection.",
            "Over 60 classic Adinkra symbols remain in active cultural use today, each paired with a proverb.",
            "The symbol appears across Ghanaian craftsmanship from kente borders to contemporary wrought ironwork."
        ),
        colorSymbolism = listOf(
            ColorMeaning("Royal Gold", 0xFFD49A2A, "Enduring dignity & light"),
            ColorMeaning("Deep Indigo", 0xFF23324D, "Reverence & calm reflection"),
            ColorMeaning("Umber Earth", 0xFF5A3722, "Warmth of community & tradition")
        ),
        tags = listOf("ghana", "adinkra", "africa", "humility", "spirituality", "proverb"),
        relatedIds = listOf("sankofa", "kente", "griot", "ankh"),
        accentHex = 0xFF5A3722,
        secondaryAccentHex = 0xFFD49A2A
    ),
    HeritageItem(
        id = "scarab",
        title = "Winged Scarab",
        nativeOrAltName = "Khepri (ḫprj)",
        pronunciation = "KEH-pree",
        category = Category.SYMBOL,
        region = Region.AFRICA,
        origin = "Ancient Egypt",
        eraLabel = "c. 2100 BCE",
        sortYear = -2100,
        shortTagline = "Golden beacon of transformation, dawn, and hope",
        coreMeaning = "Watching the sacred dung beetle roll its sphere steadily eastward, ancient Egyptians saw a living mirror of the sun rising across the sky. The scarab became their cherished symbol of rebirth, quiet determination, and daily transformation.",
        historicalContext = "Carved from steatite, turquoise, carnelian, and gleaming gold, scarab seals served both as personal signet rings and treasured amulets from the Middle Kingdom onward. The hieroglyph derived from the scarab literally meant 'to come into being.'",
        traditionsAndUsage = "Craftsmen engraved family names, titles, and auspicious blessings on the flat underside of scarab seals so every wax or clay impression left a mark of renewal. Large ceremonial scarabs still adorn Egyptian museum collections from Luxor to Cairo.",
        funFacts = listOf(
            "Even the tiny wing-spread solar disc carried above a winged scarab represents sunrise carrying light into a new day.",
            "Real scarab beetles navigate remarkably straight paths at night by reading the glow of the Milky Way.",
            "A monumental carved granite scarab stands near the Sacred Lake at Karnak Temple in Luxor."
        ),
        colorSymbolism = listOf(
            ColorMeaning("Solar Gold", 0xFFD1A132, "Dawn light & transformation"),
            ColorMeaning("Lapis Blue", 0xFF1E4C7A, "Celestial sky & quiet night"),
            ColorMeaning("Turquoise", 0xFF2B8C82, "Fresh renewal & protection")
        ),
        tags = listOf("egypt", "africa", "dawn", "transformation", "gold", "seal", "rebirth"),
        relatedIds = listOf("ankh", "eye_of_horus", "ouroboros", "nowruz"),
        accentHex = 0xFFD1A132,
        secondaryAccentHex = 0xFF1E4C7A
    ),
    HeritageItem(
        id = "kente",
        title = "Kente Royal Weave",
        nativeOrAltName = "Nwentoma (Akan & Ewe)",
        pronunciation = "KEN-tay",
        category = Category.SYMBOL,
        region = Region.AFRICA,
        origin = "Ghana",
        eraLabel = "c. 17th Century CE",
        sortYear = 1660,
        shortTagline = "Handwoven strips speaking proverbs in vivid color",
        coreMeaning = "Every geometric block and hue inside a Kente cloth conveys a specific story, virtue, or historical event—turning garments into living chronicles of unity, wisdom, resilience, and celebration.",
        historicalContext = "Woven on narrow horizontal strip looms by Ashanti artisans of Bonwire and Ewe weavers of the Volta region, legend holds that early weavers studied the intricate silk threads of a spider's web before crafting their first patterns. Strips are woven separately and stitched edge-to-edge into grand ceremonial drapes.",
        traditionsAndUsage = "Kente is worn with deep pride during weddings, naming ceremonies, graduations, and civic celebrations across Ghana and the global diaspora. Each named pattern—such as 'Adwinasa' ('All motifs are exhausted')—marks mastery of the weaver's craft.",
        funFacts = listOf(
            "Over 300 distinct traditional Kente pattern names exist, each carrying a proverb or historical tribute.",
            "Authentic handwoven Kente has virtually identical crisp geometry on both front and back faces.",
            "It can take master weavers several weeks to complete a single full-length ceremonial cloth."
        ),
        colorSymbolism = listOf(
            ColorMeaning("Gold", 0xFFD99E26, "Status, warmth & high ideals"),
            ColorMeaning("Emerald", 0xFF2B6F4B, "Growth, renewal & harvest"),
            ColorMeaning("Crimson", 0xFFA62F2B, "Passion, ancestry & resolve"),
            ColorMeaning("Indigo", 0xFF1E4273, "Peace, harmony & unity")
        ),
        tags = listOf("ghana", "textile", "weaving", "africa", "colors", "craft", "proverb"),
        relatedIds = listOf("sankofa", "gye_nyame", "griot", "tartan"),
        accentHex = 0xFFD99E26,
        secondaryAccentHex = 0xFF2B6F4B,
        unescoOrStatus = "UNESCO Intangible Cultural Heritage (2024)"
    ),
    HeritageItem(
        id = "kintsugi",
        title = "Kintsugi Gold Seam",
        nativeOrAltName = "Kintsugi (金継ぎ)",
        pronunciation = "kin-TSOO-gee",
        category = Category.SYMBOL,
        region = Region.ASIA,
        origin = "Japan",
        eraLabel = "c. 15th Century CE",
        sortYear = 1480,
        shortTagline = "Mending broken pottery with luminous gold",
        coreMeaning = "Literally meaning 'golden joinery,' Kintsugi restores fractured ceramics using tree-sap lacquer (urushi) dusted with real gold, silver, or platinum. Instead of hiding cracks, it honors breakage and repair as proud chapters of an object's life.",
        historicalContext = "Popular lore traces Kintsugi to 15th-century shogun Ashikaga Yoshimasa, who sent a treasured broken tea bowl abroad for repair and felt disappointed by its clunky metal staples—inspiring Japanese lacquer masters to create an art form that turned mended seams into delicate rivers of gold.",
        traditionsAndUsage = "Rooted in the broader philosophy of wabi-sabi (embracing imperfection and age), authentic Kintsugi requires weeks of careful curing in humid wooden boxes. Today it serves as both a sustainable craft and a deeply comforting metaphor for resilience and healing.",
        funFacts = listOf(
            "Traditional urushi lacquer hardens through moisture rather than drying in hot air.",
            "Three classic styles exist: crack mending, piece grafting, and 'yobitsugi'—replacing a missing shard with a contrasting ceramic fragment.",
            "A mended Kintsugi bowl is often prized even more highly by tea collectors than an unbroken vessel."
        ),
        colorSymbolism = listOf(
            ColorMeaning("Gold Dust", 0xFFD8A83A, "Precious resilience & renewal"),
            ColorMeaning("Celadon Glaze", 0xFF6B8A82, "Tranquil stoneware heritage"),
            ColorMeaning("Urushi Espresso", 0xFF3A2A22, "Deep patient craftsmanship")
        ),
        tags = listOf("japan", "resilience", "pottery", "gold", "wabi-sabi", "craft", "healing"),
        relatedIds = listOf("enso", "tea_ceremony", "daruma", "torii"),
        accentHex = 0xFF3E4C4A,
        secondaryAccentHex = 0xFFD8A83A
    ),
    HeritageItem(
        id = "endless_knot",
        title = "Endless Knot",
        nativeOrAltName = "Shrivatsa / Palbeu (དཔལ་བེའུ།)",
        pronunciation = "SHREE-vaht-sah",
        category = Category.SYMBOL,
        region = Region.ASIA,
        origin = "India, Tibet & Himalayas",
        eraLabel = "c. 3rd Century CE",
        sortYear = 300,
        shortTagline = "Unbroken interlacing of wisdom, kindness, and kinship",
        coreMeaning = "Without a visible beginning or end, the Endless Knot illustrates how all living beings, actions, and compassionate intentions are interwoven. It celebrates enduring friendship, harmony of mind and heart, and continuity of heritage.",
        historicalContext = "One of the Eight Auspicious Symbols (Ashtamangala) across Himalayan Buddhist, Hindu, and Jain traditions, early Shrivatsa knots graced ancient Indus seals and stone stupas before blossoming in Tibetan thangka art, carved monastery doors, and woven silk brocades.",
        traditionsAndUsage = "Families gift Endless Knot pendants and scarves (khata) at weddings and New Year gatherings to wish unbroken harmony and good fortune. Its clean right-angled loops also inspire fine carpet borders and architectural latticework.",
        funFacts = listOf(
            "In Tibetan, 'palbeu' evokes 'knot of eternity'—symbolizing the inseparable dance of wisdom and compassion.",
            "Architects carve it beside temple entrances so visitors remember interconnection upon entering.",
            "Despite its intricate look, every authentic Endless Knot is drawn from one continuous, closed loop."
        ),
        colorSymbolism = listOf(
            ColorMeaning("Cinnabar Red", 0xFF9E362C, "Warmth of enduring devotion"),
            ColorMeaning("Burnished Gold", 0xFFD09C34, "Precious clarity & auspiciousness"),
            ColorMeaning("Himalayan Slate", 0xFF283D52, "Calm depth & steadfast focus")
        ),
        tags = listOf("tibet", "india", "knot", "unity", "eternity", "ashtamangala", "harmony"),
        relatedIds = listOf("mandala", "triquetra", "ouroboros", "lotus"),
        accentHex = 0xFF9E362C,
        secondaryAccentHex = 0xFFD09C34
    )
)
