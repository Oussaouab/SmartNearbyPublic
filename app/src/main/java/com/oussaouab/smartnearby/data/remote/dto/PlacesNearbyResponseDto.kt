package com.oussaouab.smartnearby.data.remote.dto

import com.google.gson.annotations.SerializedName

data class PlacesNearbyResponseDto(
    @SerializedName("results")
    val results: List<PlaceDto>?,
    @SerializedName("status")
    val status: String?,
    @SerializedName("error_message")
    val errorMessage: String?
)
