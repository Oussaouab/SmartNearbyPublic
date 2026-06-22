package com.oussaouab.smartnearby.domain.repository

import com.oussaouab.smartnearby.domain.model.FavoriteService
import kotlinx.coroutines.flow.Flow

interface FavoriteRepository {
    fun getFavorites(): Flow<List<FavoriteService>>
    suspend fun addFavorite(favorite: FavoriteService)
    suspend fun removeFavorite(id: String)
    fun isFavorite(id: String): Flow<Boolean>
}
