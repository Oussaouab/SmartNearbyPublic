package com.oussaouab.smartnearby.presentation.map

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.oussaouab.smartnearby.core.location.LocationClient
import com.oussaouab.smartnearby.core.location.LocationResult
import com.oussaouab.smartnearby.domain.model.SearchFilter
import com.oussaouab.smartnearby.domain.model.ServiceCategory
import com.oussaouab.smartnearby.domain.model.ServicePlace
import com.oussaouab.smartnearby.domain.model.UserLocation
import com.oussaouab.smartnearby.domain.usecase.place.SearchNearbyPlacesUseCase
import dagger.hilt.android.lifecycle.HiltViewModel
import javax.inject.Inject
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

@HiltViewModel
class MapViewModel @Inject constructor(
    private val locationClient: LocationClient,
    private val searchNearbyPlacesUseCase: SearchNearbyPlacesUseCase
) : ViewModel() {

    private val _uiState = MutableStateFlow(MapUiState())
    val uiState: StateFlow<MapUiState> = _uiState.asStateFlow()

    fun loadUserLocation() {
        viewModelScope.launch {
            _uiState.update {
                it.copy(
                    isLoadingLocation = true,
                    errorMessage = null,
                    emptyMessage = null,
                    isPermissionDenied = false,
                    isGpsDisabled = false
                )
            }

            handleLocationResult(locationClient.getCurrentLocation())
        }
    }

    fun onPermissionDenied() {
        _uiState.update {
            it.copy(
                isLoadingLocation = false,
                isPermissionDenied = true,
                isGpsDisabled = false,
                errorMessage = "Location permission is required to center the map."
            )
        }
    }

    fun recenterMap() {
        _uiState.update { it.copy(shouldMoveCamera = true) }
        loadUserLocation()
    }

    fun onCameraMoved() {
        _uiState.update { it.copy(shouldMoveCamera = false) }
    }

    fun onCategorySelected(category: ServiceCategory?) {
        _uiState.update { it.copy(selectedCategory = category) }
    }

    fun onOpenNowChanged(enabled: Boolean) {
        _uiState.update { it.copy(openNow = if (enabled) true else null) }
    }

    fun searchNearbyPlaces() {
        val currentState = _uiState.value
        val location = currentState.userLocation
        if (location == null) {
            _uiState.update {
                it.copy(errorMessage = "Current location is required before searching nearby places.")
            }
            return
        }

        viewModelScope.launch {
            _uiState.update {
                it.copy(
                    isSearchingPlaces = true,
                    errorMessage = null,
                    emptyMessage = null
                )
            }

            val filter = SearchFilter(
                query = currentState.searchQuery,
                category = currentState.selectedCategory,
                maxDistanceMeters = currentState.maxDistanceMeters,
                minRating = currentState.minRating,
                openNow = currentState.openNow
            )
            val result = searchNearbyPlacesUseCase(location, filter)

            _uiState.update { state ->
                result.fold(
                    onSuccess = { places ->
                        if (places.isEmpty()) {
                            state.copy(
                                isSearchingPlaces = false,
                                nearbyPlaces = demoPlacesAround(location),
                                emptyMessage = "No nearby services found for these filters.",
                                errorMessage = null
                            )
                        } else {
                            state.copy(
                                isSearchingPlaces = false,
                                nearbyPlaces = places,
                                emptyMessage = null,
                                errorMessage = null
                            )
                        }
                    },
                    onFailure = { error ->
                        state.copy(
                            isSearchingPlaces = false,
                            errorMessage = error.message ?: "Unable to search nearby places.",
                            emptyMessage = null
                        )
                    }
                )
            }
        }
    }

    private fun handleLocationResult(result: LocationResult) {
        when (result) {
            is LocationResult.Success -> {
                _uiState.update {
                    it.copy(
                        isLoadingLocation = false,
                        userLocation = result.location,
                        nearbyPlaces = demoPlacesAround(result.location),
                        errorMessage = null,
                        emptyMessage = null,
                        isPermissionDenied = false,
                        isGpsDisabled = false,
                        shouldMoveCamera = true
                    )
                }
            }

            LocationResult.PermissionDenied -> onPermissionDenied()
            LocationResult.GpsDisabled -> {
                _uiState.update {
                    it.copy(
                        isLoadingLocation = false,
                        isGpsDisabled = true,
                        isPermissionDenied = false,
                        errorMessage = "Enable GPS to get your current location."
                    )
                }
            }

            LocationResult.LocationUnavailable -> {
                _uiState.update {
                    it.copy(
                        isLoadingLocation = false,
                        errorMessage = "Current location is unavailable."
                    )
                }
            }

            is LocationResult.Error -> {
                _uiState.update {
                    it.copy(
                        isLoadingLocation = false,
                        errorMessage = result.message
                    )
                }
            }
        }
    }

    private fun demoPlacesAround(location: UserLocation): List<ServicePlace> {
        return listOf(
            ServicePlace(
                id = "demo-pharmacy",
                name = "Demo Pharmacy",
                category = ServiceCategory.PHARMACY,
                address = "Near your current area",
                latitude = location.latitude + 0.002,
                longitude = location.longitude + 0.002,
                rating = 4.4,
                distanceInMeters = null,
                isOpen = true
            ),
            ServicePlace(
                id = "demo-bank",
                name = "Demo ATM",
                category = ServiceCategory.ATM,
                address = "Near your current area",
                latitude = location.latitude - 0.002,
                longitude = location.longitude - 0.001,
                rating = null,
                distanceInMeters = null,
                isOpen = null
            )
        )
    }
}
