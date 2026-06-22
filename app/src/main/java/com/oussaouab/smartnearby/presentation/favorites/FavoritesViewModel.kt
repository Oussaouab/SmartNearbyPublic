package com.oussaouab.smartnearby.presentation.favorites

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.oussaouab.smartnearby.core.state.SelectedPlaceHolder
import com.oussaouab.smartnearby.domain.model.FavoriteService
import com.oussaouab.smartnearby.domain.model.ServicePlace
import com.oussaouab.smartnearby.domain.usecase.favorite.GetFavoritesUseCase
import com.oussaouab.smartnearby.domain.usecase.favorite.RemoveFavoriteUseCase
import dagger.hilt.android.lifecycle.HiltViewModel
import javax.inject.Inject
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.catch
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

@HiltViewModel
class FavoritesViewModel @Inject constructor(
    private val getFavoritesUseCase: GetFavoritesUseCase,
    private val removeFavoriteUseCase: RemoveFavoriteUseCase,
    private val selectedPlaceHolder: SelectedPlaceHolder
) : ViewModel() {

    private val _uiState = MutableStateFlow(FavoritesUiState())
    val uiState: StateFlow<FavoritesUiState> = _uiState.asStateFlow()

    init {
        observeFavorites()
    }

    fun removeFavorite(id: String) {
        viewModelScope.launch {
            removeFavoriteUseCase(id)
        }
    }

    fun selectFavorite(favorite: FavoriteService) {
        selectedPlaceHolder.selectPlace(favorite.toServicePlace())
    }

    private fun observeFavorites() {
        viewModelScope.launch {
            getFavoritesUseCase()
                .catch { error ->
                    _uiState.update {
                        it.copy(
                            isLoading = false,
                            errorMessage = error.message ?: "Unable to load favorites."
                        )
                    }
                }
                .collect { favorites ->
                    _uiState.update {
                        it.copy(
                            favorites = favorites,
                            isLoading = false,
                            errorMessage = null
                        )
                    }
                }
        }
    }

    private fun FavoriteService.toServicePlace(): ServicePlace {
        return ServicePlace(
            id = id,
            name = name,
            category = category,
            address = address,
            latitude = latitude,
            longitude = longitude,
            rating = rating,
            distanceInMeters = distanceInMeters,
            isOpen = null
        )
    }
}
