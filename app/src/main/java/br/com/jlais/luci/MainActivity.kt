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
            val targetFragment =
                when (item.itemId) {
                    R.id.nav_home -> HomeFragment()
                    R.id.nav_words -> WordsFragment()
                    R.id.nav_settings -> SettingsFragment()
                    else -> null
                }

            val currentFragment = supportFragmentManager.findFragmentById(R.id.fragment_container)

            if (targetFragment != null) {
                if (currentFragment == null || currentFragment.javaClass != targetFragment.javaClass) {
                    navigateTo(targetFragment)
                }
                true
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
