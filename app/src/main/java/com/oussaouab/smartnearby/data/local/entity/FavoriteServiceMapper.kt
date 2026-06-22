package com.oussaouab.smartnearby.data.local.entity

import com.oussaouab.smartnearby.domain.model.FavoriteService
import com.oussaouab.smartnearby.domain.model.ServiceCategory

fun FavoriteServiceEntity.toDomain(): FavoriteService {
    return FavoriteService(
        id = id,
        name = name,
        category = runCatching { ServiceCategory.valueOf(category) }
            .getOrDefault(ServiceCategory.OTHER),
        address = address,
        latitude = latitude,
        longitude = longitude,
        rating = rating,
        distanceInMeters = distanceInMeters,
        addedAt = addedAt
    )
}

fun FavoriteService.toEntity(): FavoriteServiceEntity {
    return FavoriteServiceEntity(
        id = id,
        name = name,
        category = category.name,
        address = address,
        latitude = latitude,
        longitude = longitude,
        rating = rating,
        distanceInMeters = distanceInMeters,
        addedAt = addedAt
    )
}
