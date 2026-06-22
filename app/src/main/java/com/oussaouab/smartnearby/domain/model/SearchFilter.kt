package com.oussaouab.smartnearby.domain.model

data class SearchFilter(
    val query: String,
    val category: ServiceCategory?,
    val maxDistanceMeters: Int,
    val minRating: Double?,
    val openNow: Boolean?
)
