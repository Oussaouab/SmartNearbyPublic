package com.oussaouab.smartnearby.domain.usecase.settings

import com.oussaouab.smartnearby.domain.repository.SettingsRepository
import javax.inject.Inject

class SetDefaultSearchRadiusUseCase @Inject constructor(
    private val settingsRepository: SettingsRepository
) {
    suspend operator fun invoke(radiusMeters: Int) {
        settingsRepository.setDefaultSearchRadius(radiusMeters)
    }
}
