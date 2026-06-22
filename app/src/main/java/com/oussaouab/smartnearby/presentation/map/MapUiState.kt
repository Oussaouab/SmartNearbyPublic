package com.oussaouab.smartnearby.presentation.map

import com.oussaouab.smartnearby.domain.model.ServiceCategory
import com.oussaouab.smartnearby.domain.model.ServicePlace
import com.oussaouab.smartnearby.domain.model.UserLocation

data class MapUiState(
    val isLoadingLocation: Boolean = false,
    val isSearchingPlaces: Boolean = false,
    val userLocation: UserLocation? = null,
    val errorMessage: String? = null,
    val emptyMessage: String? = null,
    val isPermissionDenied: Boolean = false,
    val isGpsDisabled: Boolean = false,
    val nearbyPlaces: List<ServicePlace> = emptyList(),
    val selectedCategory: ServiceCategory? = null,
    val searchQuery: String = "",
    val maxDistanceMeters: Int = 5000,
    val minRating: Double? = null,
    val openNow: Boolean? = null,
    val shouldMoveCamera: Boolean = false
)
