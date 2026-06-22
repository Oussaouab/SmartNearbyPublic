package com.oussaouab.smartnearby.data.repository

import com.oussaouab.smartnearby.data.local.dao.FavoriteDao
import com.oussaouab.smartnearby.data.local.entity.toDomain
import com.oussaouab.smartnearby.data.local.entity.toEntity
import com.oussaouab.smartnearby.domain.model.FavoriteService
import com.oussaouab.smartnearby.domain.repository.FavoriteRepository
import javax.inject.Inject
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map

class FavoriteRepositoryImpl @Inject constructor(
    private val favoriteDao: FavoriteDao
) : FavoriteRepository {

    override fun getFavorites(): Flow<List<FavoriteService>> {
        return favoriteDao.getFavorites().map { favorites ->
            favorites.map { it.toDomain() }
        }
    }

    override suspend fun addFavorite(favorite: FavoriteService) {
        favoriteDao.upsertFavorite(favorite.toEntity())
    }

    override suspend fun removeFavorite(id: String) {
        favoriteDao.deleteFavoriteById(id)
    }

    override fun isFavorite(id: String): Flow<Boolean> {
        return favoriteDao.isFavorite(id)
    }
}
