package br.com.jlais.luci.ui.home

import br.com.jlais.luci.model.Word

interface HomeContract {
    interface View {
        fun showWord(word: Word)

        fun showWordPosition(
            current: Int,
            total: Int,
        )

        fun showFavoriteState(isFavorite: Boolean)
    }

    interface Presenter {
        fun attach(view: View)

        fun detach()

        fun loadDailyWord()

        fun onNextWord()

        fun onToggleFavorite()
    }
}
