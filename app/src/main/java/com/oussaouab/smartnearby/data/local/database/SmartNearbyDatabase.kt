package com.oussaouab.smartnearby.data.local.database

import androidx.room.Database
import androidx.room.RoomDatabase
import com.oussaouab.smartnearby.data.local.dao.FavoriteDao
import com.oussaouab.smartnearby.data.local.entity.FavoriteServiceEntity

@Database(
    entities = [FavoriteServiceEntity::class],
    version = 1,
    exportSchema = false
)
abstract class SmartNearbyDatabase : RoomDatabase() {
    abstract fun favoriteDao(): FavoriteDao
}
