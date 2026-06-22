package com.oussaouab.smartnearby.domain.repository

import com.oussaouab.smartnearby.domain.model.SearchFilter
import com.oussaouab.smartnearby.domain.model.ServicePlace
import com.oussaouab.smartnearby.domain.model.UserLocation

interface PlaceRepository {
    suspend fun searchNearbyPlaces(
        location: UserLocation,
        filter: SearchFilter
    ): Result<List<ServicePlace>>
}
