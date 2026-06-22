package com.oussaouab.smartnearby.presentation.favorites

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import androidx.hilt.lifecycle.viewmodel.compose.hiltViewModel
import com.oussaouab.smartnearby.R
import com.oussaouab.smartnearby.domain.model.FavoriteService
import com.oussaouab.smartnearby.domain.model.ServiceCategory
import com.oussaouab.smartnearby.ui.components.EmptyState
import com.oussaouab.smartnearby.ui.components.ErrorView
import com.oussaouab.smartnearby.ui.components.LoadingView
import com.oussaouab.smartnearby.ui.components.SectionTitle
import com.oussaouab.smartnearby.ui.theme.SmartSpacing

@Composable
fun FavoritesScreen(
    onOpenDetails: () -> Unit,
    viewModel: FavoritesViewModel = hiltViewModel()
) {
    val uiState by viewModel.uiState.collectAsState()

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(SmartSpacing.screen),
        verticalArrangement = Arrangement.spacedBy(SmartSpacing.medium)
    ) {
        SectionTitle(text = stringResource(R.string.favorites_title))

        val errorMessage = uiState.errorMessage
        when {
            uiState.isLoading -> LoadingView(message = stringResource(R.string.loading_favorites))
            errorMessage != null -> ErrorView(message = errorMessage)
            uiState.favorites.isEmpty() -> EmptyState(message = stringResource(R.string.favorites_empty))
            else -> LazyColumn(
                verticalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                items(uiState.favorites, key = { it.id }) { favorite ->
                    FavoriteItem(
                        favorite = favorite,
                        onOpenDetails = {
                            viewModel.selectFavorite(favorite)
                            onOpenDetails()
                        },
                        onRemove = { viewModel.removeFavorite(favorite.id) }
                    )
                }
            }
        }
    }
}

@Composable
private fun FavoriteItem(
    favorite: FavoriteService,
    onOpenDetails: () -> Unit,
    onRemove: () -> Unit
) {
    Card(modifier = Modifier.fillMaxWidth()) {
        Column(
            modifier = Modifier.padding(SmartSpacing.medium),
            verticalArrangement = Arrangement.spacedBy(4.dp)
        ) {
            Text(
                text = favorite.name,
                style = MaterialTheme.typography.titleMedium
            )
            Text(text = favorite.category.localizedLabel())
            Text(text = favorite.address.ifBlank { stringResource(R.string.address_unavailable) })
            Text(
                text = favorite.distanceInMeters?.let {
                    stringResource(R.string.distance_meters_away, it)
                } ?: stringResource(R.string.distance_unavailable)
            )
            Text(
                text = favorite.rating?.let {
                    stringResource(R.string.rating_value, it)
                } ?: stringResource(R.string.rating_unavailable)
            )
            Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                Button(onClick = onOpenDetails) {
                    Text(text = stringResource(R.string.details))
                }
                Button(onClick = onRemove) {
                    Text(text = stringResource(R.string.remove))
                }
            }
        }
    }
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
