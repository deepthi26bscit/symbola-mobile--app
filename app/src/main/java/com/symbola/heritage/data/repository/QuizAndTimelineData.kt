package com.symbola.heritage.data.repository

import com.symbola.heritage.data.model.AchievementBadge
import com.symbola.heritage.data.model.QuizMode
import com.symbola.heritage.data.model.QuizQuestion
import com.symbola.heritage.data.model.TimelineMilestone

internal val timelineMilestones: List<TimelineMilestone> = listOf(
    TimelineMilestone(
        id = "tm_ankh",
        yearLabel = "c. 3000 BCE",
        title = "The Ankh Appears Along the Nile",
        region = com.symbola.heritage.data.model.Region.AFRICA,
        summary = "First Dynasty Egyptian inscriptions introduce the 'Key of Life,' one of humanity's oldest enduring emblems of vitality and breath.",
        relatedItemId = "ankh"
    ),
    TimelineMilestone(
        id = "tm_lotus",
        yearLabel = "c. 2500 BCE",
        title = "Sacred Lotus Flourishes in Iconography",
        region = com.symbola.heritage.data.model.Region.ASIA,
        summary = "Both South Asian art and Egyptian water-lily carvings elevate the lotus as an enduring symbol of purity and renewal.",
        relatedItemId = "lotus"
    ),
    TimelineMilestone(
        id = "tm_horus",
        yearLabel = "c. 2200 BCE",
        title = "Eye of Horus & Tree of Life Seals",
        region = com.symbola.heritage.data.model.Region.AFRICA,
        summary = "Healing Wedjat amulets protect travelers in Egypt while sacred stylized trees take shape across Mesopotamian cylinder seals.",
        relatedItemId = "eye_of_horus"
    ),
    TimelineMilestone(
        id = "tm_nazar",
        yearLabel = "c. 1500 BCE",
        title = "Early Protective Eye Beads",
        region = com.symbola.heritage.data.model.Region.MIDDLE_EAST,
        summary = "Mesopotamian and Phoenician glassmakers forge watchful eye beads — precursors to the Mediterranean cobalt Nazar.",
        relatedItemId = "nazar"
    ),
    TimelineMilestone(
        id = "tm_chakana",
        yearLabel = "c. 1000 BCE",
        title = "Stepped Chakana Maps the Andean Sky",
        region = com.symbola.heritage.data.model.Region.AMERICAS,
        summary = "Highland civilizations carve stepped bridges mirroring three cosmic worlds and the Southern Cross constellation.",
        relatedItemId = "chakana"
    ),
    TimelineMilestone(
        id = "tm_nowruz",
        yearLabel = "c. 1000 BCE",
        title = "Nowruz Honors the Vernal Equinox",
        region = com.symbola.heritage.data.model.Region.MIDDLE_EAST,
        summary = "Spring equinox New Year celebrations unite Persian and Central Asian communities around renewal, fire, and poetry.",
        relatedItemId = "nowruz"
    ),
    TimelineMilestone(
        id = "tm_carpet",
        yearLabel = "c. 500 BCE",
        title = "World's Oldest Knotted Persian Carpet",
        region = com.symbola.heritage.data.model.Region.MIDDLE_EAST,
        summary = "The Pazyryk carpet showcases extraordinary Persian knotting artistry turning wool into portable walled gardens.",
        relatedItemId = "persian_carpet"
    ),
    TimelineMilestone(
        id = "tm_yin_yang",
        yearLabel = "c. 350 BCE",
        title = "Yin & Yang Philosophy Crystallizes",
        region = com.symbola.heritage.data.model.Region.ASIA,
        summary = "Daoist and early Chinese cosmological texts articulate dynamic harmony between shadow and light.",
        relatedItemId = "yin_yang"
    ),
    TimelineMilestone(
        id = "tm_triquetra",
        yearLabel = "c. 700 CE",
        title = "Celtic Triquetra in Illuminated Manuscripts",
        region = com.symbola.heritage.data.model.Region.EUROPE,
        summary = "Insular scribes and stone carvers weave unbroken three-pointed loops across Ireland, Scotland, and Nordic runestones.",
        relatedItemId = "triquetra"
    ),
    TimelineMilestone(
        id = "tm_zellige",
        yearLabel = "c. 1000 CE",
        title = "Fez Zellige & Balinese Subak Take Root",
        region = com.symbola.heritage.data.model.Region.MIDDLE_EAST,
        summary = "Geometric tilework illuminates Moroccan courtyards while cooperative Subak water temples sculpt Bali's volcanic valleys.",
        relatedItemId = "zellige"
    ),
    TimelineMilestone(
        id = "tm_griot",
        yearLabel = "c. 1235 CE",
        title = "Mande Griots Chronicle the Mali Empire",
        region = com.symbola.heritage.data.model.Region.AFRICA,
        summary = "Master jeliw preserve epics, law, and genealogy through kora harmony and living oral memory.",
        relatedItemId = "griot"
    ),
    TimelineMilestone(
        id = "tm_kintsugi",
        yearLabel = "c. 1480 CE",
        title = "Kintsugi & Tea Ceremony Flourish",
        region = com.symbola.heritage.data.model.Region.ASIA,
        summary = "Japanese artisans mend prized ceramic bowls with urushi lacquer and gold, embracing imperfection and quiet repair.",
        relatedItemId = "kintsugi"
    ),
    TimelineMilestone(
        id = "tm_sankofa",
        yearLabel = "c. 1600 CE",
        title = "Adinkra & Kente Express Akan Wisdom",
        region = com.symbola.heritage.data.model.Region.AFRICA,
        summary = "Ghanaian artisans encode moral proverbs into stamped Sankofa motifs and vivid narrow-loom Kente strips.",
        relatedItemId = "sankofa"
    ),
    TimelineMilestone(
        id = "tm_today",
        yearLabel = "Living Today",
        title = "Heritage Protected for Future Generations",
        region = com.symbola.heritage.data.model.Region.OCEANIA,
        summary = "From Māori Kapa Haka and Kente weaving to Songkran and Talavera, living traditions evolve vibrantly worldwide.",
        relatedItemId = "kente"
    )
)

internal val quizQuestions: List<QuizQuestion> = listOf(
    QuizQuestion(
        id = "q1",
        mode = QuizMode.SYMBOLS,
        question = "What core lesson does the Ghanaian Adinkra symbol Sankofa teach?",
        options = listOf(
            "Wealth must be stored secretly",
            "Learn from the past to build a wise future",
            "Never cross a river at night",
            "Speak only in riddles"
        ),
        correctIndex = 1,
        explanation = "In Twi, 'se wo were fi na wosankofa a yenkyi' means 'It is not wrong to go back for that which you have forgotten.'",
        visualItemId = "sankofa"
    ),
    QuizQuestion(
        id = "q2",
        mode = QuizMode.SYMBOLS,
        question = "Which Japanese concept does the golden-seamed art of Kintsugi celebrate?",
        options = listOf(
            "Replacing broken objects immediately",
            "Honoring breakage and repair as part of an object's story",
            "Hiding cracks with thick white paint",
            "Throwing away cracked pottery before New Year"
        ),
        correctIndex = 1,
        explanation = "Kintsugi ('golden joinery') repairs fractured ceramics with urushi lacquer and gold dust, embracing resilience and wabi-sabi.",
        visualItemId = "kintsugi"
    ),
    QuizQuestion(
        id = "q3",
        mode = QuizMode.ORIGINS,
        question = "From which culture did the Koru unfurling silver-fern spiral originate?",
        options = listOf(
            "Celtic Ireland",
            "Māori of Aotearoa (New Zealand)",
            "Inca Empire of Peru",
            "Ancient Greece"
        ),
        correctIndex = 1,
        explanation = "Rooted in Māori whakairo carving and kōwhaiwhai art, the Koru evokes new life, growth, and peaceful strength.",
        visualItemId = "koru"
    ),
    QuizQuestion(
        id = "q4",
        mode = QuizMode.SYMBOLS,
        question = "What do the three stepped levels of the Andean Chakana cross represent?",
        options = listOf(
            "Earth, water, and fire only",
            "Underworld, earthly realm, and celestial sky",
            "Three neighboring mountain rivers",
            "Morning, noon, and midnight"
        ),
        correctIndex = 1,
        explanation = "The Chakana maps Ukhu Pacha (inner world), Kay Pacha (present earth), and Hanan Pacha (sky) — linked by serpent, puma, and condor.",
        visualItemId = "chakana"
    ),
    QuizQuestion(
        id = "q5",
        mode = QuizMode.ORIGINS,
        question = "Which ancient civilization created the Ankh, meaning 'life'?",
        options = listOf(
            "Ancient Egypt",
            "Medieval France",
            "Ancient Japan",
            "Aztec Empire"
        ),
        correctIndex = 0,
        explanation = "Appearing around 3000 BCE, the Ankh was the Egyptian hieroglyph for life and the breath bestowed by deities.",
        visualItemId = "ankh"
    ),
    QuizQuestion(
        id = "q6",
        mode = QuizMode.SYMBOLS,
        question = "When setting a goal with a traditional Japanese Daruma doll, what do you do first?",
        options = listOf(
            "Break its base gently",
            "Paint in one eye as a personal pledge",
            "Float it down a river",
            "Hang it upside down by a doorway"
        ),
        correctIndex = 1,
        explanation = "You paint one pupil when making your vow, and fill the second eye only after accomplishing the goal!",
        visualItemId = "daruma"
    ),
    QuizQuestion(
        id = "q7",
        mode = QuizMode.TRADITIONS,
        question = "Nowruz (Persian New Year) begins at which exact astronomical moment?",
        options = listOf(
            "Summer solstice noon",
            "First snow of December",
            "The vernal (spring) equinox",
            "Autumn full moon"
        ),
        correctIndex = 2,
        explanation = "Nowruz marks the exact second day and night balance equally in spring, celebrated by over 300 million people.",
        visualItemId = "nowruz"
    ),
    QuizQuestion(
        id = "q8",
        mode = QuizMode.TRADITIONS,
        question = "Which orange flower guides returning spirits to altars during Mexico's Día de los Muertos?",
        options = listOf(
            "Sakura cherry blossom",
            "Cempasúchil (marigold)",
            "White lotus",
            "Blue iris"
        ),
        correctIndex = 1,
        explanation = "Bright cempasúchil marigolds form luminous fragrant pathways guiding beloved ancestors home to family ofrendas.",
        visualItemId = "dia_de_los_muertos"
    ),
    QuizQuestion(
        id = "q9",
        mode = QuizMode.ORIGINS,
        question = "The authentic dreamcatcher originated specifically with which Indigenous nation?",
        options = listOf(
            "Māori",
            "Ojibwe (Anishinaabe)",
            "Akan",
            "Quechua"
        ),
        correctIndex = 1,
        explanation = "The Ojibwe people of the Great Lakes wove small willow hoops (Asabikeshiinh) to protect sleeping infants.",
        visualItemId = "dreamcatcher"
    ),
    QuizQuestion(
        id = "q10",
        mode = QuizMode.SYMBOLS,
        question = "Why is the Zen Ensō brushstroke circle often left slightly open?",
        options = listOf(
            "The artist ran out of ink",
            "To honor imperfection, humility, and ongoing growth",
            "To resemble a horseshoe",
            "Because straight lines are forbidden"
        ),
        correctIndex = 1,
        explanation = "An open Ensō leaves room for change and wabi-sabi — reminding viewers that learning and life remain open.",
        visualItemId = "enso"
    ),
    QuizQuestion(
        id = "q11",
        mode = QuizMode.TRADITIONS,
        question = "Why are traditional Tamil morning Kolams drawn specifically using rice flour?",
        options = listOf(
            "Rice flour resists monsoon rain",
            "To feed birds, ants, and tiny creatures as a daily kindness",
            "It glows brightly under ultraviolet light",
            "It hardens like cement"
        ),
        correctIndex = 1,
        explanation = "Drawing thresholds with rice flour blends geometric beauty with daily hospitality toward all living beings.",
        visualItemId = "kolam_star"
    ),
    QuizQuestion(
        id = "q12",
        mode = QuizMode.TRADITIONS,
        question = "What musical instrument famously accompanies West African griots (jeliw) in storytelling?",
        options = listOf(
            "The 21-string kora harp-lute",
            "Bagpipes",
            "Shamisen",
            "Zampoña panpipes"
        ),
        correctIndex = 0,
        explanation = "Griots pair epic oral histories and genealogies with the resonant 21-string kora, balafon, or ngoni.",
        visualItemId = "griot"
    ),
    QuizQuestion(
        id = "q13",
        mode = QuizMode.ORIGINS,
        question = "In which Moroccan city do master maâlems still chisel Zellige mosaic tiles by hand?",
        options = listOf(
            "Cusco",
            "Fez",
            "Kyoto",
            "Edinburgh"
        ),
        correctIndex = 1,
        explanation = "Fez has been the living heart of hand-chiseled enamelled Zellige geometry for nearly a thousand years.",
        visualItemId = "zellige"
    ),
    QuizQuestion(
        id = "q14",
        mode = QuizMode.SYMBOLS,
        question = "Why is the lotus revered across India as a symbol of spiritual purity?",
        options = listOf(
            "It blooms only during snowstorms",
            "It rises clean and unstained out of muddy water",
            "It lives strictly in desert sand",
            "It grows only inside stone caves"
        ),
        correctIndex = 1,
        explanation = "Lotus petals naturally repel water and silt (the 'lotus effect'), symbolizing calm resilience above hardship.",
        visualItemId = "lotus"
    ),
    QuizQuestion(
        id = "q15",
        mode = QuizMode.TRADITIONS,
        question = "Which traditional Georgian folk song was placed aboard NASA's Voyager Golden Record?",
        options = listOf(
            "Awa Odori",
            "Chakrulo",
            "Kapa Haka",
            "Haft-Seen"
        ),
        correctIndex = 1,
        explanation = "Recorded in polyphonic harmony, 'Chakrulo' carries Georgian mountain voices across interstellar space.",
        visualItemId = "georgian_polyphony"
    ),
    QuizQuestion(
        id = "q16",
        mode = QuizMode.SYMBOLS,
        question = "What does the cobalt-blue Nazar (Evil Eye) traditionally aim to do?",
        options = listOf(
            "Forecast ocean tides",
            "Deflect jealousy and shield homes from misfortune",
            "Mark North on compass maps",
            "Count lunar months"
        ),
        correctIndex = 1,
        explanation = "Across Anatolia, Greece, and the Levant, watchful glass Nazars are hung to absorb envy and safeguard loved ones.",
        visualItemId = "nazar"
    ),
    QuizQuestion(
        id = "q17",
        mode = QuizMode.TRADITIONS,
        question = "What happens after Tibetan monks finish crafting an intricate sand mandala?",
        options = listOf(
            "It is sealed forever under glass",
            "It is ceremonially swept inward and returned to flowing water",
            "It is glazed inside a kiln",
            "It is pressed between book pages"
        ),
        correctIndex = 1,
        explanation = "Dissolving the mandala honors impermanence and symbolically shares its beauty and calm outward to the world.",
        visualItemId = "mandala"
    ),
    QuizQuestion(
        id = "q18",
        mode = QuizMode.TRADITIONS,
        question = "What philosophy anchors Bali's cooperative Subak rice-terrace water system?",
        options = listOf(
            "Tri Hita Karana — harmony among people, nature, and the sacred",
            "Strict private water ownership",
            "Winter greenhouse farming",
            "Nomadic desert herding"
        ),
        correctIndex = 0,
        explanation = "UNESCO-listed Subak coordinates planting cycles democratically through village water temples to conserve springs.",
        visualItemId = "subak"
    )
)

internal val achievementBadges: List<AchievementBadge> = listOf(
    AchievementBadge(
        id = "first_discovery",
        title = "First Discovery",
        description = "Read your first cultural symbol, tradition, or heritage story.",
        iconKey = "compass",
        requirement = "Explore 1 entry"
    ),
    AchievementBadge(
        id = "curious_traveler",
        title = "Curious Traveler",
        description = "Explore entries spanning all six global heritage regions.",
        iconKey = "globe",
        requirement = "Visit 6 regions"
    ),
    AchievementBadge(
        id = "collector",
        title = "Archive Curator",
        description = "Save at least 5 favorite entries to your personal vault.",
        iconKey = "bookmark",
        requirement = "Save 5 entries"
    ),
    AchievementBadge(
        id = "scholar",
        title = "Heritage Scholar",
        description = "Explore 12 or more cultural entries across the atlas.",
        iconKey = "library",
        requirement = "Explore 12 entries"
    ),
    AchievementBadge(
        id = "quiz_novice",
        title = "Challenge Accepted",
        description = "Complete your first Heritage Quiz challenge.",
        iconKey = "spark",
        requirement = "Finish 1 quiz"
    ),
    AchievementBadge(
        id = "quiz_master",
        title = "Wisdom Keeper",
        description = "Score 80% or higher on any Heritage Quiz session.",
        iconKey = "crown",
        requirement = "Score 80%+"
    )
)
