package br.com.jlais.luci.ui.home

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import br.com.jlais.luci.R
import br.com.jlais.luci.databinding.FragmentHomeBinding
import br.com.jlais.luci.model.Word
import br.com.jlais.luci.repository.FavoritesRepository
import br.com.jlais.luci.repository.WordRepository

class HomeFragment :
    Fragment(),
    HomeContract.View {
    private var _binding: FragmentHomeBinding? = null
    private val binding get() = _binding!!

    private val presenter: HomeContract.Presenter by lazy {
        HomePresenter(
            wordRepository = WordRepository,
            favoritesRepository = FavoritesRepository,
        )
    }

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?,
    ): View {
        _binding = FragmentHomeBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(
        view: View,
        savedInstanceState: Bundle?,
    ) {
        super.onViewCreated(view, savedInstanceState)

        presenter.attach(this)
        presenter.loadDailyWord()

        binding.btnNextWord.setOnClickListener {
            presenter.onNextWord()
        }

        binding.btnFavorite.setOnClickListener {
            presenter.onToggleFavorite()
        }
    }

    override fun showWord(word: Word) {
        binding.tvWord.text = word.title
        binding.tvMeaning.text = word.meaning
    }

    override fun showWordPosition(
        current: Int,
        total: Int,
    ) {
        binding.tvWordCount.text = getString(R.string.word_count, current, total)
    }

    override fun showFavoriteState(isFavorite: Boolean) {
        val iconRes = if (isFavorite) R.drawable.ic_favorite_filled else R.drawable.ic_favorite_outlined
        binding.btnFavorite.setImageResource(iconRes)
    }

    override fun onDestroyView() {
        super.onDestroyView()
        presenter.detach()
        _binding = null
    }
}
