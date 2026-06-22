package com.oussaouab.smartnearby.presentation.details

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.oussaouab.smartnearby.core.state.SelectedPlaceHolder
import com.oussaouab.smartnearby.domain.model.FavoriteService
import com.oussaouab.smartnearby.domain.model.ServicePlace
import com.oussaouab.smartnearby.domain.usecase.favorite.AddFavoriteUseCase
import com.oussaouab.smartnearby.domain.usecase.favorite.IsFavoriteUseCase
import com.oussaouab.smartnearby.domain.usecase.favorite.RemoveFavoriteUseCase
import dagger.hilt.android.lifecycle.HiltViewModel
import javax.inject.Inject
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.collectLatest
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

@HiltViewModel
class ServiceDetailsViewModel @Inject constructor(
    private val selectedPlaceHolder: SelectedPlaceHolder,
    private val addFavoriteUseCase: AddFavoriteUseCase,
    private val removeFavoriteUseCase: RemoveFavoriteUseCase,
    private val isFavoriteUseCase: IsFavoriteUseCase
) : ViewModel() {

    private val _uiState = MutableStateFlow(ServiceDetailsUiState())
    val uiState: StateFlow<ServiceDetailsUiState> = _uiState.asStateFlow()

    init {
        observeSelectedPlace()
    }

    fun toggleFavorite() {
        val place = _uiState.value.place ?: return
        viewModelScope.launch {
            if (_uiState.value.isFavorite) {
                removeFavoriteUseCase(place.id)
            } else {
                addFavoriteUseCase(place.toFavoriteService())
            }
        }
    }

    private fun observeSelectedPlace() {
        viewModelScope.launch {
            selectedPlaceHolder.selectedPlace.collectLatest { place ->
                if (place == null) {
                    _uiState.value = ServiceDetailsUiState(
                        isLoading = false,
                        errorMessage = "No service selected."
                    )
                } else {
                    _uiState.update {
                        it.copy(
                            place = place,
                            isLoading = false,
                            errorMessage = null
                        )
                    }
                    observeFavoriteState(place.id)
                }
            }
        }
    }

    private suspend fun observeFavoriteState(placeId: String) {
        isFavoriteUseCase(placeId).collectLatest { isFavorite ->
            _uiState.update { it.copy(isFavorite = isFavorite) }
        }
    }

    private fun ServicePlace.toFavoriteService(): FavoriteService {
        return FavoriteService(
            id = id,
            name = name,
            category = category,
            address = address,
            latitude = latitude,
            longitude = longitude,
            rating = rating,
            distanceInMeters = distanceInMeters,
            addedAt = System.currentTimeMillis()
        )
    }
}
