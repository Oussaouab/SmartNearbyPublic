package com.oussaouab.smartnearby.domain.usecase.settings

import com.oussaouab.smartnearby.domain.repository.SettingsRepository
import javax.inject.Inject

class SetDarkThemeUseCase @Inject constructor(
    private val settingsRepository: SettingsRepository
) {
    suspend operator fun invoke(enabled: Boolean) {
        settingsRepository.setDarkTheme(enabled)
    }
}
