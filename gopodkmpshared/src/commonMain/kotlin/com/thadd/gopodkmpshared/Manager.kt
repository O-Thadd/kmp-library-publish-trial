package com.thadd.gopodkmpshared

import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

class Manager {
    val coroutineScope = CoroutineScope(Dispatchers.Main)
    val repo = LabRepo()
    private val _uiState = MutableStateFlow(UiState())
    val uiState: StateFlow<UiState> = _uiState.asStateFlow()

    fun fetch() {
        coroutineScope.launch {
            _uiState.value = _uiState.value.copy(isLoading = true)
            val newResponse = repo.fetch()
            val updatedResponses = _uiState.value.responses + newResponse
            _uiState.value = _uiState.value.copy(responses = updatedResponses, isLoading = false)
        }
    }
}

data class UiState(
    val isLoading: Boolean = false,
    val responses: List<String> = emptyList(),
) {
    companion object {
        val initial = UiState()
    }
}