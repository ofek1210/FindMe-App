package com.example.findme.ui.auth

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.flow.MutableSharedFlow
import kotlinx.coroutines.flow.SharedFlow
import kotlinx.coroutines.flow.asSharedFlow
import kotlinx.coroutines.launch

class AuthViewModel : ViewModel() {

    private val _events = MutableSharedFlow<AuthEvent>(extraBufferCapacity = 1)
    val events: SharedFlow<AuthEvent> = _events.asSharedFlow()

    fun onLogInClicked() {
        viewModelScope.launch {
            _events.emit(AuthEvent.LogInSubmitted)
        }
    }

    fun onSignUpClicked() {
        viewModelScope.launch {
            _events.emit(AuthEvent.SignUpRequested)
        }
    }
}

sealed interface AuthEvent {
    data object LogInSubmitted : AuthEvent
    data object SignUpRequested : AuthEvent
}
