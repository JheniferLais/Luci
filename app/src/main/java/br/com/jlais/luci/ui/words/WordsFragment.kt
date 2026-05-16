package br.com.jlais.luci.ui.words

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.core.widget.addTextChangedListener
import androidx.fragment.app.Fragment
import androidx.recyclerview.widget.LinearLayoutManager
import br.com.jlais.luci.databinding.FragmentWordsBinding
import br.com.jlais.luci.model.Word
import br.com.jlais.luci.repository.FavoritesRepository
import br.com.jlais.luci.repository.WordRepository

class WordsFragment :
    Fragment(),
    WordsContract.View {
    private var _binding: FragmentWordsBinding? = null
    private val binding get() = _binding!!

    private val presenter: WordsContract.Presenter by lazy {
        WordsPresenter(
            wordRepository = WordRepository,
            favoritesRepository = FavoritesRepository,
        )
    }

    private lateinit var adapter: WordsAdapter

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?,
    ): View {
        _binding = FragmentWordsBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(
        view: View,
        savedInstanceState: Bundle?,
    ) {
        super.onViewCreated(view, savedInstanceState)

        adapter =
            WordsAdapter(
                favoritesRepository = FavoritesRepository,
                onFavoriteClick = { word -> presenter.onToggleFavorite(word) },
            )

        binding.rvWords.layoutManager = LinearLayoutManager(requireContext())
        binding.rvWords.adapter = adapter

        binding.etSearch.addTextChangedListener { text ->
            presenter.onSearch(text?.toString().orEmpty())
        }

        presenter.attach(this)
        presenter.loadWords()
    }

    override fun showWords(words: List<Word>) {
        adapter.submitList(words)
    }

    override fun showFilteredWords(words: List<Word>) {
        adapter.submitList(words)
    }

    override fun onDestroyView() {
        super.onDestroyView()
        presenter.detach()
        _binding = null
    }
}
