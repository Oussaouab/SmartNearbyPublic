package com.oussaouab.smartnearby.data.remote.dto

import com.google.gson.annotations.SerializedName

data class PlaceDto(
    @SerializedName("place_id")
    val placeId: String?,
    @SerializedName("name")
    val name: String?,
    @SerializedName("vicinity")
    val vicinity: String?,
    @SerializedName("geometry")
    val geometry: PlaceGeometryDto?,
    @SerializedName("rating")
    val rating: Double?,
    @SerializedName("types")
    val types: List<String>?,
    @SerializedName("opening_hours")
    val openingHours: PlaceOpeningHoursDto?
)
