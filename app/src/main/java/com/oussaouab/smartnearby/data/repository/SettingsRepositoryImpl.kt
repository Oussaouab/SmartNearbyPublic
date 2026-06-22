package com.oussaouab.smartnearby.data.repository

import com.oussaouab.smartnearby.data.local.datastore.UserPreferencesDataStore
import com.oussaouab.smartnearby.domain.model.UserPreferences
import com.oussaouab.smartnearby.domain.repository.SettingsRepository
import javax.inject.Inject
import kotlinx.coroutines.flow.Flow

class SettingsRepositoryImpl @Inject constructor(
    private val userPreferencesDataStore: UserPreferencesDataStore
) : SettingsRepository {

    override fun getUserPreferences(): Flow<UserPreferences> {
        return userPreferencesDataStore.userPreferences
    }

    override suspend fun setLanguage(language: String) {
        userPreferencesDataStore.setLanguage(language)
    }

    override suspend fun setDarkTheme(enabled: Boolean) {
        userPreferencesDataStore.setDarkTheme(enabled)
    }

    override suspend fun setDefaultSearchRadius(radiusMeters: Int) {
        userPreferencesDataStore.setDefaultSearchRadius(radiusMeters)
    }
}
