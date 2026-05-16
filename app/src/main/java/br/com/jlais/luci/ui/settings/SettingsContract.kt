package br.com.jlais.luci.ui.settings

interface SettingsContract {
    interface View {
        fun showAppVersion(version: String)

        fun showBuildId(buildId: String)

        fun showAboutText(text: String)

        fun openUrl(url: String)
    }

    interface Presenter {
        fun attach(view: View)

        fun detach()

        fun loadSettings()

        fun onTermsOfServiceClick()

        fun onPrivacyPolicyClick()

        fun onRateAppClick()
    }
}
