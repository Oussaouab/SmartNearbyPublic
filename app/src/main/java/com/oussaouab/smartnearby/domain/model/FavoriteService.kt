package com.oussaouab.smartnearby.domain.model

data class FavoriteService(
    val id: String,
    val name: String,
    val category: ServiceCategory,
    val address: String,
    val latitude: Double,
    val longitude: Double,
    val rating: Double?,
    val distanceInMeters: Int?,
    val addedAt: Long
)
