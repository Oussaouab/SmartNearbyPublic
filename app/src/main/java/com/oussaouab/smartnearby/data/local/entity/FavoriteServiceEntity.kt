package com.oussaouab.smartnearby.data.local.entity

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "favorite_services")
data class FavoriteServiceEntity(
    @PrimaryKey val id: String,
    val name: String,
    val category: String,
    val address: String,
    val latitude: Double,
    val longitude: Double,
    val rating: Double?,
    val distanceInMeters: Int?,
    val addedAt: Long
)
