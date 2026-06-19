package org.example.project.koinGlobalState

import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.update

class AppStore {
    private val _state = MutableStateFlow(AppState())
    val state: StateFlow<AppState> = _state

    fun update(newStateSetter: (AppState) -> AppState) {
        _state.update(newStateSetter)
    }
}

