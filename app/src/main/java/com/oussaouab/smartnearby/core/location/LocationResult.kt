package com.oussaouab.smartnearby.core.location

import com.oussaouab.smartnearby.domain.model.UserLocation

sealed interface LocationResult {
    data class Success(val location: UserLocation) : LocationResult
    data object PermissionDenied : LocationResult
    data object GpsDisabled : LocationResult
    data object LocationUnavailable : LocationResult
    data class Error(val message: String) : LocationResult
}
