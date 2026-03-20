package com.dynamic.app

import android.os.Bundle
import androidx.activity.compose.setContent
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.fragment.app.FragmentActivity
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.biometric.BiometricPrompt
import androidx.core.content.ContextCompat
import com.dynamic.app.ui.DynamicEffect
import com.dynamic.app.ui.DynamicIntent
import com.dynamic.app.ui.DynamicScreen
import com.dynamic.app.ui.DynamicViewModel
import com.dynamic.design.theme.DynamicAppTheme
import dagger.hilt.android.AndroidEntryPoint

@AndroidEntryPoint
class MainActivity : FragmentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        
        window.setFlags(
            android.view.WindowManager.LayoutParams.FLAG_SECURE,
            android.view.WindowManager.LayoutParams.FLAG_SECURE
        )

        setContent {
            val viewModel: DynamicViewModel = hiltViewModel()
            val state by viewModel.state.collectAsState()
            
            val isDarkTheme = when (state.themeMode) {
                1 -> false
                2 -> true
                else -> androidx.compose.foundation.isSystemInDarkTheme()
            }

            DynamicAppTheme(darkTheme = isDarkTheme) {
                
                LaunchedEffect(Unit) {
                    viewModel.effect.collect { effect ->
                        when(effect) {
                            is DynamicEffect.ShowAuthPrompt -> {
                                showBiometricPrompt(
                                    onSuccess = {
                                        viewModel.processIntent(DynamicIntent.ActionTriggered("ACTION_AUTH_SUCCESS"))
                                    },
                                    onFallback = {
                                        viewModel.processIntent(DynamicIntent.InitFlow("pin_auth"))
                                    }
                                )
                            }
                        }
                    }
                }

                DynamicScreen(state = state, onAction = { action, payload ->
                    viewModel.processIntent(DynamicIntent.ActionTriggered(action, payload))
                })
            }
        }
    }

    private fun showBiometricPrompt(onSuccess: () -> Unit, onFallback: () -> Unit) {
        val executor = ContextCompat.getMainExecutor(this)
        val biometricPrompt = BiometricPrompt(this, executor,
            object : BiometricPrompt.AuthenticationCallback() {
                override fun onAuthenticationError(errorCode: Int, errString: CharSequence) {
                    super.onAuthenticationError(errorCode, errString)
                    // Fall back to PIN entry if cancelled or unavailable
                    onFallback()
                }

                override fun onAuthenticationSucceeded(result: BiometricPrompt.AuthenticationResult) {
                    super.onAuthenticationSucceeded(result)
                    onSuccess()
                }

                override fun onAuthenticationFailed() {
                    super.onAuthenticationFailed()
                    onFallback()
                }
            })

        val promptInfo = BiometricPrompt.PromptInfo.Builder()
            .setTitle("Secure Login")
            .setSubtitle("Confirm your identity to access secured notes.")
            .setNegativeButtonText("Use PIN instead")
            .build()

        biometricPrompt.authenticate(promptInfo)
    }
}
