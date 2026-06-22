package com.oussaouab.smartnearby.data.remote.mapper

import com.oussaouab.smartnearby.data.remote.dto.PlaceDto
import com.oussaouab.smartnearby.data.remote.dto.PlaceGeometryDto
import com.oussaouab.smartnearby.data.remote.dto.PlaceLocationDto
import com.oussaouab.smartnearby.data.remote.dto.PlaceOpeningHoursDto
import com.oussaouab.smartnearby.domain.model.ServiceCategory
import com.oussaouab.smartnearby.domain.model.UserLocation
import org.junit.Assert.assertEquals
import org.junit.Assert.assertNotNull
import org.junit.Assert.assertNull
import org.junit.Test

class PlaceDtoMapperTest {

    @Test
    fun toDomain_validPharmacyPlace_mapsExpectedFields() {
        val dto = PlaceDto(
            placeId = "place-1",
            name = "Central Pharmacy",
            vicinity = "Main street",
            geometry = PlaceGeometryDto(
                location = PlaceLocationDto(latitude = 33.574, longitude = -7.59)
            ),
            rating = 4.5,
            types = listOf("pharmacy", "health"),
            openingHours = PlaceOpeningHoursDto(openNow = true)
        )

        val place = dto.toDomain(UserLocation(latitude = 33.5731, longitude = -7.5898))

        assertNotNull(place)
        requireNotNull(place)
        assertEquals("place-1", place.id)
        assertEquals("Central Pharmacy", place.name)
        assertEquals(ServiceCategory.PHARMACY, place.category)
        assertEquals("Main street", place.address)
        assertEquals(4.5, place.rating ?: 0.0, 0.0)
        assertEquals(true, place.isOpen)
        assertNotNull(place.distanceInMeters)
    }

    @Test
    fun toDomain_missingLocation_returnsNull() {
        val dto = PlaceDto(
            placeId = "place-2",
            name = "Unknown place",
            vicinity = null,
            geometry = null,
            rating = null,
            types = listOf("store"),
            openingHours = null
        )

        val place = dto.toDomain(UserLocation(latitude = 33.5731, longitude = -7.5898))

        assertNull(place)
    }
}
