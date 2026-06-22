package com.oussaouab.smartnearby.data.repository

import com.oussaouab.smartnearby.core.utils.ApiKeyProvider
import com.oussaouab.smartnearby.data.remote.api.PlacesApiService
import com.oussaouab.smartnearby.data.remote.dto.PlacesNearbyResponseDto
import com.oussaouab.smartnearby.data.remote.mapper.toDomain
import com.oussaouab.smartnearby.domain.model.SearchFilter
import com.oussaouab.smartnearby.domain.model.ServiceCategory
import com.oussaouab.smartnearby.domain.model.ServicePlace
import com.oussaouab.smartnearby.domain.model.UserLocation
import com.oussaouab.smartnearby.domain.repository.PlaceRepository
import java.io.IOException
import javax.inject.Inject
import retrofit2.HttpException

class PlaceRepositoryImpl @Inject constructor(
    private val placesApiService: PlacesApiService,
    private val apiKeyProvider: ApiKeyProvider
) : PlaceRepository {

    override suspend fun searchNearbyPlaces(
        location: UserLocation,
        filter: SearchFilter
    ): Result<List<ServicePlace>> {
        val apiKey = apiKeyProvider.getGooglePlacesApiKey().getOrElse { error ->
            return Result.failure(
                IllegalStateException(error.message ?: "Google Places API key is missing.")
            )
        }

        return try {
            val response = placesApiService.searchNearbyPlaces(
                location = "${location.latitude},${location.longitude}",
                radius = filter.maxDistanceMeters.coerceIn(MIN_RADIUS_METERS, MAX_RADIUS_METERS),
                type = filter.category.toPlacesType(),
                keyword = filter.query.trim().ifBlank { null },
                openNow = if (filter.openNow == true) "true" else null,
                apiKey = apiKey
            )

            when (response.status) {
                STATUS_OK -> {
                    val places = response.results.orEmpty()
                        .mapNotNull { placeDto -> placeDto.toDomain(location) }
                        .applyLocalFilters(filter)
                        .sortedBy { it.distanceInMeters ?: Int.MAX_VALUE }
                    Result.success(places)
                }

                STATUS_ZERO_RESULTS -> Result.success(emptyList())
                else -> Result.failure(IllegalStateException(response.toUserMessage()))
            }
        } catch (error: IOException) {
            Result.failure(IllegalStateException("Network unavailable. Check your connection."))
        } catch (error: HttpException) {
            Result.failure(IllegalStateException("Places service is unavailable right now."))
        } catch (error: Exception) {
            Result.failure(IllegalStateException(error.message ?: "Unable to search nearby places."))
        }
    }

    private fun List<ServicePlace>.applyLocalFilters(filter: SearchFilter): List<ServicePlace> {
        return filter { place ->
            val matchesDistance = place.distanceInMeters?.let {
                it <= filter.maxDistanceMeters
            } ?: true
            val matchesRating = filter.minRating?.let { minRating ->
                (place.rating ?: 0.0) >= minRating
            } ?: true
            val matchesOpenNow = filter.openNow?.let { openNow ->
                place.isOpen == openNow
            } ?: true

            matchesDistance && matchesRating && matchesOpenNow
        }
    }

    private fun ServiceCategory?.toPlacesType(): String? {
        return when (this) {
            ServiceCategory.HEALTH -> "doctor"
            ServiceCategory.PHARMACY -> "pharmacy"
            ServiceCategory.HOSPITAL -> "hospital"
            ServiceCategory.RESTAURANT -> "restaurant"
            ServiceCategory.TRANSPORT -> "transit_station"
            ServiceCategory.SHOPPING -> "shopping_mall"
            ServiceCategory.GAS_STATION -> "gas_station"
            ServiceCategory.BANK -> "bank"
            ServiceCategory.ATM -> "atm"
            ServiceCategory.OTHER,
            null -> null
        }
    }

    private fun PlacesNearbyResponseDto.toUserMessage(): String {
        return when (status) {
            STATUS_REQUEST_DENIED -> "Places request denied. Check API configuration."
            STATUS_OVER_QUERY_LIMIT -> "Places quota exceeded. Try again later."
            STATUS_INVALID_REQUEST -> "Invalid nearby search request."
            STATUS_UNKNOWN_ERROR -> "Places service error. Try again."
            else -> errorMessage ?: "Unable to search nearby places."
        }
    }

    private companion object {
        const val MIN_RADIUS_METERS = 1
        const val MAX_RADIUS_METERS = 50_000
        const val STATUS_OK = "OK"
        const val STATUS_ZERO_RESULTS = "ZERO_RESULTS"
        const val STATUS_REQUEST_DENIED = "REQUEST_DENIED"
        const val STATUS_OVER_QUERY_LIMIT = "OVER_QUERY_LIMIT"
        const val STATUS_INVALID_REQUEST = "INVALID_REQUEST"
        const val STATUS_UNKNOWN_ERROR = "UNKNOWN_ERROR"
    }
}
