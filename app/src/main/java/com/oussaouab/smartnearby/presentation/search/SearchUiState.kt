package com.oussaouab.smartnearby.presentation.search

import com.oussaouab.smartnearby.domain.model.ServiceCategory
import com.oussaouab.smartnearby.domain.model.ServicePlace

data class SearchUiState(
    val query: String = "",
    val selectedCategory: ServiceCategory? = null,
    val maxDistanceMeters: Int = 5000,
    val minRating: Double? = null,
    val openNow: Boolean = false,
    val results: List<ServicePlace> = emptyList(),
    val isLoading: Boolean = false,
    val hasSearched: Boolean = false,
    val errorMessage: String? = null
)
