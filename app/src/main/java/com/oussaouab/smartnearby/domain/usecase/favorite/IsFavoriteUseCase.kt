package com.oussaouab.smartnearby.domain.usecase.favorite

import com.oussaouab.smartnearby.domain.repository.FavoriteRepository
import javax.inject.Inject

class IsFavoriteUseCase @Inject constructor(
    private val favoriteRepository: FavoriteRepository
) {
    operator fun invoke(id: String) = favoriteRepository.isFavorite(id)
}
