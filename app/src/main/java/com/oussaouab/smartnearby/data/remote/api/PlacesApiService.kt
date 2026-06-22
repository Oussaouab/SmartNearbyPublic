package com.oussaouab.smartnearby.data.remote.api

import com.oussaouab.smartnearby.data.remote.dto.PlacesNearbyResponseDto
import retrofit2.http.GET
import retrofit2.http.Query

interface PlacesApiService {

    @GET("maps/api/place/nearbysearch/json")
    suspend fun searchNearbyPlaces(
        @Query("location") location: String,
        @Query("radius") radius: Int,
        @Query("type") type: String?,
        @Query("keyword") keyword: String?,
        @Query("opennow") openNow: String?,
        @Query("key") apiKey: String
    ): PlacesNearbyResponseDto
}
