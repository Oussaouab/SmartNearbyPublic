package com.oussaouab.smartnearby.data.remote.mapper

import com.oussaouab.smartnearby.core.utils.DistanceUtils
import com.oussaouab.smartnearby.data.remote.dto.PlaceDto
import com.oussaouab.smartnearby.domain.model.ServiceCategory
import com.oussaouab.smartnearby.domain.model.ServicePlace
import com.oussaouab.smartnearby.domain.model.UserLocation
import kotlin.math.roundToInt

fun PlaceDto.toDomain(userLocation: UserLocation): ServicePlace? {
    val id = placeId ?: return null
    val placeName = name ?: return null
    val placeLocation = geometry?.location ?: return null
    val latitude = placeLocation.latitude ?: return null
    val longitude = placeLocation.longitude ?: return null
    val distance = DistanceUtils.calculateDistanceInMeters(
        startLat = userLocation.latitude,
        startLng = userLocation.longitude,
        endLat = latitude,
        endLng = longitude
    ).roundToInt()

    return ServicePlace(
        id = id,
        name = placeName,
        category = types.toServiceCategory(),
        address = vicinity.orEmpty(),
        latitude = latitude,
        longitude = longitude,
        rating = rating,
        distanceInMeters = distance,
        isOpen = openingHours?.openNow
    )
}

private fun List<String>?.toServiceCategory(): ServiceCategory {
    val placeTypes = this.orEmpty()

    return when {
        "pharmacy" in placeTypes -> ServiceCategory.PHARMACY
        "hospital" in placeTypes -> ServiceCategory.HOSPITAL
        "doctor" in placeTypes || "health" in placeTypes -> ServiceCategory.HEALTH
        "restaurant" in placeTypes || "cafe" in placeTypes || "food" in placeTypes -> {
            ServiceCategory.RESTAURANT
        }
        "bus_station" in placeTypes ||
            "train_station" in placeTypes ||
            "transit_station" in placeTypes -> ServiceCategory.TRANSPORT
        "store" in placeTypes ||
            "shopping_mall" in placeTypes ||
            "supermarket" in placeTypes -> ServiceCategory.SHOPPING
        "gas_station" in placeTypes -> ServiceCategory.GAS_STATION
        "bank" in placeTypes -> ServiceCategory.BANK
        "atm" in placeTypes -> ServiceCategory.ATM
        else -> ServiceCategory.OTHER
    }
}
