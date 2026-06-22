package com.oussaouab.smartnearby.domain.usecase.favorite

import com.oussaouab.smartnearby.domain.repository.FavoriteRepository
import javax.inject.Inject

class RemoveFavoriteUseCase @Inject constructor(
    private val favoriteRepository: FavoriteRepository
) {
    suspend operator fun invoke(id: String) {
        favoriteRepository.removeFavorite(id)
    }
}
