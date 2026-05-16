package br.com.jlais.luci.ui.home

import br.com.jlais.luci.repository.FavoritesRepository
import br.com.jlais.luci.repository.WordRepository

class HomePresenter(
    private val wordRepository: WordRepository,
    private val favoritesRepository: FavoritesRepository,
) : HomeContract.Presenter {
    private var view: HomeContract.View? = null
    private var currentIndex: Int = 0

    override fun attach(view: HomeContract.View) {
        this.view = view
    }

    override fun detach() {
        view = null
    }

    override fun loadDailyWord() {
        val dailyWord = wordRepository.getDailyWord()
        currentIndex = wordRepository.words.indexOf(dailyWord).coerceAtLeast(0)
        displayCurrentWord()
    }

    override fun onNextWord() {
        currentIndex = (currentIndex + 1) % wordRepository.words.size
        displayCurrentWord()
    }

    override fun onToggleFavorite() {
        val word = wordRepository.words[currentIndex]
        favoritesRepository.toggleFavorite(word)
        view?.showFavoriteState(favoritesRepository.isFavorite(word))
    }

    private fun displayCurrentWord() {
        val word = wordRepository.words[currentIndex]
        view?.showWord(word)
        view?.showWordPosition(currentIndex + 1, wordRepository.words.size)
        view?.showFavoriteState(favoritesRepository.isFavorite(word))
    }
}
