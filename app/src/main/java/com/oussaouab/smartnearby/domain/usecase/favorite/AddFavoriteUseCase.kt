package com.oussaouab.smartnearby.domain.usecase.favorite

import com.oussaouab.smartnearby.domain.model.FavoriteService
import com.oussaouab.smartnearby.domain.repository.FavoriteRepository
import javax.inject.Inject

class AddFavoriteUseCase @Inject constructor(
    private val favoriteRepository: FavoriteRepository
) {
    suspend operator fun invoke(favorite: FavoriteService) {
        favoriteRepository.addFavorite(favorite)
    }
}
