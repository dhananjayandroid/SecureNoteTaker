package com.dynamic.app.ui

import androidx.compose.runtime.*
import com.dynamic.design.components.*
import com.dynamic.logging.AppLogger
import org.json.JSONObject

@Composable
fun DynamicScreen(
    state: DynamicState,
    onAction: (String, Map<String, String>) -> Unit
) {
    val inputValues = remember(state.jsonContent) {
        val map = mutableStateMapOf<String, String>()
        if (state.editPayload != null) {
            map.putAll(state.editPayload)
        }
        map
    }

    if (state.isLoading) {
        DynamicLoader()
        return
    }

    if (state.error != null) {
        DynamicError(state.error)
        return
    }

    // Provision global font size for all child components
    CompositionLocalProvider(LocalFontSize provides state.fontSize) {
        state.jsonContent?.let { json ->
            var componentsToRender: org.json.JSONArray? = null
            var hasError = false

            try {
                val jsonObject = JSONObject(json)
                componentsToRender = jsonObject.optJSONArray("components")
            } catch (e: Exception) {
                AppLogger.e("Failed to parse JSON", e)
                hasError = true
            }

            if (hasError) {
                DynamicError("Invalid Dynamic Screen Format")
            } else {
                DynamicContainer {
                    componentsToRender?.let { components ->
                        for (i in 0 until components.length()) {
                            val comp = components.optJSONObject(i)
                            if (comp != null) {
                                ComponentRegistry.Render(
                                    comp              = comp,
                                    inputValues       = inputValues,
                                    onAction          = onAction,
                                    themeMode         = state.themeMode,
                                    isBiometricEnabled = state.isBiometricEnabled,
                                    isAutoSaveEnabled  = state.isAutoSaveEnabled,
                                    defaultNoteType    = state.defaultNoteType,
                                    language           = state.language,
                                    fontSize           = state.fontSize,
                                    notes             = state.notes
                                )
                            }
                        }
                    }
                }
            }
        }
    }
}
