package com.oussaouab.smartnearby.presentation.details

import com.oussaouab.smartnearby.domain.model.ServicePlace

data class ServiceDetailsUiState(
    val place: ServicePlace? = null,
    val isFavorite: Boolean = false,
    val isLoading: Boolean = true,
    val errorMessage: String? = null
)
