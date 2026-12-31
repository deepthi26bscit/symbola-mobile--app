# Cultural & Heritage - Symbola

- **Application Name:** `Cultural & Heritage - Symbola`
- **Application ID:** `com.symbola.heritage`
- **Team No.:** `Team 110`

A modern, offline-first **Android Jetpack Compose (Material 3)** application dedicated to explaining cultural symbols, world traditions, festivals, and living heritage from across six global regions.

## End Users

- **Cultural Explorers & Learners:** Discover meanings, origins, and stories behind 87+ global symbols, traditions, and heritage sites.
- **Students & Researchers:** Study with flashcards, take interactive quizzes, save personal reference notes, and browse the 5,000-year World Heritage Timeline.
- **Travelers & Enthusiasts:** Explore 20 countries across 6 world regions with local greetings, UNESCO highlights, and regional cultural hubs (Tamil Nadu & India).
- **Heritage Administrators:** Manage application analytics, catalog entries, moderation reports, and admin profile/security settings via the dedicated Admin Portal.

## Technical Flow

1. **Presentation Layer (Jetpack Compose + Material 3):** Responsive UI screens (`WelcomeScreen`, `LoginScreen`, `RegisterScreen`, `HomeScreen`, `ExploreScreen`, `SearchScreen`, `DetailScreen`, `SavedScreen`, `QuizScreen`, `TimelineScreen`, `AdminLoginScreen`, `AdminDashboardScreen`) with custom `Canvas` vector emblems (`SymbolaLogoMark`, `HeritageArtworkMedallion`).
2. **Navigation Layer (Navigation Compose):** Single-activity `NavHost` in `MainActivity.kt` routing between Welcome, Auth, Bottom Navigation tabs, Detail/Compare views, and Admin Portal.
3. **State & Business Logic (MVVM):** `SymbolaViewModel` exposes reactive `StateFlow<SymbolaUiState>` to the UI and coordinates authentication, OTP recovery, quiz scoring, notifications, and vault actions.
4. **Data & Security Layer:**
   - `HeritageRepository`: 87+ offline cultural entries, 7 categories, smart search ranking, quiz builder, and badge computation.
   - `SymbolaDatabaseHelper` (SQLite, WAL mode): parameterized `users`, `admins`, and `cultural_items` tables.
   - `UserPreferences`: local session, bookmarks, favorites, personal notes, and read-notification state.
   - `AdminAuthManager` & `OtpRecoveryManager`: 10,000-iteration salted SHA-256 hashing, constant-time verification, 5-attempt lockout, and 6-digit OTP account recovery.

## Application Features

- **87 Curated Cultural Entries (100% Offline)**
  - **Smart Search Engine (`SearchScreen`)**: Search by **Name** (including native scripts like Tamil/Devanagari/Japanese), **Country** (across 20 countries with Country Picker sheet), **Culture** (`Tamil`, `Adinkra`, `Zen`, `Maya`, `Māori`, `Silk`, etc.), and **Category** (`Symbol`, `Tradition`, `Heritage`) — featuring multi-word relevance ranking, match-reason badges, **UNESCO Only** & region filters, persistent **Recent Searches**, and **Trending Searches**.
  - **Global Culture Explorer** (20 countries across 6 world regions — India, Japan, China, South Korea, Thailand, Egypt, Ghana, Ethiopia, Morocco, Turkey, Iran, Greece, Italy, Norway & Nordic, Scotland & Ireland, Mexico, Peru, Brazil, Australia, and Aotearoa/New Zealand — with local greetings, country cards, search, region filters, and interactive bottom sheets linking directly to symbols & traditions).
  - **Indian Cultural Categories Hub** (6 categories: **National Symbols**, **Traditional Clothing**, **Food & Cuisine**, **Music**, **Dance**, and **Festivals** — Royal Bengal Tiger, Sacred Banyan Tree, Banarasi Silk, Indian Kurta & Sherwani, Traditional Thali, Masala Chai, Sitar & Raga, Tabla & Tala, Kathak, Kathakali, Onam & Navratri Garba alongside classic pan-Indian icons).
  - **Tamil Nadu Heritage Hub** (15 featured entries across 5 filter tabs):
    - **Temples**: Brihadeeswarar Temple (UNESCO, Thanjavur), Meenakshi Amman Temple (Madurai).
    - **Festivals**: Thai Pongal Harvest Festival, Chithirai Thiruvizha (Madurai).
    - **Traditional Arts**: Thanjavur Gold-Leaf Painting, Kanchipuram Silk Weaving, Alapadma Bharatanatyam Mudra.
    - **Architecture**: Mahabalipuram Shore Temple (UNESCO), Chettinad Mansions & Athangudi Tiles, Temple Yazhi.
    - **Cultural Symbols**: Kuthu Vilakku, Annapakshi (Sacred Swan), Olai Chuvadi Manuscript, Rangoli & Kolam Star, Sacred Peacock (Mayura).
  - **37 Cultural Symbols Encyclopedia** (with dedicated `All`, `Tamil`, `Indian`, `Asian`, `African`, `European` & `Other World` collection tabs, search, and sorting):
    - **Tamil Heritage**: Kuthu Vilakku, Temple Yazhi, Annapakshi, Alapadma Lotus Mudra, Olai Chuvadi Manuscript, Rangoli & Kolam Star.
    - **Indian**: Sacred Lotus, Sacred Peacock (Mayura), Dharma Chakra Wheel, Cosmic Mandala, Endless Knot.
    - **Asian**: Yin & Yang, Torii Gate, Daruma Doll, Ensō Circle, Kintsugi, Paper Crane (Orizuru), Auspicious Cloud Dragon.
    - **African**: Ankh, Sankofa, Eye of Horus, Gye Nyame, Winged Scarab, Kente Royal Weave, Dwennimmen (Ram's Horns).
    - **European**: Triquetra, Ouroboros, Fleur-de-lis, Tree of Life, Greek Laurel Wreath.
    - **Other World**: Evil Eye (Nazar), Hamsa Hand, Koru, Dreamcatcher, Chakana, Polynesian Compass Star (Kaveinga), Quetzal Plume Crest.
  - **14 World Traditions & Festivals**: Thai Pongal, Chithirai Thiruvizha, Diwali, Hanami, Día de los Muertos, Lunar New Year, Nowruz, Inti Raymi, Timkat, Holi, Obon, Mid-Autumn Festival, Waitangi Day & Kapa Haka, and Songkran.
  - **16 Living Heritage Crafts & Wonders**: Brihadeeswarar Temple, Meenakshi Amman Temple, Mahabalipuram Shore Temple, Chettinad Mansions & Athangudi Tiles, Thanjavur Painting, Kanchipuram Silk Weaving, Moroccan Zellige, Indian Hand Block Printing, Mexican Talavera, Scottish Tartan, Japanese Tea Ceremony, Balinese Subak, West African Griot Tradition, Georgian Polyphonic Singing, Persian Carpet Weaving, and Kyoto Machiya.
- **Responsive Modern Home Screen & Dedicated User Dashboard**: Ornamental vector mandala & Zellige masthead backdrop, frosted search bar, swipeable 3-card *Cultural Spotlight* carousel, **User Dashboard** (personalized greeting, explored progress ring, **live inline search**, **Featured Cultural Symbols**, **Recently Viewed Topics** with clear-history action, and **Popular Categories** grid), *World Heritage Region* watermark cards, **Proverbs & Living Wisdom** strip, and adaptive phone/tablet layouts (`BoxWithConstraints`).
- **Compare Heritage Tool (Side-by-Side)**: Compare any two symbols, traditions, or crafts across origin, era, core meaning, color palettes, rituals, and UNESCO status—with instant Swap and Random Pair controls.
- **Study Flashcards & Interactive Quiz**: Flip illustrated symbol flashcards for offline study, or take 4-mode quizzes with visual emblem clues, streak tracking, explanations, and rank titles.
- **Custom Vector Artwork (`Canvas`)**: Every single entry features its own hand-crafted, crisp geometric vector emblem rendered locally—zero broken images, instant load, fully offline.
- **Individual Symbol Detail Pages**: High-resolution vector emblem with **tap-to-enlarge full-screen gallery viewer**, native/English names & phonetic pronunciation with offline Android `TextToSpeech` narration, **Core Meaning**, **Historical Background**, rituals & living usage, **Color & Palette Symbolism** swatches, UNESCO badges, respectful cultural notes, **Symbolic Themes & Keywords** chips, **Copy & Share** actions, **Connected Cultural Symbols** links, and **Previous / Next** symbol browsing.
- **World Heritage Timeline**: 5,000 years from c. 3000 BCE to living traditions today.
- **Personal Vault, Bookmarks, Favorites & Notes**: Save entries as **Bookmarks** (ordered by recently saved) or **Favorites** (heart toggle on Detail & Vault cards), attach persistent **Personal Reference Notes** for future study, filter with **All Saved / Bookmarks / Favorites** tabs, search inside saved items & notes, sort (`Recent` / `A–Z`), export/share your saved collection list, and earn 6 unlockable heritage badges.
- **Welcome Page (`WelcomeScreen`)**: Branded full-screen landing page featuring the custom **Symbola** lotus medallion vector logo (`SymbolaLogoMark`), editorial **Symbola — Culture & Heritage** title, ornamental mandala/Zellige backdrop, heritage snapshot chips, **Login** and **Sign Up** action buttons, frictionless **Continue as Guest**, and optional **Quick Tour** link into the 3-slide onboarding walkthrough.
- **User Login, Registration & Secure Admin Dashboard**: Dedicated **User Login** (email, password, show/hide toggle, Forgot Password reset dialog, Remember Me), separate **User Registration / Sign Up** (full name, email, mobile number, password, confirm password with show/hide toggles, Guest option), and a separate **Secure Administrator Login & 4-Tab Dashboard** (**Overview** KPIs for Total Users, Cultural Symbols, Categories, and Reports, custom `Canvas` Category Donut Chart, Global Region Bar Chart, Application Statistics, **Catalog** browser, interactive **Reports** moderation queue with Export Summary share sheet, **Users** & security controls, 10,000-iteration salted SHA-256 hashing, constant-time check, and 5-attempt lockout).

## Prebuilt APK

An installable debug APK is included directly in the repository at:
- `apk/Symbola-cultural-and-heritage-debug.apk`

## Tech Stack

- **Language**: Kotlin 2.0.21
- **UI**: Jetpack Compose + Material 3 (Archival Parchment & Terracotta / Obsidian Gallery themes)
- **Navigation**: Jetpack Navigation Compose
- **State**: MVVM with `StateFlow` & `AndroidViewModel`
- **Persistence**: `SharedPreferences`
- **Min SDK**: 24 (Android 7.0) | **Target/Compile SDK**: 35 (Android 15)

## Build & Run

1. Open the project folder in **Android Studio** (or build via Gradle CLI).
2. Ensure JDK 17/21 and Android SDK 35 are configured in `local.properties`.
3. Build the debug APK:
   ```bash
   ./gradlew assembleDebug
   ```
4. Run unit tests:
   ```bash
   ./gradlew testDebugUnitTest
   ```

The compiled debug APK is generated at `app/build/outputs/apk/debug/app-debug.apk`.
