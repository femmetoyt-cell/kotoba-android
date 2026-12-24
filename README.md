# Kotoba

An offline-first Android Japanese-learning app. The initial implementation establishes the native Kotlin/Compose application, local review persistence, kana practice, and an incremental kanji curriculum foundation.

## Build

Open the project in Android Studio (AGP 8.7.3, Gradle 8.10.2, JDK 17), or run `gradle assembleDebug` with an Android SDK installed.

## Curriculum and content policy

- Original, Heisig-inspired component mnemonics; no reproduction of *Remembering the Kanji* text, keywords, stories, or ordering.
- Kana first, then cumulative kanji, vocabulary, and controlled sentences.
- Kanji frequency rankings and readings must be sourced, versioned, and licensed before the complete 1,000-character corpus is shipped. The starter content is explicitly illustrative, not represented as a frequency ranking.
- Standard dictionary senses only; no unsourced colloquial definitions.
- Offline-first storage. FSRS-style scheduling parameters are isolated and documented for validation against a reference implementation before claiming exact FSRS conformance.

## Status

Early project foundation. Not yet a complete 1,000-kanji course or release-ready APK.
