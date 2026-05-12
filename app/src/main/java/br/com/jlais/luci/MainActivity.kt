package br.com.jlais.luci

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import br.com.jlais.luci.databinding.ActivityMainBinding
import br.com.jlais.luci.repository.WordRepository

class MainActivity : AppCompatActivity() {
    private lateinit var binding: ActivityMainBinding
    private var currentIndex = 0

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        val dailyWord = WordRepository.getDailyWord()
        currentIndex = WordRepository.words.indexOf(dailyWord).coerceAtLeast(0)

        displayWord(currentIndex)

        binding.btnNextWord.setOnClickListener {
            currentIndex = (currentIndex + 1) % WordRepository.words.size
            displayWord(currentIndex)
        }
    }

    private fun displayWord(index: Int) {
        val word = WordRepository.words[index]
        binding.tvWord.text = word.title
        binding.tvMeaning.text = word.meaning
        binding.tvWordCount.text =
            getString(
                R.string.word_count,
                index + 1,
                WordRepository.words.size,
            )
    }
}
