package com.oussaouab.smartnearby.presentation.splash

import androidx.lifecycle.ViewModel
import com.oussaouab.smartnearby.domain.repository.AuthRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import javax.inject.Inject

@HiltViewModel
class SplashViewModel @Inject constructor(
    private val authRepository: AuthRepository
) : ViewModel() {

    private val _uiState = MutableStateFlow<SplashUiState>(SplashUiState.Loading)
    val uiState: StateFlow<SplashUiState> = _uiState.asStateFlow()

    fun checkAuthenticationState() {
        _uiState.value = if (authRepository.isUserLoggedIn()) {
            SplashUiState.Authenticated
        } else {
            SplashUiState.Unauthenticated
        }
    }
}
