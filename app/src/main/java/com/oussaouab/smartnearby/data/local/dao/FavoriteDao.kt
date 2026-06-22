package com.oussaouab.smartnearby.data.local.dao

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import com.oussaouab.smartnearby.data.local.entity.FavoriteServiceEntity
import kotlinx.coroutines.flow.Flow

@Dao
interface FavoriteDao {

    @Query("SELECT * FROM favorite_services ORDER BY addedAt DESC")
    fun getFavorites(): Flow<List<FavoriteServiceEntity>>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun upsertFavorite(favorite: FavoriteServiceEntity)

    @Query("DELETE FROM favorite_services WHERE id = :id")
    suspend fun deleteFavoriteById(id: String)

    @Query("SELECT EXISTS(SELECT 1 FROM favorite_services WHERE id = :id)")
    fun isFavorite(id: String): Flow<Boolean>

    @Query("SELECT * FROM favorite_services WHERE id = :id LIMIT 1")
    fun getFavoriteById(id: String): Flow<FavoriteServiceEntity?>
}
