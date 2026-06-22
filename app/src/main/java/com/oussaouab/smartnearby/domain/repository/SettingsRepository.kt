package com.oussaouab.smartnearby.domain.repository

import com.oussaouab.smartnearby.domain.model.UserPreferences
import kotlinx.coroutines.flow.Flow

interface SettingsRepository {
    fun getUserPreferences(): Flow<UserPreferences>
    suspend fun setLanguage(language: String)
    suspend fun setDarkTheme(enabled: Boolean)
    suspend fun setDefaultSearchRadius(radiusMeters: Int)
}
