package com.oussaouab.smartnearby.presentation.details

import android.content.Intent
import android.net.Uri
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import androidx.hilt.lifecycle.viewmodel.compose.hiltViewModel
import com.oussaouab.smartnearby.R
import com.oussaouab.smartnearby.domain.model.ServiceCategory
import com.oussaouab.smartnearby.domain.model.ServicePlace
import com.oussaouab.smartnearby.ui.components.ErrorView
import com.oussaouab.smartnearby.ui.components.LoadingView
import com.oussaouab.smartnearby.ui.components.SectionTitle
import com.oussaouab.smartnearby.ui.theme.SmartSpacing

@Composable
fun ServiceDetailsScreen(
    onBack: () -> Unit,
    viewModel: ServiceDetailsViewModel = hiltViewModel()
) {
    val uiState by viewModel.uiState.collectAsState()
    val context = LocalContext.current
    val errorMessage = uiState.errorMessage
    val place = uiState.place

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(SmartSpacing.screen),
        verticalArrangement = Arrangement.spacedBy(SmartSpacing.medium)
    ) {
        SectionTitle(text = stringResource(R.string.service_details_title))

        when {
            uiState.isLoading -> LoadingView(message = stringResource(R.string.loading_service))
            errorMessage != null -> ErrorView(message = errorMessage)
            place != null -> ServiceDetailsContent(
                place = place,
                isFavorite = uiState.isFavorite,
                onToggleFavorite = viewModel::toggleFavorite,
                onOpenDirections = {
                    context.startActivity(place.toDirectionsIntent())
                }
            )
        }

        Button(onClick = onBack) {
            Text(text = stringResource(R.string.back))
        }
    }
}

@Composable
private fun ServiceDetailsContent(
    place: ServicePlace,
    isFavorite: Boolean,
    onToggleFavorite: () -> Unit,
    onOpenDirections: () -> Unit
) {
    Card(modifier = Modifier.fillMaxWidth()) {
        Column(
            modifier = Modifier.padding(SmartSpacing.medium),
            verticalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            Text(
                text = place.name,
                style = MaterialTheme.typography.titleLarge
            )
            DetailLine(label = stringResource(R.string.category_label), value = place.category.localizedLabel())
            DetailLine(
                label = stringResource(R.string.address_label),
                value = place.address.ifBlank { stringResource(R.string.address_unavailable) }
            )
            DetailLine(
                label = stringResource(R.string.distance_label),
                value = place.distanceInMeters?.let {
                    stringResource(R.string.distance_meters, it)
                } ?: stringResource(R.string.unavailable)
            )
            DetailLine(
                label = stringResource(R.string.rating_label),
                value = place.rating?.toString() ?: stringResource(R.string.unavailable)
            )
            DetailLine(label = stringResource(R.string.status_label), value = place.isOpen.toOpenText())
            Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                Button(onClick = onToggleFavorite) {
                    Text(
                        text = if (isFavorite) {
                            stringResource(R.string.remove_favorite)
                        } else {
                            stringResource(R.string.add_favorite)
                        }
                    )
                }
                Button(onClick = onOpenDirections) {
                    Text(text = stringResource(R.string.directions))
                }
            }
        }
    }
}

@Composable
private fun DetailLine(label: String, value: String) {
    Text(text = "$label: $value")
}

private fun ServicePlace.toDirectionsIntent(): Intent {
    val uri = Uri.parse(
        "https://www.google.com/maps/dir/?api=1&destination=$latitude,$longitude"
    )
    return Intent(Intent.ACTION_VIEW, uri)
}

@Composable
private fun ServiceCategory.localizedLabel(): String {
    return stringResource(
        when (this) {
            ServiceCategory.HEALTH -> R.string.category_health
            ServiceCategory.PHARMACY -> R.string.category_pharmacy
            ServiceCategory.HOSPITAL -> R.string.category_hospital
            ServiceCategory.RESTAURANT -> R.string.category_restaurant
            ServiceCategory.TRANSPORT -> R.string.category_transport
            ServiceCategory.SHOPPING -> R.string.category_shopping
            ServiceCategory.GAS_STATION -> R.string.category_gas_station
            ServiceCategory.BANK -> R.string.category_bank
            ServiceCategory.ATM -> R.string.category_atm
            ServiceCategory.OTHER -> R.string.category_other
        }
    )
}

@Composable
private fun Boolean?.toOpenText(): String {
    return when (this) {
        true -> stringResource(R.string.open_now)
        false -> stringResource(R.string.closed)
        null -> stringResource(R.string.unavailable)
    }
}
