package br.com.jlais.luci.ui.settings

import android.content.Intent
import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.core.net.toUri
import androidx.fragment.app.Fragment
import br.com.jlais.luci.databinding.FragmentSettingsBinding
import br.com.jlais.luci.repository.AppInfoRepository

class SettingsFragment :
    Fragment(),
    SettingsContract.View {
    private var _binding: FragmentSettingsBinding? = null
    private val binding get() = _binding!!

    private val presenter: SettingsContract.Presenter by lazy {
        SettingsPresenter(
            appInfoRepository = AppInfoRepository(requireContext()),
        )
    }

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?,
    ): View {
        _binding = FragmentSettingsBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(
        view: View,
        savedInstanceState: Bundle?,
    ) {
        super.onViewCreated(view, savedInstanceState)

        presenter.attach(this)
        presenter.loadSettings()

        binding.tvTermsOfService.setOnClickListener { presenter.onTermsOfServiceClick() }
        binding.tvPrivacyPolicy.setOnClickListener { presenter.onPrivacyPolicyClick() }
        binding.tvRateApp.setOnClickListener { presenter.onRateAppClick() }
    }

    override fun showAppVersion(version: String) {
        binding.tvVersion.text = version
    }

    override fun showBuildId(buildId: String) {
        binding.tvBuildId.text = buildId
    }

    override fun showAboutText(text: String) {
        binding.tvAbout.text = text
    }

    override fun openUrl(url: String) {
        startActivity(Intent(Intent.ACTION_VIEW, url.toUri()))
    }

    override fun onDestroyView() {
        super.onDestroyView()
        presenter.detach()
        _binding = null
    }
}
