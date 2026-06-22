package com.oussaouab.smartnearby.presentation.favorites

import com.oussaouab.smartnearby.domain.model.FavoriteService

data class FavoritesUiState(
    val favorites: List<FavoriteService> = emptyList(),
    val isLoading: Boolean = true,
    val errorMessage: String? = null,
    val emptyMessage: String = "No favorite services yet."
)
