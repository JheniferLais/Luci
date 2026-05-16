package br.com.jlais.luci

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import androidx.fragment.app.Fragment
import br.com.jlais.luci.databinding.ActivityMainBinding
import br.com.jlais.luci.ui.home.HomeFragment
import br.com.jlais.luci.ui.settings.SettingsFragment
import br.com.jlais.luci.ui.words.WordsFragment

class MainActivity : AppCompatActivity() {
    private lateinit var binding: ActivityMainBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        if (savedInstanceState == null) {
            navigateTo(HomeFragment())
        }

        binding.bottomNavigation.setOnItemSelectedListener { item ->
            // 1. Descobre qual fragmento o usuário quer abrir
            val targetFragment =
                when (item.itemId) {
                    R.id.nav_home -> HomeFragment()
                    R.id.nav_words -> WordsFragment()
                    R.id.nav_settings -> SettingsFragment()
                    else -> null
                }

            // 2. Pega o fragmento que está atualmente visível na tela
            val currentFragment = supportFragmentManager.findFragmentById(R.id.fragment_container)

            // 3. Só navega se o alvo for válido E se for de uma classe diferente do atual
            if (targetFragment != null) {
                if (currentFragment == null || currentFragment.javaClass != targetFragment.javaClass) {
                    navigateTo(targetFragment)
                }
                true // Retorna true para o Android pintar o ícone como selecionado
            } else {
                false
            }
        }
    }

    private fun navigateTo(fragment: Fragment) {
        supportFragmentManager
            .beginTransaction()
            .replace(R.id.fragment_container, fragment)
            .commit()
    }
}
