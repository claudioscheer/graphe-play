package app.graphe.cartoes.domain

import kotlin.random.Random

data class ClozeToken(
    val leadingPunctuation: String,
    val word: String,
    val trailingPunctuation: String,
    val whitespaceAfter: String,
) {
    val raw: String
        get() = "$leadingPunctuation$word$trailingPunctuation$whitespaceAfter"
}

data class ClozeVerse(
    val tokens: List<ClozeToken>,
    val blankedIndices: Set<Int>,
)

private val TOKEN_REGEX = Regex("\\S+\\s*")

private val PORTUGUESE_STOPWORDS = setOf(
    // Articles
    "o", "a", "os", "as", "um", "uma", "uns", "umas",
    // Prepositions & contractions
    "de", "do", "da", "dos", "das", "dum", "duma", "duns", "dumas",
    "em", "no", "na", "nos", "nas", "num", "numa", "nuns", "numas",
    "por", "pelo", "pela", "pelos", "pelas", "per",
    "para", "pra", "com", "sem", "sob", "sobre", "entre", "até", "após",
    "ante", "contra", "desde", "perante", "trás",
    "à", "às", "ao", "aos",
    // Conjunctions & relatives
    "e", "ou", "mas", "porém", "contudo", "todavia", "entretanto",
    "porque", "pois", "que", "se", "como", "quando", "onde", "aonde",
    "quem", "qual", "quais", "cujo", "cuja", "cujos", "cujas",
    "nem", "logo", "portanto", "assim", "então", "embora", "conforme",
    // Pronouns & determiners
    "eu", "tu", "ele", "ela", "nós", "vós", "eles", "elas",
    "me", "te", "nos", "vos", "lhe", "lhes", "mim", "ti", "si", "comigo", "contigo", "consigo",
    "meu", "minha", "meus", "minhas",
    "teu", "tua", "teus", "tuas",
    "seu", "sua", "seus", "suas",
    "nosso", "nossa", "nossos", "nossas",
    "vosso", "vossa", "vossos", "vossas",
    "este", "esta", "estes", "estas",
    "esse", "essa", "esses", "essas",
    "aquele", "aquela", "aqueles", "aquelas", "àquele", "àquela", "àqueles", "àquelas",
    "isto", "isso", "aquilo",
    "todo", "toda", "todos", "todas", "tudo", "nada", "algo", "alguém", "ninguém",
    "cada", "outro", "outra", "outros", "outras", "mesmo", "mesma", "mesmos", "mesmas",
    "algum", "alguma", "alguns", "algumas", "nenhum", "nenhuma",
    "muito", "muita", "muitos", "muitas", "pouco", "pouca", "poucos", "poucas",
    "mais", "menos", "tão", "tanto", "tanta", "tantos", "tantas",
    // High-frequency auxiliaries & adverbs
    "é", "são", "era", "eram", "foi", "foram", "ser", "seja", "sejam",
    "está", "estão", "estava", "estavam", "estar",
    "tem", "têm", "tinha", "tinham", "ter", "há", "havia",
    "não", "sim", "já", "ainda", "também", "só", "apenas", "bem", "mal", "aqui", "ali", "lá",
)

fun buildCloze(
    text: String,
    targetBlanks: Int = 3,
    random: Random = Random.Default,
): ClozeVerse {
    val trimmed = text.trim()
    if (trimmed.isEmpty() || targetBlanks <= 0) {
        val tokens = tokenize(trimmed)
        return ClozeVerse(tokens = tokens, blankedIndices = emptySet())
    }

    val tokens = tokenize(trimmed)
    val contentCandidates = tokens.indices.filter { index ->
        isContentWord(tokens[index].word)
    }

    val selectedIndices = when {
        contentCandidates.isNotEmpty() -> {
            val count = when {
                contentCandidates.size >= 3 -> minOf(targetBlanks, contentCandidates.size - 2)
                else -> minOf(targetBlanks, 1)
            }
            contentCandidates.shuffled(random).take(count).toSet()
        }
        else -> {
            val fallbackCandidates = tokens.indices.filter { tokens[it].word.isNotEmpty() }
            if (fallbackCandidates.isEmpty()) {
                emptySet()
            } else {
                setOf(fallbackCandidates.random(random))
            }
        }
    }

    return ClozeVerse(tokens = tokens, blankedIndices = selectedIndices)
}

private fun isContentWord(word: String): Boolean {
    if (word.length <= 1) return false
    if (word.all { it.isDigit() }) return false
    return word.lowercase() !in PORTUGUESE_STOPWORDS
}

private fun tokenize(text: String): List<ClozeToken> {
    if (text.isEmpty()) return emptyList()
    return TOKEN_REGEX.findAll(text).map { match ->
        val chunk = match.value
        val contentEnd = chunk.indexOfLast { !it.isWhitespace() } + 1
        val coreChunk = chunk.substring(0, contentEnd)
        val whitespace = chunk.substring(contentEnd)

        val firstWordChar = coreChunk.indexOfFirst { it.isLetterOrDigit() }
        if (firstWordChar < 0) {
            ClozeToken(
                leadingPunctuation = coreChunk,
                word = "",
                trailingPunctuation = "",
                whitespaceAfter = whitespace,
            )
        } else {
            val lastWordChar = coreChunk.indexOfLast { it.isLetterOrDigit() }
            ClozeToken(
                leadingPunctuation = coreChunk.substring(0, firstWordChar),
                word = coreChunk.substring(firstWordChar, lastWordChar + 1),
                trailingPunctuation = coreChunk.substring(lastWordChar + 1),
                whitespaceAfter = whitespace,
            )
        }
    }.toList()
}
