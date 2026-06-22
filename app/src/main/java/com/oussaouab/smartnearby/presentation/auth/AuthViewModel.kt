package com.oussaouab.smartnearby.presentation.auth

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.oussaouab.smartnearby.domain.repository.AuthRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class AuthViewModel @Inject constructor(
    private val authRepository: AuthRepository
) : ViewModel() {

    private val _uiState = MutableStateFlow<AuthUiState>(AuthUiState.Initial)
    val uiState: StateFlow<AuthUiState> = _uiState.asStateFlow()

    fun checkCurrentUser() {
        _uiState.value = if (authRepository.isUserLoggedIn()) {
            AuthUiState.Authenticated
        } else {
            AuthUiState.Initial
        }
    }

    fun signInWithGoogleToken(idToken: String?) {
        if (idToken.isNullOrBlank()) {
            _uiState.value = AuthUiState.Error("Google sign-in failed. Missing token.")
            return
        }

        viewModelScope.launch {
            _uiState.value = AuthUiState.Loading
            val result = authRepository.signInWithGoogleToken(idToken)
            _uiState.value = result.fold(
                onSuccess = { AuthUiState.Authenticated },
                onFailure = { error ->
                    AuthUiState.Error(error.message ?: "Authentication failed.")
                }
            )
        }
    }

    fun signOut() {
        authRepository.signOut()
        _uiState.value = AuthUiState.Initial
    }
}
