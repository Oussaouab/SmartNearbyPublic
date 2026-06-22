package com.oussaouab.smartnearby.presentation.settings

data class SettingsUiState(
    val userName: String = "Guest",
    val userEmail: String = "",
    val language: String = "fr",
    val isDarkTheme: Boolean = false,
    val defaultSearchRadiusMeters: Int = 5000,
    val isLoading: Boolean = true,
    val errorMessage: String? = null,
    val isLoggedOut: Boolean = false
)
