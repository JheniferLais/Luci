package br.com.jlais.luci.ui.words

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.DiffUtil
import androidx.recyclerview.widget.ListAdapter
import androidx.recyclerview.widget.RecyclerView
import br.com.jlais.luci.R
import br.com.jlais.luci.databinding.ItemWordBinding
import br.com.jlais.luci.model.Word
import br.com.jlais.luci.repository.FavoritesRepository

class WordsAdapter(
    private val favoritesRepository: FavoritesRepository,
    private val onFavoriteClick: (Word) -> Unit,
) : ListAdapter<Word, WordsAdapter.WordViewHolder>(WordDiffCallback()) {
    override fun onCreateViewHolder(
        parent: ViewGroup,
        viewType: Int,
    ): WordViewHolder {
        val binding = ItemWordBinding.inflate(LayoutInflater.from(parent.context), parent, false)
        return WordViewHolder(binding)
    }

    override fun onBindViewHolder(
        holder: WordViewHolder,
        position: Int,
    ) {
        holder.bind(getItem(position))
    }

    inner class WordViewHolder(
        private val binding: ItemWordBinding,
    ) : RecyclerView.ViewHolder(binding.root) {
        fun bind(word: Word) {
            binding.tvWordTitle.text = word.title

            val isFavorite = favoritesRepository.isFavorite(word)
            val iconRes = if (isFavorite) R.drawable.ic_favorite_filled else R.drawable.ic_favorite_outlined
            binding.btnFavorite.setImageResource(iconRes)

            binding.btnFavorite.setOnClickListener {
                onFavoriteClick(word)
            }
        }
    }

    class WordDiffCallback : DiffUtil.ItemCallback<Word>() {
        override fun areItemsTheSame(
            oldItem: Word,
            newItem: Word,
        ): Boolean = oldItem.title == newItem.title

        override fun areContentsTheSame(
            oldItem: Word,
            newItem: Word,
        ): Boolean = oldItem == newItem
    }
}
