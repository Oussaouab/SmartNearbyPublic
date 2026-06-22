package com.oussaouab.smartnearby.core.utils

import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Test

class DistanceUtilsTest {

    @Test
    fun calculateDistanceInMeters_sameCoordinates_returnsZero() {
        val distance = DistanceUtils.calculateDistanceInMeters(
            startLat = 33.5731,
            startLng = -7.5898,
            endLat = 33.5731,
            endLng = -7.5898
        )

        assertEquals(0.0, distance, 0.01)
    }

    @Test
    fun calculateDistanceInMeters_knownNearbyCoordinates_returnsReasonableDistance() {
        val distance = DistanceUtils.calculateDistanceInMeters(
            startLat = 33.5731,
            startLng = -7.5898,
            endLat = 33.5739,
            endLng = -7.5906
        )

        assertTrue(distance in 100.0..130.0)
    }
}
