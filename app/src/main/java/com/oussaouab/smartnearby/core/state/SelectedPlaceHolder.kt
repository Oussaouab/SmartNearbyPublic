package com.oussaouab.smartnearby.core.state

import com.oussaouab.smartnearby.domain.model.ServicePlace
import javax.inject.Inject
import javax.inject.Singleton
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow

@Singleton
class SelectedPlaceHolder @Inject constructor() {

    private val _selectedPlace = MutableStateFlow<ServicePlace?>(null)
    val selectedPlace: StateFlow<ServicePlace?> = _selectedPlace.asStateFlow()

    fun selectPlace(place: ServicePlace) {
        _selectedPlace.value = place
    }

    fun clear() {
        _selectedPlace.value = null
    }
}
