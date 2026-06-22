package com.oussaouab.smartnearby.data.remote.dto

import com.google.gson.annotations.SerializedName

data class PlaceLocationDto(
    @SerializedName("lat")
    val latitude: Double?,
    @SerializedName("lng")
    val longitude: Double?
)
