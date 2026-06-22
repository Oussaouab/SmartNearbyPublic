package com.oussaouab.smartnearby.domain.model

data class UserProfile(
    val id: String,
    val displayName: String,
    val email: String,
    val photoUrl: String?
)
