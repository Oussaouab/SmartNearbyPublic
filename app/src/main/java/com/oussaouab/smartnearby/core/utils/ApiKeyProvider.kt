package com.oussaouab.smartnearby.core.utils

import android.content.Context
import android.content.pm.PackageManager
import dagger.hilt.android.qualifiers.ApplicationContext
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class ApiKeyProvider @Inject constructor(
    @param:ApplicationContext private val context: Context
) {

    fun getGooglePlacesApiKey(): Result<String> {
        return runCatching {
            val applicationInfo = context.packageManager.getApplicationInfo(
                context.packageName,
                PackageManager.GET_META_DATA
            )
            val apiKey = applicationInfo.metaData?.getString(GOOGLE_MAPS_API_KEY_META_DATA)

            check(!apiKey.isNullOrBlank()) {
                "Google Places API key is missing."
            }

            apiKey
        }
    }

    private companion object {
        const val GOOGLE_MAPS_API_KEY_META_DATA = "com.google.android.geo.API_KEY"
    }
}
