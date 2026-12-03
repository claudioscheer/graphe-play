package app.graphe.cartoes.domain

import kotlin.random.Random
import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Test

class ClozeTest {
    @Test
    fun blanksThreeContentWordsAndSkipsStopwords() {
        val verse = "Porque Deus amou o mundo de tal maneira que deu o seu Filho unigênito"
        val cloze = buildCloze(verse, random = Random(42))

        assertEquals(3, cloze.blankedIndices.size)
        val blankedWords = cloze.blankedIndices.map { cloze.tokens[it].word.lowercase() }
        assertTrue("Expected no stopwords, got $blankedWords", blankedWords.none {
            it in setOf("porque", "o", "de", "que", "seu")
        })
        assertEquals(verse, cloze.tokens.joinToString("") { it.raw })
    }

    @Test
    fun preservesPunctuationOutsideBlanks() {
        val verse = "«Deus,» disse Ele: — Salva-me!"
        val cloze = buildCloze(verse, targetBlanks = 3, random = Random(7))

        assertEquals(verse, cloze.tokens.joinToString("") { it.raw })
        val godToken = cloze.tokens.first()
        assertEquals("«", godToken.leadingPunctuation)
        assertEquals("Deus", godToken.word)
        assertEquals(",»", godToken.trailingPunctuation)
        assertEquals(" ", godToken.whitespaceAfter)
    }

    @Test
    fun capsBlanksOnShortVersesToPreserveContext() {
        val twoContentWords = buildCloze("Jesus chorou.", random = Random(1))
        assertEquals(1, twoContentWords.blankedIndices.size)

        val fourContentWords = buildCloze("No princípio criou Deus céus.", random = Random(1))
        // Content words: princípio, criou, Deus, céus (4) -> caps to 2 blanks
        assertEquals(2, fourContentWords.blankedIndices.size)
    }

    @Test
    fun handlesEmptyAndWhitespaceOnlyInput() {
        val empty = buildCloze("   ")
        assertTrue(empty.tokens.isEmpty())
        assertTrue(empty.blankedIndices.isEmpty())
    }
}
