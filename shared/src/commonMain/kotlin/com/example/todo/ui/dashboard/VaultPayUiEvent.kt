package com.example.todo.ui.dashboard

sealed interface VaultPayUiEvent {
    data class ShowToast(val message: String) : VaultPayUiEvent
    data object NavigateToScanner : VaultPayUiEvent
}