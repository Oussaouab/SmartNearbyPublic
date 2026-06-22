package com.oussaouab.smartnearby.core.utils

import kotlin.math.atan2
import kotlin.math.cos
import kotlin.math.sin
import kotlin.math.sqrt

object DistanceUtils {

    fun calculateDistanceInMeters(
        startLat: Double,
        startLng: Double,
        endLat: Double,
        endLng: Double
    ): Double {
        val earthRadiusMeters = 6_371_000.0
        val startLatRadians = Math.toRadians(startLat)
        val endLatRadians = Math.toRadians(endLat)
        val latDiff = Math.toRadians(endLat - startLat)
        val lngDiff = Math.toRadians(endLng - startLng)

        val haversine = sin(latDiff / 2) * sin(latDiff / 2) +
            cos(startLatRadians) * cos(endLatRadians) *
            sin(lngDiff / 2) * sin(lngDiff / 2)
        val centralAngle = 2 * atan2(sqrt(haversine), sqrt(1 - haversine))

        return earthRadiusMeters * centralAngle
    }
}
