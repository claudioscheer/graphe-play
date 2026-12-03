# Verse Cloze Memorization Design

**Date:** 2026-12-02
**Status:** Approved

## Goal

Replace reference-only verse memorization on the front of the memorize card with cloze deletion (fill-in-the-blank). Showing the verse with ~3 key content words blanked out gives the learner real context while still requiring active recall, and flipping the card reveals the full verse with the blanked words highlighted.

## Architecture

### 1. Domain Cloze Model (`domain/.../Cloze.kt`)

- **`ClozeToken`**: Represents a single whitespace-delimited token from the verse text, split into:
  - `leadingPunctuation: String`
  - `word: String`
  - `trailingPunctuation: String`
  - `whitespaceAfter: String`
- **`ClozeVerse`**: Holds `tokens: List<ClozeToken>` and `blankedIndices: Set<Int>`.
- **`buildCloze(text: String, targetBlanks: Int = 3, random: Random = Random.Default): ClozeVerse`**:
  - Tokenizes `text` preserving punctuation and whitespace.
  - Filters candidate indices to meaningful Portuguese content words by skipping:
    - Tokens with empty `word`, pure digits, or length ≤ 1.
    - Portuguese stopwords (articles, prepositions, contractions, conjunctions, common pronouns, and high-frequency auxiliary/filler words such as *o, a, os, as, um, uma, de, do, da, em, no, na, e, que, para, com, por, se, não, é, são*, etc.).
  - Caps blank count for short verses so at least 1–2 content words remain visible for context:
    - `candidates.size >= 5` → `minOf(targetBlanks, candidates.size - 2)` (3 blanks)
    - `candidates.size in 3..4` → `candidates.size - 2` (1–2 blanks)
    - `candidates.size == 2` → `1` blank
    - `candidates.size == 1` → `1` blank
    - `candidates.isEmpty()` → falls back to picking 1 non-empty token if any exist, otherwise 0 blanks.
  - Selects `blankCount` indices randomly using `random`.

### 2. UI Rendering (`app/.../ui/`)

- **`AutoSizeText.kt`**:
  - Add an `AnnotatedString` overload of `AutoSizeText` (the existing `String` overload delegates to it).
  - `TextMeasurer` and `Text` both support `AnnotatedString`, preserving binary-search font sizing and scroll fallback.
- **`MemorizeViewModel.kt`**:
  - Add `cloze: ClozeVerse? = null` to `MemorizeUiState`.
  - In `draw()`, compute `buildCloze(verse.text)` and store it in `MemorizeUiState` alongside `card`.
- **`MemorizeScreen.kt` & `StudyScreen.kt` (`FlashCard`)**:
  - Pass optional `frontContent: (@Composable () -> Unit)? = null` and `backContent: (@Composable () -> Unit)? = null` (or custom `AnnotatedString` prompt/answer) into `FlashCard` so `StudyScreen` remains unchanged while `MemorizeScreen` gets tailored front/back rendering:
    - **Front (`Cream`):** Reference header (`João 3:16`) at the top in `Navy.copy(alpha = 0.65f)`, followed by `AutoSizeText` rendering the cloze verse in `Navy`, with blanked words replaced by `"_____"` (styled in `Navy.copy(alpha = 0.45f)` with `FontWeight.SemiBold`) and punctuation preserved outside the blank.
    - **Back (`Navy`):** `AutoSizeText` rendering the full verse in `Color.White`, with previously blanked words highlighted in `Mint` + `FontWeight.SemiBold`.
  - Tap-to-flip, `Errei` / `Acertei` grading, scope selection, and `VerseDialog` remain unchanged.

## Testing

- Unit tests in `domain/src/test/kotlin/app/graphe/cartoes/domain/ClozeTest.kt`:
  - Portuguese stopwords are skipped when content words are available.
  - Punctuation stays outside blanks (`"mundo,"` → `"_____,"`).
  - Normal verses get 3 blanks; short verses (1–4 content words) cap blanks to preserve context.
  - Empty/whitespace-only input returns empty tokens and no blanks.
  - Deterministic behavior with seeded `Random`.
