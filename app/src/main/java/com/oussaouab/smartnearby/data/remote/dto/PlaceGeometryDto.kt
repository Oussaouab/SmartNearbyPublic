package com.oussaouab.smartnearby.data.remote.dto

import com.google.gson.annotations.SerializedName

data class PlaceGeometryDto(
    @SerializedName("location")
    val location: PlaceLocationDto?
)
