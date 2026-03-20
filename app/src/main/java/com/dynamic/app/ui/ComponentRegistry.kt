package com.dynamic.app.ui

import androidx.compose.runtime.*
import androidx.compose.foundation.layout.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.dynamic.design.components.*
import com.dynamic.logging.AppLogger
import org.json.JSONObject

object ComponentRegistry {

    @Composable
    fun Render(
        comp: JSONObject,
        inputValues: MutableMap<String, String>,
        onAction: (String, Map<String, String>) -> Unit,
        themeMode: Int = 0,
        isBiometricEnabled: Boolean = false,
        isAutoSaveEnabled: Boolean = true,
        defaultNoteType: String = "Markdown Editor",
        language: String = "English (UK)",
        fontSize: Float = 16f,
        notes: List<NoteItem> = emptyList()
    ) {
        val type = comp.optString("type")
        val id = comp.optString("id")

        when (type) {
            "text" -> {
                val value = comp.optString("value")
                val style = comp.optString("style", "body")
                DynamicText(text = value, style = style)
            }
            "button" -> {
                val text = comp.optString("text")
                val action = comp.optString("action")
                val style = comp.optString("style", "primary")
                DynamicButton(text = text, onClick = { onAction(action, inputValues.toMap()) }, style = style)
            }
            "row" -> {
                val items = comp.optJSONArray("components")
                if (items != null && items.length() > 0) {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.spacedBy(16.dp)
                    ) {
                        for (i in 0 until items.length()) {
                            val childComp = items.optJSONObject(i)
                            if (childComp != null) {
                                val w = childComp.optDouble("weight", 0.0).toFloat()
                                val modifier = if (w > 0f) Modifier.weight(w) else Modifier
                                Box(modifier = modifier) {
                                    Render(
                                        comp = childComp,
                                        inputValues = inputValues,
                                        onAction = onAction,
                                        themeMode = themeMode,
                                        isBiometricEnabled = isBiometricEnabled,
                                        isAutoSaveEnabled = isAutoSaveEnabled,
                                        defaultNoteType = defaultNoteType,
                                        language = language,
                                        fontSize = fontSize,
                                        notes = notes
                                    )
                                }
                            }
                        }
                    }
                }
            }
            "text_field" -> {
                val hint = comp.optString("hint")
                val isPassword = comp.optBoolean("is_password", false)
                val textValue = inputValues[id] ?: ""
                DynamicTextField(
                    hint = hint,
                    value = textValue,
                    onValueChange = { inputValues[id] = it },
                    isPassword = isPassword
                )
            }
            "note_list" -> {
                val items = comp.optJSONArray("items")
                if (items != null && items.length() > 0) {
                    for (i in 0 until items.length()) {
                        val item = items.optJSONObject(i)
                        val content = item.optString("content", "")
                        val tag = item.optString("tag", "")
                        DynamicContainer {
                            DynamicText(text = "Note: " + content, style = "body")
                            DynamicText(text = "Tag: " + tag, style = "caption")
                        }
                    }
                } else {
                    DynamicText(text = "No notes saved.", style = "body")
                }
            }
            "hero_header" -> {
                val title = comp.optString("title")
                val subtitle = comp.optString("subtitle")
                HeroHeader(title = title, subtitle = subtitle)
            }
            "pin_pad" -> {
                val padId = comp.optString("id", "pin_input")
                val actionVerify = comp.optString("action_verify")
                val actionBiometric = comp.optString("action_biometric")
                val actionForgot = comp.optString("action_forgot")
                PinPad(
                    onPinComplete = { pin -> onAction(actionVerify, mapOf(padId to pin)) },
                    onBiometricClick = { onAction(actionBiometric, inputValues.toMap()) },
                    onForgotClick = { onAction(actionForgot, inputValues.toMap()) }
                )
            }
            // ── New Curator Components ────────────────────────────────────
            "curator_dashboard" -> {
                CuratorDashboard(
                    notes = notes,
                    onAddNote = { onAction("ACTION_ADD_NOTE", emptyMap()) },
                    onEditNote = { note ->
                        onAction(
                            "ACTION_EDIT_NOTE",
                            mapOf(
                                "note_id"      to note.id.toString(),
                                "note_title"   to note.title,
                                "note_content" to note.content,
                                "note_tag"     to note.tag
                            )
                        )
                    },
                    onSettings = { onAction("ACTION_SETTINGS", emptyMap()) }
                )
            }
            "curator_add_note" -> {
                val mode = comp.optString("mode", "add")
                val actionSave = comp.optString("action_save", if (mode == "edit") "ACTION_UPDATE_NOTE" else "ACTION_SAVE_NOTE")
                // Prefill from inputValues if editing
                val initialTitle   = inputValues["note_title"]   ?: ""
                val initialContent = inputValues["note_content"] ?: ""
                CuratorAddNote(
                    initialTitle   = initialTitle,
                    initialContent = initialContent,
                    mode           = mode,
                    actionSave     = actionSave,
                    onSave  = { title, content ->
                        val payload = inputValues.toMutableMap().apply {
                            put("title_input", title)
                            put("note_input", content)
                        }
                        onAction(actionSave, payload)
                    },
                    onDelete = {
                        val payload = mapOf("note_id" to (inputValues["note_id"] ?: ""))
                        onAction("ACTION_DELETE_NOTE", payload)
                    },
                    onBack = { onAction("ACTION_BACK", emptyMap()) }
                )
            }
            "curator_settings" -> {
                CuratorSettings(
                    themeMode        = themeMode,
                    biometricEnabled = isBiometricEnabled,
                    isAutoSaveEnabled = isAutoSaveEnabled,
                    defaultNoteType   = defaultNoteType,
                    language          = language,
                    fontSize          = fontSize,
                    onThemeChange    = { mode -> onAction("ACTION_THEME_${when(mode){1->"LIGHT";2->"DARK";else->"SYSTEM"}}", emptyMap()) },
                    onBiometricToggle = { onAction("ACTION_TOGGLE_BIOMETRIC", emptyMap()) },
                    onToggleAutoSave  = { onAction("ACTION_TOGGLE_AUTOSAVE", emptyMap()) },
                    onLanguageChange  = { onAction("ACTION_CHANGE_LANGUAGE", emptyMap()) },
                    onNoteTypeChange  = { onAction("ACTION_CHANGE_DEFAULT_NOTE_TYPE", emptyMap()) },
                    onFontSizeChange  = { size -> onAction("ACTION_CHANGE_FONT_SIZE", mapOf("size" to size.toString())) },
                    onChangePIN      = { onAction("ACTION_CHANGE_PIN", emptyMap()) },
                    onSignOut        = { onAction("ACTION_SIGN_OUT", emptyMap()) },
                    onBack           = { onAction("ACTION_BACK", emptyMap()) }
                )
            }
            else -> {
                AppLogger.d("Unknown component type: $type")
            }
        }
    }
}
