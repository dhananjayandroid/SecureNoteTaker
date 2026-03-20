package com.dynamic.app.ui

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.dynamic.app.mvi.ViewEffect
import com.dynamic.app.mvi.ViewIntent
import com.dynamic.app.mvi.ViewState
import com.dynamic.auth.AuthManager
import com.dynamic.network.ApiService
import com.dynamic.security.SecurityManager
import com.dynamic.smart.SmartManager
import com.dynamic.design.components.NoteItem
import com.dynamic.data.local.NoteEntity
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.channels.Channel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharedFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.receiveAsFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import org.json.JSONObject
import javax.inject.Inject

import com.dynamic.design.theme.SettingsManager

data class DynamicState(
    val isLoading: Boolean = false,
    val jsonContent: String? = null,
    val error: String? = null,
    val themeMode: Int = 0,
    val isBiometricEnabled: Boolean = false,
    val isAutoSaveEnabled: Boolean = true,
    val defaultNoteType: String = "Markdown Editor",
    val language: String = "English (UK)",
    val fontSize: Float = 16f,
    val notes: List<NoteItem> = emptyList(),
    val editPayload: Map<String, String>? = null
)

sealed class DynamicIntent : ViewIntent {
    data class InitFlow(val journey: String) : DynamicIntent()
    data class ActionTriggered(val action: String, val payload: Map<String, String>? = null) : DynamicIntent()
}

sealed class DynamicEffect : ViewEffect {
    object ShowAuthPrompt : DynamicEffect()
}

@HiltViewModel
class DynamicViewModel @Inject constructor(
    private val apiService: ApiService,
    private val authManager: AuthManager,
    private val smartManager: SmartManager,
    private val securityManager: SecurityManager,
    private val settingsManager: SettingsManager
) : ViewModel() {

    private val _state = MutableStateFlow(DynamicState())
    val state: StateFlow<DynamicState> = _state.asStateFlow()

    private val _effect = Channel<DynamicEffect>(Channel.BUFFERED)
    val effect = _effect.receiveAsFlow()

    private var flowConfig: JSONObject? = null
    private var currentScreenId: String? = null

    init {
        // Sync biometric preference from encrypted prefs into state
        _state.value = _state.value.copy(isBiometricEnabled = authManager.isBiometricEnabled())

        viewModelScope.launch {
            settingsManager.themeMode.collect { mode ->
                _state.value = _state.value.copy(themeMode = mode)
            }
        }

        viewModelScope.launch {
            settingsManager.isAutoSaveEnabled.collect { enabled ->
                _state.value = _state.value.copy(isAutoSaveEnabled = enabled)
            }
        }

        viewModelScope.launch {
            settingsManager.language.collect { lang ->
                _state.value = _state.value.copy(language = lang)
            }
        }

        viewModelScope.launch {
            settingsManager.defaultNoteType.collect { type ->
                _state.value = _state.value.copy(defaultNoteType = type)
            }
        }

        viewModelScope.launch {
            settingsManager.fontSize.collect { size ->
                _state.value = _state.value.copy(fontSize = size)
            }
        }

        // Sync notes from DB into state on start
        viewModelScope.launch {
            try {
                val storedNotes = smartManager.getAllNoteEntities().toNoteItems()
                _state.value = _state.value.copy(notes = storedNotes)
            } catch (_: Exception) {}
        }

        if (securityManager.isDeviceRooted()) {
            _state.value = _state.value.copy(error = "Security Violation: Rooted Device")
        } else {
            // Journey Orchestration
            if (authManager.isLoggedIn()) {
                if (authManager.getSavedPin() != null) {
                    processIntent(DynamicIntent.ActionTriggered("ACTION_REQUIRE_AUTH"))
                } else {
                    processIntent(DynamicIntent.InitFlow("main"))
                }
            } else {
                processIntent(DynamicIntent.InitFlow("auth"))
            }
        }
    }

    fun processIntent(intent: DynamicIntent) {
        if (securityManager.isDeviceRooted()) return

        when (intent) {
            is DynamicIntent.InitFlow       -> fetchFlow(intent.journey)
            is DynamicIntent.ActionTriggered -> handleAction(intent.action, intent.payload)
        }
    }

    private fun fetchFlow(journey: String) {
        viewModelScope.launch {
            _state.value = _state.value.copy(isLoading = true)
            try {
                val response = apiService.getFlow(journey)
                val flowJson = JSONObject(response.string())
                flowConfig = flowJson
                val startDest = flowJson.optString("start_destination", "login")
                loadScreen(startDest)
            } catch (e: Exception) {
                _state.value = _state.value.copy(isLoading = false, error = e.localizedMessage ?: "Flow parsing failed: $journey")
            }
        }
    }

    private fun loadScreen(screenId: String) {
        currentScreenId = screenId
        viewModelScope.launch {
            _state.value = _state.value.copy(isLoading = true)
            try {
                val response  = apiService.getScreen(screenId)
                val jsonString = response.string()
                _state.value = _state.value.copy(isLoading = false, jsonContent = jsonString)
            } catch (e: Exception) {
                _state.value = _state.value.copy(isLoading = false, error = e.localizedMessage)
            }
        }
    }

    private fun navigateViaFlow(action: String) {
        val flow = flowConfig ?: return
        val screens = flow.optJSONObject("screens") ?: return
        val currentScreenConfig = screens.optJSONObject(currentScreenId ?: "") ?: return
        val transitions = currentScreenConfig.optJSONObject("transitions") ?: return

        val nextScreenId = transitions.optString(action)
        if (nextScreenId.isNotEmpty()) {
            loadScreen(nextScreenId)
        }
    }

    private fun handleAction(action: String, payload: Map<String, String>?) {
        when (action) {
            "ACTION_LOGIN", "ACTION_LOGIN_GOOGLE", "ACTION_LOGIN_APPLE", "ACTION_LOGIN_GUEST" -> {
                authManager.authenticate()
                navigateViaFlow("ACTION_LOGIN_SUCCESS")
            }
            "ACTION_GET_STARTED" -> { /* no-op or trigger login */ }
            "ACTION_BIOMETRIC_AUTH" -> {
                viewModelScope.launch { _effect.send(DynamicEffect.ShowAuthPrompt) }
            }
            "ACTION_FORGOT_PIN" -> { /* Handle forgot pin */ }
            "ACTION_SET_PIN" -> {
                val pin = payload?.get("pin_input")
                if (!pin.isNullOrEmpty()) {
                    authManager.savePin(pin)
                    processIntent(DynamicIntent.InitFlow("main"))
                }
            }
            "ACTION_SAVE_NOTE" -> {
                val title   = payload?.get("title_input") ?: ""
                val rawNote = payload?.get("note_input") ?: "Empty note"
                val taggedData = smartManager.autoTag(rawNote)
                val colorArea  = smartManager.autoColor(rawNote)

                viewModelScope.launch {
                    try {
                        apiService.saveNote(mapOf(
                            "title"   to title,
                            "content" to rawNote,
                            "tag"     to taggedData,
                            "color"   to colorArea
                        ))
                        // Refresh note list in state
                        val storedNotes = smartManager.getAllNoteEntities().toNoteItems()
                        _state.value = _state.value.copy(notes = storedNotes, editPayload = null)
                        smartManager.syncNotes()
                        navigateViaFlow("ACTION_SAVE_SUCCESS")
                    } catch (_: Exception) {}
                }
            }
            "ACTION_UPDATE_NOTE" -> {
                val noteId  = payload?.get("note_id")?.toLongOrNull() ?: 0L
                val title   = payload?.get("title_input") ?: ""
                val rawNote = payload?.get("note_input") ?: "Empty note"
                val taggedData = smartManager.autoTag(rawNote)
                val colorArea  = smartManager.autoColor(rawNote)

                viewModelScope.launch {
                    try {
                        apiService.saveNote(mapOf(
                            "id"      to noteId.toString(),
                            "title"   to title,
                            "content" to rawNote,
                            "tag"     to taggedData,
                            "color"   to colorArea
                        ))
                        val storedNotes = smartManager.getAllNoteEntities().toNoteItems()
                        _state.value = _state.value.copy(notes = storedNotes, editPayload = null)
                        navigateViaFlow("ACTION_UPDATE_SUCCESS")
                    } catch (_: Exception) {}
                }
            }
            "ACTION_EDIT_NOTE" -> {
                _state.value = _state.value.copy(editPayload = payload)
                navigateViaFlow("ACTION_EDIT_NOTE")
            }
            "ACTION_VERIFY_PIN" -> {
                val pin = payload?.get("pin_input")
                if (pin == authManager.getSavedPin() && !pin.isNullOrEmpty()) {
                    processIntent(DynamicIntent.InitFlow("main"))
                } else {
                    _state.value = _state.value.copy(error = "Incorrect PIN")
                }
            }
            "ACTION_REQUIRE_AUTH" -> {
                viewModelScope.launch { _effect.send(DynamicEffect.ShowAuthPrompt) }
            }
            "ACTION_AUTH_SUCCESS"  -> processIntent(DynamicIntent.InitFlow("main"))
            "ACTION_THEME_LIGHT"   -> settingsManager.setThemeMode(1)
            "ACTION_THEME_DARK"    -> settingsManager.setThemeMode(2)
            "ACTION_THEME_SYSTEM"  -> settingsManager.setThemeMode(0)
            "ACTION_TOGGLE_BIOMETRIC" -> {
                val newValue = !authManager.isBiometricEnabled()
                authManager.setBiometricEnabled(newValue)
                _state.value = _state.value.copy(isBiometricEnabled = newValue)
            }
            "ACTION_SIGN_OUT" -> {
                authManager.setLoggedIn(false)
                processIntent(DynamicIntent.InitFlow("auth"))
            }
            "ACTION_CHANGE_PIN" -> {
                // Navigate to change PIN flow (future)
                navigateViaFlow("ACTION_CHANGE_PIN")
            }
            "ACTION_TOGGLE_AUTOSAVE" -> {
                val newValue = !_state.value.isAutoSaveEnabled
                settingsManager.setAutoSaveEnabled(newValue)
            }
            "ACTION_CHANGE_LANGUAGE" -> {
                // Simple cycle for demo/functionality
                val langs = listOf("English (UK)", "English (US)", "Deutsch", "Français")
                val current = _state.value.language
                val index = langs.indexOf(current)
                val next = langs[(index + 1) % langs.size]
                settingsManager.setLanguage(next)
            }
            "ACTION_CHANGE_DEFAULT_NOTE_TYPE" -> {
                val types = listOf("Markdown Editor", "Rich Text", "Plain Text", "AI Draft")
                val current = _state.value.defaultNoteType
                val index = types.indexOf(current)
                val next = types[(index + 1) % types.size]
                settingsManager.setDefaultNoteType(next)
            }
            "ACTION_CHANGE_FONT_SIZE" -> {
                val size = payload?.get("size")?.toFloatOrNull() ?: 16f
                settingsManager.setFontSize(size)
            }
            "ACTION_BACK" -> {
                _state.value = _state.value.copy(editPayload = null)
                navigateViaFlow("ACTION_BACK")
            }
            "ACTION_ADD_NOTE" -> {
                _state.value = _state.value.copy(editPayload = null)
                navigateViaFlow("ACTION_ADD_NOTE")
            }
            else -> navigateViaFlow(action)
        }
    }

    // Maps NoteEntity list to NoteItem UI models
    private fun List<NoteEntity>.toNoteItems(): List<NoteItem> = map { entity ->
        NoteItem(
            id      = entity.id.toLong(),
            title   = entity.title.ifEmpty { "Untitled" },
            content = entity.content,
            tag     = entity.tag,
            color   = entity.color,
            timeAgo = formatTimeAgo(entity.lastModified)
        )
    }

    private fun formatTimeAgo(epochMillis: Long): String {
        val diff = System.currentTimeMillis() - epochMillis
        val minutes = diff / 60_000
        return when {
            minutes < 1    -> "just now"
            minutes < 60   -> "${minutes}m ago"
            minutes < 1440 -> "${minutes / 60}h ago"
            else           -> "${minutes / 1440}d ago"
        }
    }
}
