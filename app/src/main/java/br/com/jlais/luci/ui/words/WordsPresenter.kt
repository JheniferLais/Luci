package br.com.jlais.luci.ui.words

import br.com.jlais.luci.model.Word
import br.com.jlais.luci.repository.FavoritesRepository
import br.com.jlais.luci.repository.WordRepository

class WordsPresenter(
    private val wordRepository: WordRepository,
    private val favoritesRepository: FavoritesRepository,
) : WordsContract.Presenter {
    private var view: WordsContract.View? = null
    private var allWords: List<Word> = emptyList()

    override fun attach(view: WordsContract.View) {
        this.view = view
    }

    override fun detach() {
        view = null
    }

    override fun loadWords() {
        allWords = wordRepository.words
        view?.showWords(allWords)
    }

    override fun onSearch(query: String) {
        val filtered =
            if (query.isBlank()) {
                allWords
            } else {
                allWords.filter { it.title.contains(query, ignoreCase = true) }
            }
        view?.showFilteredWords(filtered)
    }

    override fun onToggleFavorite(word: Word) {
        favoritesRepository.toggleFavorite(word)
        // Re-emite a lista atual para atualizar o estado visual
        view?.showWords(allWords)
    }
}
