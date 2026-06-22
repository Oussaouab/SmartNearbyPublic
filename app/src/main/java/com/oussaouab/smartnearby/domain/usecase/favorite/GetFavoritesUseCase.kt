package com.oussaouab.smartnearby.domain.usecase.favorite

import com.oussaouab.smartnearby.domain.repository.FavoriteRepository
import javax.inject.Inject

class GetFavoritesUseCase @Inject constructor(
    private val favoriteRepository: FavoriteRepository
) {
    operator fun invoke() = favoriteRepository.getFavorites()
}
