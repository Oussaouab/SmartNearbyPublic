package com.oussaouab.smartnearby.domain.usecase.place

import com.oussaouab.smartnearby.domain.model.SearchFilter
import com.oussaouab.smartnearby.domain.model.UserLocation
import com.oussaouab.smartnearby.domain.repository.PlaceRepository
import javax.inject.Inject

class SearchNearbyPlacesUseCase @Inject constructor(
    private val placeRepository: PlaceRepository
) {

    suspend operator fun invoke(
        location: UserLocation,
        filter: SearchFilter
    ) = placeRepository.searchNearbyPlaces(
        location = location,
        filter = filter.copy(
            query = filter.query.trim(),
            maxDistanceMeters = filter.maxDistanceMeters.coerceIn(
                MIN_RADIUS_METERS,
                MAX_RADIUS_METERS
            )
        )
    )

    private companion object {
        const val MIN_RADIUS_METERS = 1
        const val MAX_RADIUS_METERS = 50_000
    }
}
