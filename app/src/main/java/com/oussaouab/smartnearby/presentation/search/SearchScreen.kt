package com.oussaouab.smartnearby.presentation.search

import androidx.compose.foundation.horizontalScroll
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.rememberScrollState
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.FilterChip
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Slider
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import androidx.hilt.lifecycle.viewmodel.compose.hiltViewModel
import com.oussaouab.smartnearby.R
import com.oussaouab.smartnearby.domain.model.ServiceCategory
import com.oussaouab.smartnearby.domain.model.ServicePlace
import com.oussaouab.smartnearby.ui.components.EmptyState
import com.oussaouab.smartnearby.ui.components.ErrorView
import com.oussaouab.smartnearby.ui.components.LoadingView
import com.oussaouab.smartnearby.ui.components.SectionTitle
import com.oussaouab.smartnearby.ui.components.SmartButton
import com.oussaouab.smartnearby.ui.components.SmartTextField
import com.oussaouab.smartnearby.ui.theme.SmartSpacing
import kotlin.math.roundToInt

@Composable
fun SearchScreen(
    onOpenDetails: () -> Unit,
    viewModel: SearchViewModel = hiltViewModel()
) {
    val uiState by viewModel.uiState.collectAsState()

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(SmartSpacing.screen),
        verticalArrangement = Arrangement.spacedBy(SmartSpacing.medium)
    ) {
        SectionTitle(text = stringResource(R.string.search_title))
        SmartTextField(
            value = uiState.query,
            onValueChange = viewModel::onQueryChanged,
            label = stringResource(R.string.search_field_label)
        )
        CategoryFilters(
            selectedCategory = uiState.selectedCategory,
            onCategorySelected = viewModel::onCategorySelected
        )
        FilterChip(
            selected = uiState.openNow,
            onClick = { viewModel.onOpenNowChanged(!uiState.openNow) },
            label = { Text(text = stringResource(R.string.open_now)) }
        )
        Text(text = stringResource(R.string.max_distance_km, uiState.maxDistanceMeters / 1000))
        Slider(
            value = uiState.maxDistanceMeters.toFloat(),
            onValueChange = { value ->
                viewModel.onMaxDistanceChanged(value.roundToInt())
            },
            valueRange = 1000f..20000f,
            steps = 18
        )
        SmartButton(
            text = stringResource(R.string.search_nearby),
            onClick = viewModel::search,
            enabled = !uiState.isLoading
        )

        val errorMessage = uiState.errorMessage
        when {
            uiState.isLoading -> LoadingView(message = stringResource(R.string.loading_search))
            errorMessage != null -> ErrorView(
                message = errorMessage,
                actionText = stringResource(R.string.retry),
                onActionClick = viewModel::search
            )
            uiState.results.isEmpty() -> EmptyState(
                message = if (uiState.hasSearched) { stringResource(R.string.search_empty_results) } else { stringResource(R.string.search_empty_initial) }
            )
            else -> SearchResults(
                results = uiState.results,
                onResultClick = { place ->
                    viewModel.selectPlace(place)
                    onOpenDetails()
                }
            )
        }
    }
}

@Composable
private fun CategoryFilters(
    selectedCategory: ServiceCategory?,
    onCategorySelected: (ServiceCategory?) -> Unit
) {
    Row(
        modifier = Modifier.horizontalScroll(rememberScrollState()),
        horizontalArrangement = Arrangement.spacedBy(8.dp)
    ) {
        FilterChip(
            selected = selectedCategory == null,
            onClick = { onCategorySelected(null) },
            label = { Text(text = stringResource(R.string.all_categories)) }
        )
        SEARCH_CATEGORIES.forEach { category ->
            FilterChip(
                selected = selectedCategory == category,
                onClick = { onCategorySelected(category) },
                label = { Text(text = category.localizedLabel()) }
            )
        }
    }
}

@Composable
private fun SearchResults(
    results: List<ServicePlace>,
    onResultClick: (ServicePlace) -> Unit
) {
    LazyColumn(
        verticalArrangement = Arrangement.spacedBy(8.dp),
        modifier = Modifier.fillMaxWidth()
    ) {
        items(results, key = { it.id }) { place ->
            ServicePlaceItem(
                place = place,
                onOpenDetails = { onResultClick(place) }
            )
        }
    }
}

@Composable
private fun ServicePlaceItem(
    place: ServicePlace,
    onOpenDetails: () -> Unit
) {
    Card(modifier = Modifier.fillMaxWidth()) {
        Column(
            modifier = Modifier.padding(SmartSpacing.medium),
            verticalArrangement = Arrangement.spacedBy(4.dp)
        ) {
            Text(
                text = place.name,
                style = MaterialTheme.typography.titleMedium
            )
            Text(text = place.category.localizedLabel())
            Text(text = place.address.ifBlank { stringResource(R.string.address_unavailable) })
            Text(
                text = place.distanceInMeters?.let {
                    stringResource(R.string.distance_meters_away, it)
                } ?: stringResource(R.string.distance_unavailable)
            )
            Text(
                text = place.rating?.let {
                    stringResource(R.string.rating_value, it)
                } ?: stringResource(R.string.rating_unavailable)
            )
            Text(text = place.isOpen.toOpenText())
            Button(onClick = onOpenDetails) {
                Text(text = stringResource(R.string.details))
            }
        }
    }
}

private val SEARCH_CATEGORIES = listOf(
    ServiceCategory.PHARMACY,
    ServiceCategory.HOSPITAL,
    ServiceCategory.RESTAURANT,
    ServiceCategory.TRANSPORT,
    ServiceCategory.SHOPPING,
    ServiceCategory.GAS_STATION,
    ServiceCategory.BANK,
    ServiceCategory.ATM
)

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
        null -> stringResource(R.string.opening_hours_unavailable)
    }
}
