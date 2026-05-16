package br.com.jlais.luci.repository

import br.com.jlais.luci.model.Word

object FavoritesRepository {
    private val favorites = mutableSetOf<String>()

    fun isFavorite(word: Word): Boolean = favorites.contains(word.title)

    fun toggleFavorite(word: Word) {
        if (favorites.contains(word.title)) {
            favorites.remove(word.title)
        } else {
            favorites.add(word.title)
        }
    }

    fun getFavorites(allWords: List<Word>): List<Word> = allWords.filter { isFavorite(it) }
}
