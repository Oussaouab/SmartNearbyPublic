package com.oussaouab.smartnearby.di

import com.oussaouab.smartnearby.data.repository.FavoriteRepositoryImpl
import com.oussaouab.smartnearby.data.repository.PlaceRepositoryImpl
import com.oussaouab.smartnearby.data.repository.SettingsRepositoryImpl
import com.oussaouab.smartnearby.domain.repository.FavoriteRepository
import com.oussaouab.smartnearby.domain.repository.PlaceRepository
import com.oussaouab.smartnearby.domain.repository.SettingsRepository
import dagger.Binds
import dagger.Module
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
abstract class RepositoryModule {

    @Binds
    @Singleton
    abstract fun bindFavoriteRepository(
        implementation: FavoriteRepositoryImpl
    ): FavoriteRepository

    @Binds
    @Singleton
    abstract fun bindSettingsRepository(
        implementation: SettingsRepositoryImpl
    ): SettingsRepository
    @Binds
    @Singleton
    abstract fun bindPlaceRepository(
        implementation: PlaceRepositoryImpl
    ): PlaceRepository
}