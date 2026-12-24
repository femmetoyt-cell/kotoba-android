# Kotoba product and content plan

## Learning sequence
1. Hiragana recognition and recall.
2. Katakana recognition and recall.
3. Basic kana combinations, voiced sounds, long vowels, small っ, and mora practice.
4. Introduce kanji in small cumulative sets with original component explanations and mnemonic images.
5. Add standard readings with sourced labels; distinguish official Jōyō readings from other dictionary-attested readings.
6. Build vocabulary only from taught characters and kana.
7. Introduce grammar incrementally, then short controlled sentences using only previously taught grammar and vocabulary.
8. Review recognition, written recall, vocabulary, and sentence comprehension on separate prompts.

## Heisig-inspired teaching
Use the general learning ideas of decomposing characters into memorable components, assigning a concise distinguishing meaning, and creating original visual mnemonics. Do not copy the book's proprietary keyword list, stories, lesson text, or sequence. Kotoba's own component vocabulary and learning order must be authored independently.

## Content integrity gates
- Starter kanji are teaching examples, not a frequency list.
- Before adding the full 1,000, choose a named corpus, version, ranking method, and compatible license. Document whether frequency counts are from newspaper, balanced written Japanese, subtitles, or another domain.
- Record provenance per character, reading, sense, and example word.
- Use the Agency for Cultural Affairs' Jōyō list for official Jōyō status/readings; use authoritative dictionary or NINJAL resources for additional readings and lexical facts.
- Use standard dictionary senses only. Keep colloquial, slang, and internet meanings out unless separately requested and independently verified.
- Do not copy Tae Kim's prose. Create original explanations informed by its publicly available grammar coverage and cite the guide as a learning reference in-app.
- Never represent an unsourced mnemonic as etymology. Mnemonics are memory aids, not historical explanations.

## Spaced repetition
The initial scheduler is an isolated provisional FSRS-shaped implementation with a documented forgetting curve. It must be validated against a maintained FSRS reference implementation and parameter set before the app claims exact FSRS conformance. Persist review state locally; later add import/export and optional encrypted backup.

## Milestones
- M0: Native app shell, kana grid, starter kanji lessons, local review-state storage, CI.
- M1: Complete kana tables and drills, kana combinations, onboarding, robust local progress.
- M2: Verified 1,000-kanji dataset and cumulative vocabulary/sentence lessons.
- M3: Canonical FSRS integration and regression tests against reference vectors.
- M4: Accessibility, content audit, offline QA, release signing and Play-ready build.
