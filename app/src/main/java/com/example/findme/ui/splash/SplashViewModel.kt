package com.example.findme.ui.splash

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.flow.MutableSharedFlow
import kotlinx.coroutines.flow.SharedFlow
import kotlinx.coroutines.flow.asSharedFlow
import kotlinx.coroutines.launch

class SplashViewModel : ViewModel() {

    private val _events = MutableSharedFlow<SplashEvent>(extraBufferCapacity = 1)
    val events: SharedFlow<SplashEvent> = _events.asSharedFlow()

    fun onGetStartedClicked() {
        viewModelScope.launch {
            _events.emit(SplashEvent.NavigateToAuth)
        }
    }
}

sealed interface SplashEvent {
    data object NavigateToAuth : SplashEvent
}
