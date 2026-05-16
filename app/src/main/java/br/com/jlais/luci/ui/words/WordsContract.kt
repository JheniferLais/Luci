package br.com.jlais.luci.ui.words

import br.com.jlais.luci.model.Word

interface WordsContract {
    interface View {
        fun showWords(words: List<Word>)

        fun showFilteredWords(words: List<Word>)
    }

    interface Presenter {
        fun attach(view: View)

        fun detach()

        fun loadWords()

        fun onSearch(query: String)

        fun onToggleFavorite(word: Word)
    }
}
