package br.com.jlais.luci.repository

import br.com.jlais.luci.model.Word
import java.util.Calendar

object WordRepository {

    val words = listOf(
        Word(
            title = "Perspicaz",
            meaning = "Pessoa que compreende e analisa situações com rapidez e profundidade."
        ),
        Word(
            title = "Efêmero",
            meaning = "Algo que dura muito pouco tempo; passageiro, transitório."
        ),
        Word(
            title = "Intrínseco",
            meaning = "Que é próprio da natureza de algo; essencial, inerente."
        ),
        Word(
            title = "Resiliência",
            meaning = "Capacidade de se recuperar rapidamente de dificuldades ou adversidades."
        ),
        Word(
            title = "Pragmatismo",
            meaning = "Abordagem prática que avalia ideias com base em suas consequências reais."
        ),
        Word(
            title = "Serendipidade",
            meaning = "Descoberta feliz e inesperada de algo valioso por acaso."
        ),
        Word(
            title = "Melancolia",
            meaning = "Estado de tristeza profunda e contemplativa, geralmente sem causa aparente."
        ),
        Word(
            title = "Eloquente",
            meaning = "Que se expressa com facilidade, clareza e poder de persuasão."
        ),
        Word(
            title = "Lacônico",
            meaning = "Que usa poucas palavras para expressar muito; breve e conciso."
        ),
        Word(
            title = "Sinestesia",
            meaning = "Sensação em que um estímulo evoca a percepção de outro sentido."
        )
    )

    fun getDailyWord(): Word {
        val dayOfYear = Calendar.getInstance().get(Calendar.DAY_OF_YEAR)
        return words[dayOfYear % words.size]
    }
}
