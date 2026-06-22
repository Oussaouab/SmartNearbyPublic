package com.oussaouab.smartnearby.data.local.datastore

import android.content.Context
import androidx.datastore.core.handlers.ReplaceFileCorruptionHandler
import androidx.datastore.preferences.core.PreferenceDataStoreFactory
import androidx.datastore.preferences.core.booleanPreferencesKey
import androidx.datastore.preferences.core.edit
import androidx.datastore.preferences.core.emptyPreferences
import androidx.datastore.preferences.core.intPreferencesKey
import androidx.datastore.preferences.core.stringPreferencesKey
import androidx.datastore.preferences.preferencesDataStoreFile
import com.oussaouab.smartnearby.domain.model.UserPreferences
import dagger.hilt.android.qualifiers.ApplicationContext
import java.io.IOException
import javax.inject.Inject
import javax.inject.Singleton
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.catch
import kotlinx.coroutines.flow.map

@Singleton
class UserPreferencesDataStore @Inject constructor(
    @param:ApplicationContext private val context: Context
) {
    private val dataStore = PreferenceDataStoreFactory.create(
        corruptionHandler = ReplaceFileCorruptionHandler { emptyPreferences() },
        produceFile = { context.preferencesDataStoreFile(USER_PREFERENCES_NAME) }
    )

    val userPreferences: Flow<UserPreferences> = dataStore.data
        .catch { error ->
            if (error is IOException) {
                emit(emptyPreferences())
            } else {
                throw error
            }
        }
        .map { preferences ->
            UserPreferences(
                language = preferences[LANGUAGE] ?: DEFAULT_LANGUAGE,
                isDarkTheme = preferences[IS_DARK_THEME] ?: DEFAULT_DARK_THEME,
                defaultSearchRadiusMeters = preferences[DEFAULT_RADIUS]
                    ?: DEFAULT_RADIUS_METERS
            )
        }

    suspend fun setLanguage(language: String) {
        dataStore.edit { preferences ->
            preferences[LANGUAGE] = language
        }
    }

    suspend fun setDarkTheme(enabled: Boolean) {
        dataStore.edit { preferences ->
            preferences[IS_DARK_THEME] = enabled
        }
    }

    suspend fun setDefaultSearchRadius(radiusMeters: Int) {
        dataStore.edit { preferences ->
            preferences[DEFAULT_RADIUS] = radiusMeters
        }
    }

    private companion object {
        const val USER_PREFERENCES_NAME = "user_preferences"
        const val DEFAULT_LANGUAGE = "fr"
        const val DEFAULT_DARK_THEME = false
        const val DEFAULT_RADIUS_METERS = 5000

        val LANGUAGE = stringPreferencesKey("language")
        val IS_DARK_THEME = booleanPreferencesKey("is_dark_theme")
        val DEFAULT_RADIUS = intPreferencesKey("default_search_radius_meters")
    }
}
