package br.baixador.app

import android.content.Context
import android.content.res.Configuration
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue

/**
 * Tema do app: "sistema" (padrão do celular), "claro" ou "escuro".
 * Mesmas cores dos apps Windows (Theme.cs). As cores em Ui.kt leem [dark], então trocar o tema
 * redesenha a tela na hora.
 */
object ThemePrefs {
    const val SYSTEM = "sistema"
    const val LIGHT = "claro"
    const val DARK = "escuro"

    private const val FILE = "tema"
    private lateinit var ctx: Context

    var mode by mutableStateOf(SYSTEM)
        private set

    /** tema do celular; atualizado em MainActivity (a Activity é recriada quando o celular troca de tema) */
    var systemDark by mutableStateOf(false)

    val dark: Boolean
        get() = when (mode) {
            LIGHT -> false
            DARK -> true
            else -> systemDark
        }

    fun init(c: Context) {
        ctx = c.applicationContext
        mode = ctx.getSharedPreferences(FILE, Context.MODE_PRIVATE).getString("modo", SYSTEM) ?: SYSTEM
    }

    fun readSystem(c: Context) {
        systemDark = (c.resources.configuration.uiMode and Configuration.UI_MODE_NIGHT_MASK) == Configuration.UI_MODE_NIGHT_YES
    }

    fun set(m: String) {
        mode = m
        ctx.getSharedPreferences(FILE, Context.MODE_PRIVATE).edit().putString("modo", m).apply()
    }

    fun label(m: String) = when (m) {
        LIGHT -> "Claro"
        DARK -> "Escuro"
        else -> "Padrão do celular"
    }
}
