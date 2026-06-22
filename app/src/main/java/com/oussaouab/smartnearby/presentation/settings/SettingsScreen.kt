package com.oussaouab.smartnearby.presentation.settings

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.FilterChip
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Slider
import androidx.compose.material3.Switch
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import androidx.hilt.lifecycle.viewmodel.compose.hiltViewModel
import com.oussaouab.smartnearby.R
import com.oussaouab.smartnearby.ui.components.ErrorView
import com.oussaouab.smartnearby.ui.components.LoadingView
import com.oussaouab.smartnearby.ui.components.SectionTitle
import com.oussaouab.smartnearby.ui.theme.SmartSpacing
import kotlin.math.roundToInt

@Composable
fun SettingsScreen(
    onLogoutSuccess: () -> Unit,
    viewModel: SettingsViewModel = hiltViewModel()
) {
    val uiState by viewModel.uiState.collectAsState()

    LaunchedEffect(uiState.isLoggedOut) {
        if (uiState.isLoggedOut) {
            onLogoutSuccess()
        }
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(SmartSpacing.screen),
        verticalArrangement = Arrangement.spacedBy(SmartSpacing.medium)
    ) {
        SectionTitle(text = stringResource(R.string.settings_title))

        val errorMessage = uiState.errorMessage
        when {
            uiState.isLoading -> LoadingView(message = stringResource(R.string.loading_settings))
            errorMessage != null -> ErrorView(message = errorMessage)
            else -> SettingsContent(
                uiState = uiState,
                onLanguageChange = viewModel::setLanguage,
                onDarkThemeChange = viewModel::setDarkTheme,
                onRadiusChange = viewModel::setDefaultSearchRadius,
                onSignOut = viewModel::signOut
            )
        }
    }
}

@Composable
private fun SettingsContent(
    uiState: SettingsUiState,
    onLanguageChange: (String) -> Unit,
    onDarkThemeChange: (Boolean) -> Unit,
    onRadiusChange: (Int) -> Unit,
    onSignOut: () -> Unit
) {
    Card(modifier = Modifier.fillMaxWidth()) {
        Column(
            modifier = Modifier.padding(SmartSpacing.medium),
            verticalArrangement = Arrangement.spacedBy(4.dp)
        ) {
            Text(
                text = uiState.userName,
                style = MaterialTheme.typography.titleMedium
            )
            Text(text = uiState.userEmail.ifBlank { stringResource(R.string.no_email_available) })
        }
    }

    Card(modifier = Modifier.fillMaxWidth()) {
        Column(
            modifier = Modifier.padding(SmartSpacing.medium),
            verticalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            Text(
                text = stringResource(R.string.preferences),
                style = MaterialTheme.typography.titleMedium
            )
            Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                FilterChip(
                    selected = uiState.language == "fr",
                    onClick = { onLanguageChange("fr") },
                    label = { Text(text = stringResource(R.string.language_french)) }
                )
                FilterChip(
                    selected = uiState.language == "en",
                    onClick = { onLanguageChange("en") },
                    label = { Text(text = stringResource(R.string.language_english)) }
                )
            }
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                Text(text = stringResource(R.string.dark_theme_preference))
                Switch(
                    checked = uiState.isDarkTheme,
                    onCheckedChange = onDarkThemeChange
                )
            }
            Text(
                text = stringResource(
                    R.string.default_radius_km,
                    uiState.defaultSearchRadiusMeters / 1000
                )
            )
            Slider(
                value = uiState.defaultSearchRadiusMeters.toFloat(),
                onValueChange = { value -> onRadiusChange(value.roundToInt()) },
                valueRange = 1000f..20000f,
                steps = 18
            )
        }
    }

    Button(onClick = onSignOut) {
        Text(text = stringResource(R.string.sign_out))
    }
}
