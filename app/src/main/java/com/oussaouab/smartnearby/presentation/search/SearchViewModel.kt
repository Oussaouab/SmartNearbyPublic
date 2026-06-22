package com.oussaouab.smartnearby.presentation.search

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.oussaouab.smartnearby.core.location.LocationClient
import com.oussaouab.smartnearby.core.location.LocationResult
import com.oussaouab.smartnearby.core.state.SelectedPlaceHolder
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
class SearchViewModel @Inject constructor(
    private val locationClient: LocationClient,
    private val searchNearbyPlacesUseCase: SearchNearbyPlacesUseCase,
    private val selectedPlaceHolder: SelectedPlaceHolder
) : ViewModel() {

    private val _uiState = MutableStateFlow(SearchUiState())
    val uiState: StateFlow<SearchUiState> = _uiState.asStateFlow()

    fun onQueryChanged(query: String) {
        _uiState.update { it.copy(query = query) }
    }

    fun onCategorySelected(category: ServiceCategory?) {
        _uiState.update { it.copy(selectedCategory = category) }
    }

    fun onOpenNowChanged(openNow: Boolean) {
        _uiState.update { it.copy(openNow = openNow) }
    }

    fun onMaxDistanceChanged(distanceMeters: Int) {
        _uiState.update { it.copy(maxDistanceMeters = distanceMeters) }
    }

    fun search() {
        viewModelScope.launch {
            _uiState.update {
                it.copy(
                    isLoading = true,
                    hasSearched = true,
                    errorMessage = null
                )
            }

            when (val locationResult = locationClient.getCurrentLocation()) {
                is LocationResult.Success -> searchFromLocation(locationResult.location)
                LocationResult.PermissionDenied -> showSearchError(
                    "Location permission is required to search nearby services."
                )
                LocationResult.GpsDisabled -> showSearchError("Enable GPS to search nearby services.")
                LocationResult.LocationUnavailable -> showSearchError("Current location is unavailable.")
                is LocationResult.Error -> showSearchError(locationResult.message)
            }
        }
    }

    fun selectPlace(place: ServicePlace) {
        selectedPlaceHolder.selectPlace(place)
    }

    private suspend fun searchFromLocation(location: UserLocation) {
        val currentState = _uiState.value
        val filter = SearchFilter(
            query = currentState.query,
            category = currentState.selectedCategory,
            maxDistanceMeters = currentState.maxDistanceMeters,
            minRating = currentState.minRating,
            openNow = if (currentState.openNow) true else null
        )

        searchNearbyPlacesUseCase(location, filter).fold(
            onSuccess = { places ->
                _uiState.update {
                    it.copy(
                        isLoading = false,
                        results = places,
                        errorMessage = null
                    )
                }
            },
            onFailure = { error ->
                showSearchError(error.message ?: "Unable to search nearby services.")
            }
        )
    }

    private fun showSearchError(message: String) {
        _uiState.update {
            it.copy(
                isLoading = false,
                errorMessage = message,
                results = emptyList()
            )
        }
    }
}
