# Symbola – Cultural & Heritage

A modern, offline-first **Android Jetpack Compose (Material 3)** application dedicated to exploring cultural symbols, world traditions, festivals, and living heritage from across six global regions.

## Highlights & Features

- **46 Curated Cultural Entries (100% Offline)**
  - **24 Cultural Symbols**: Sacred Lotus, Yin & Yang, Ankh, Torii Gate, Nazar, Hamsa, Sankofa, Triquetra, Koru, Dreamcatcher, Chakana, Ouroboros, Rangoli & Kolam Star, Daruma, Eye of Horus, Fleur-de-lis, Ensō Circle, Cosmic Mandala, Tree of Life, Gye Nyame, Winged Scarab, Kente Royal Weave, Kintsugi, and Endless Knot.
  - **12 World Traditions & Festivals**: Diwali, Hanami, Día de los Muertos, Lunar New Year, Nowruz, Inti Raymi, Timkat, Holi, Obon, Mid-Autumn Festival, Waitangi Day & Kapa Haka, and Songkran.
  - **10 Living Heritage Crafts & Wonders**: Moroccan Zellige, Indian Hand Block Printing, Mexican Talavera, Scottish Tartan, Japanese Tea Ceremony, Balinese Subak, West African Griot Tradition, Georgian Polyphonic Singing, Persian Carpet Weaving, and Kyoto Machiya.
- **Custom Vector Artwork (`Canvas`)**: Every single entry features its own hand-crafted, crisp geometric vector emblem rendered locally—zero broken images, instant load, fully offline.
- **Symbol of the Day**: Rotating daily cultural spotlight with pronunciation, era, origin, and quick bookmark.
- **Interactive Cultural Atlas**: Live search across names, origins, meanings, and tags; filter by category (`Symbols`, `Traditions`, `Living Heritage`) and region (`Asia`, `Africa`, `Europe`, `Americas`, `Middle East`, `Oceania`); sort (`A–Z`, `By Region`, `Oldest First`); toggle Grid/List views.
- **Deep-Dive Detail Pages**:
  - Historical context, core meaning, rituals & living usage
  - **Color & Palette Symbolism** swatches
  - **Offline Audio Pronunciation & Narration** via Android `TextToSpeech`
  - **UNESCO recognition** badges & respectful cultural attribution notes
  - **Share** stories cleanly via native Android share sheet
  - Connected **Related Heritage** links
- **World Heritage Timeline**: Scroll through 5,000 years from c. 3000 BCE to living traditions today.
- **Interactive Heritage Quiz**: Four challenge modes, visual emblem clues, instant cultural explanations, streak counter, rank titles, and persisted high scores.
- **Personal Vault & Badges**: Persistent bookmarks, explored progress tracking, 6 unlockable achievement badges, Light/Dark/System theme toggle.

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
