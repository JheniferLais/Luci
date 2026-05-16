package br.com.jlais.luci.ui.settings

import br.com.jlais.luci.repository.AppInfoRepository

class SettingsPresenter(
    private val appInfoRepository: AppInfoRepository,
) : SettingsContract.Presenter {
    private var view: SettingsContract.View? = null

    // TODO
    private val termsUrl = "https://your-app.com/terms"
    private val privacyUrl = "https://your-app.com/privacy"
    private val playStoreUrl = "https://play.google.com/store/apps/details?id=br.com.jlais.luci"

    override fun attach(view: SettingsContract.View) {
        this.view = view
    }

    override fun detach() {
        view = null
    }

    override fun loadSettings() {
        view?.showAppVersion(appInfoRepository.getVersionName())
        view?.showBuildId(appInfoRepository.getBuildId())
        view?.showAboutText(appInfoRepository.getAboutText())
    }

    override fun onTermsOfServiceClick() {
        view?.openUrl(termsUrl)
    }

    override fun onPrivacyPolicyClick() {
        view?.openUrl(privacyUrl)
    }

    override fun onRateAppClick() {
        view?.openUrl(playStoreUrl)
    }
}
