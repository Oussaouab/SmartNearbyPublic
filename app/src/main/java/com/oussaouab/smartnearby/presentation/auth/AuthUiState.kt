package com.oussaouab.smartnearby.presentation.auth

sealed interface AuthUiState {
    data object Initial : AuthUiState
    data object Loading : AuthUiState
    data object Authenticated : AuthUiState
    data class Error(val message: String) : AuthUiState
}
