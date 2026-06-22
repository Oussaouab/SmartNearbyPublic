package com.oussaouab.smartnearby.domain.usecase.settings

import com.oussaouab.smartnearby.domain.repository.SettingsRepository
import javax.inject.Inject

class GetUserPreferencesUseCase @Inject constructor(
    private val settingsRepository: SettingsRepository
) {
    operator fun invoke() = settingsRepository.getUserPreferences()
}
