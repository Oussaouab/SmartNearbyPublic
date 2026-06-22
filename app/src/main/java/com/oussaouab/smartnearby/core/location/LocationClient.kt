package com.oussaouab.smartnearby.core.location

interface LocationClient {
    fun isLocationEnabled(): Boolean
    suspend fun getLastKnownLocation(): LocationResult
    suspend fun getCurrentLocation(): LocationResult
}
