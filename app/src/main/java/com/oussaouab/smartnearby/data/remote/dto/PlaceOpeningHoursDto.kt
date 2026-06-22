package com.oussaouab.smartnearby.data.remote.dto

import com.google.gson.annotations.SerializedName

data class PlaceOpeningHoursDto(
    @SerializedName("open_now")
    val openNow: Boolean?
)
