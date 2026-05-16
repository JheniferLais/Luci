package br.com.jlais.luci.repository

import android.content.Context
import java.util.UUID

class AppInfoRepository(
    private val context: Context,
) {
    fun getVersionName(): String =
        try {
            val pInfo = context.packageManager.getPackageInfo(context.packageName, 0)
            "Versão: ${pInfo.versionName}"
        } catch (_: Exception) {
            "Versão: --"
        }

    fun getBuildId(): String {
        // Gera um UUID determinístico baseado no packageName como build ID estático.
        // Substitua por BuildConfig.BUILD_ID se você tiver um campo customizado no build.gradle.
        val buildUuid = UUID.nameUUIDFromBytes(context.packageName.toByteArray())
        return "Build: ${buildUuid.toString().uppercase()}"
    }

    fun getAboutText(): String =
        "\"Luci\" homenageia minha mãe, educadora, que me ensinou as primeiras palavras. " +
            "Hoje, essas mesmas palavras dão vida a este projeto. O \"Luci\" nasceu da certeza de " +
            "que grandes revoluções começam no pequeno; se hoje sou capaz de projetá-lo, " +
            "é porque um dia alguém segurou minha mão para escrever uma única letra. Criei " +
            "este app para provar que nenhum aprendizado é pequeno demais: o que você cultiva " +
            "hoje, por mais breve que seja, é o que impedirá que o seu 'eu' do futuro olhe " +
            "para trás com arrependimento."
}
