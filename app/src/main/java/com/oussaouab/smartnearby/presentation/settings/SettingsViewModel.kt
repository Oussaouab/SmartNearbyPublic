package com.oussaouab.smartnearby.presentation.settings

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.oussaouab.smartnearby.domain.repository.AuthRepository
import com.oussaouab.smartnearby.domain.usecase.settings.GetUserPreferencesUseCase
import com.oussaouab.smartnearby.domain.usecase.settings.SetDarkThemeUseCase
import com.oussaouab.smartnearby.domain.usecase.settings.SetDefaultSearchRadiusUseCase
import com.oussaouab.smartnearby.domain.usecase.settings.SetLanguageUseCase
import dagger.hilt.android.lifecycle.HiltViewModel
import javax.inject.Inject
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.catch
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

@HiltViewModel
class SettingsViewModel @Inject constructor(
    private val authRepository: AuthRepository,
    private val getUserPreferencesUseCase: GetUserPreferencesUseCase,
    private val setLanguageUseCase: SetLanguageUseCase,
    private val setDarkThemeUseCase: SetDarkThemeUseCase,
    private val setDefaultSearchRadiusUseCase: SetDefaultSearchRadiusUseCase
) : ViewModel() {

    private val _uiState = MutableStateFlow(SettingsUiState())
    val uiState: StateFlow<SettingsUiState> = _uiState.asStateFlow()

    init {
        loadUser()
        observePreferences()
    }

    fun setLanguage(language: String) {
        viewModelScope.launch {
            setLanguageUseCase(language)
        }
    }

    fun setDarkTheme(enabled: Boolean) {
        viewModelScope.launch {
            setDarkThemeUseCase(enabled)
        }
    }

    fun setDefaultSearchRadius(radiusMeters: Int) {
        viewModelScope.launch {
            setDefaultSearchRadiusUseCase(radiusMeters)
        }
    }

    fun signOut() {
        authRepository.signOut()
        _uiState.update { it.copy(isLoggedOut = true) }
    }

    private fun loadUser() {
        val user = authRepository.getCurrentUser()
        _uiState.update {
            it.copy(
                userName = user?.displayName ?: "Guest",
                userEmail = user?.email.orEmpty()
            )
        }
    }

    private fun observePreferences() {
        viewModelScope.launch {
            getUserPreferencesUseCase()
                .catch { error ->
                    _uiState.update {
                        it.copy(
                            isLoading = false,
                            errorMessage = error.message ?: "Unable to load settings."
                        )
                    }
                }
                .collect { preferences ->
                    _uiState.update {
                        it.copy(
                            language = preferences.language,
                            isDarkTheme = preferences.isDarkTheme,
                            defaultSearchRadiusMeters = preferences.defaultSearchRadiusMeters,
                            isLoading = false,
                            errorMessage = null
                        )
                    }
                }
        }
    }
}
