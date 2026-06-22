package com.oussaouab.smartnearby.di

import android.content.Context
import androidx.room.Room
import com.oussaouab.smartnearby.data.local.dao.FavoriteDao
import com.oussaouab.smartnearby.data.local.database.SmartNearbyDatabase
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.android.qualifiers.ApplicationContext
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
object DatabaseModule {

    @Provides
    @Singleton
    fun provideSmartNearbyDatabase(
        @ApplicationContext context: Context
    ): SmartNearbyDatabase {
        return Room.databaseBuilder(
            context,
            SmartNearbyDatabase::class.java,
            "smartnearby.db"
        ).build()
    }

    @Provides
    fun provideFavoriteDao(database: SmartNearbyDatabase): FavoriteDao {
        return database.favoriteDao()
    }
}
