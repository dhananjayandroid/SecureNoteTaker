package com.dynamic.auth

import androidx.lifecycle.ViewModel
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import javax.inject.Inject

@HiltViewModel
class AuthViewModel @Inject constructor() : ViewModel() {
    private val _authState = MutableStateFlow(false)
    val authState = _authState.asStateFlow()

    fun login(user: String, pass: String) {
        // Authenticate logic
        _authState.value = true
    }
}
