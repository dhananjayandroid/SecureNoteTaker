package com.dynamic.design.theme

import android.content.Context
import dagger.hilt.android.qualifiers.ApplicationContext
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class SettingsManager @Inject constructor(
    @ApplicationContext context: Context
) {
    private val prefs = context.getSharedPreferences("app_settings", Context.MODE_PRIVATE)

    private val _themeMode = MutableStateFlow(prefs.getInt("theme_mode", 0)) // 0=System, 1=Light, 2=Dark
    val themeMode: StateFlow<Int> = _themeMode.asStateFlow()

    private val _isAutoSaveEnabled = MutableStateFlow(prefs.getBoolean("auto_save", true))
    val isAutoSaveEnabled: StateFlow<Boolean> = _isAutoSaveEnabled.asStateFlow()

    private val _language = MutableStateFlow(prefs.getString("language", "English (UK)") ?: "English (UK)")
    val language: StateFlow<String> = _language.asStateFlow()

    private val _defaultNoteType = MutableStateFlow(prefs.getString("default_note_type", "Markdown Editor") ?: "Markdown Editor")
    val defaultNoteType: StateFlow<String> = _defaultNoteType.asStateFlow()

    private val _fontSize = MutableStateFlow(prefs.getFloat("font_size", 16f))
    val fontSize: StateFlow<Float> = _fontSize.asStateFlow()

    fun setThemeMode(mode: Int) {
        prefs.edit().putInt("theme_mode", mode).apply()
        _themeMode.value = mode
    }

    fun setAutoSaveEnabled(enabled: Boolean) {
        prefs.edit().putBoolean("auto_save", enabled).apply()
        _isAutoSaveEnabled.value = enabled
    }

    fun setLanguage(lang: String) {
        prefs.edit().putString("language", lang).apply()
        _language.value = lang
    }

    fun setDefaultNoteType(type: String) {
        prefs.edit().putString("default_note_type", type).apply()
        _defaultNoteType.value = type
    }

    fun setFontSize(size: Float) {
        prefs.edit().putFloat("font_size", size).apply()
        _fontSize.value = size
    }
}
