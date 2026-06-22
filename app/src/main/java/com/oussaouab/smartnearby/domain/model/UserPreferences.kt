package com.oussaouab.smartnearby.domain.model

data class UserPreferences(
    val language: String,
    val isDarkTheme: Boolean,
    val defaultSearchRadiusMeters: Int
)
