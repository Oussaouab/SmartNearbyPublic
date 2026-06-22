package com.oussaouab.smartnearby.presentation.home

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.material3.Card
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import com.oussaouab.smartnearby.R
import com.oussaouab.smartnearby.domain.model.ServiceCategory
import com.oussaouab.smartnearby.ui.components.SectionTitle
import com.oussaouab.smartnearby.ui.components.SmartButton
import com.oussaouab.smartnearby.ui.theme.SmartSpacing

@Composable
fun HomeScreen(
    onNavigateToMap: () -> Unit,
    onNavigateToSearch: () -> Unit,
    onNavigateToFavorites: () -> Unit,
    onNavigateToSettings: () -> Unit,
    onCategorySelected: (ServiceCategory) -> Unit
) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(SmartSpacing.screen),
        verticalArrangement = Arrangement.spacedBy(SmartSpacing.medium)
    ) {
        SectionTitle(text = stringResource(R.string.home_title))
        Text(
            text = stringResource(R.string.home_subtitle),
            style = MaterialTheme.typography.bodyLarge
        )

        Card(modifier = Modifier.fillMaxWidth()) {
            Column(
                modifier = Modifier.padding(SmartSpacing.medium),
                verticalArrangement = Arrangement.spacedBy(SmartSpacing.small)
            ) {
                Text(
                    text = stringResource(R.string.home_find_service),
                    style = MaterialTheme.typography.titleMedium
                )
                Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                    SmartButton(
                        text = stringResource(R.string.map),
                        onClick = onNavigateToMap,
                        modifier = Modifier.weight(1f)
                    )
                    SmartButton(
                        text = stringResource(R.string.search),
                        onClick = onNavigateToSearch,
                        modifier = Modifier.weight(1f)
                    )
                }
            }
        }

        Text(
            text = stringResource(R.string.quick_categories),
            style = MaterialTheme.typography.titleMedium
        )
        LazyVerticalGrid(
            columns = GridCells.Fixed(2),
            verticalArrangement = Arrangement.spacedBy(8.dp),
            horizontalArrangement = Arrangement.spacedBy(8.dp),
            modifier = Modifier.weight(1f)
        ) {
            items(QUICK_CATEGORIES) { item ->
                SmartButton(
                    text = stringResource(item.labelRes),
                    onClick = { onCategorySelected(item.category) }
                )
            }
        }

        SmartButton(text = stringResource(R.string.favorites), onClick = onNavigateToFavorites)
        SmartButton(text = stringResource(R.string.settings), onClick = onNavigateToSettings)
    }
}

private data class QuickCategory(
    val labelRes: Int,
    val category: ServiceCategory
)

private val QUICK_CATEGORIES = listOf(
    QuickCategory(R.string.category_pharmacies, ServiceCategory.PHARMACY),
    QuickCategory(R.string.category_hospitals, ServiceCategory.HOSPITAL),
    QuickCategory(R.string.category_restaurants, ServiceCategory.RESTAURANT),
    QuickCategory(R.string.category_transport, ServiceCategory.TRANSPORT),
    QuickCategory(R.string.category_banks_atm, ServiceCategory.ATM),
    QuickCategory(R.string.category_gas_stations, ServiceCategory.GAS_STATION)
)
