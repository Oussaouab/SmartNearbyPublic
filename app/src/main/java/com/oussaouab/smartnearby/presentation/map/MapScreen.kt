package com.oussaouab.smartnearby.presentation.map

import android.Manifest
import android.content.pm.PackageManager
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.foundation.horizontalScroll
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.FilterChip
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import androidx.core.content.ContextCompat
import androidx.hilt.lifecycle.viewmodel.compose.hiltViewModel
import com.google.android.gms.maps.CameraUpdateFactory
import com.google.android.gms.maps.model.CameraPosition
import com.google.android.gms.maps.model.LatLng
import com.google.maps.android.compose.GoogleMap
import com.google.maps.android.compose.MapProperties
import com.google.maps.android.compose.MapUiSettings
import com.google.maps.android.compose.Marker
import com.google.maps.android.compose.MarkerState
import com.google.maps.android.compose.rememberCameraPositionState
import com.oussaouab.smartnearby.R
import com.oussaouab.smartnearby.domain.model.ServiceCategory
import com.oussaouab.smartnearby.domain.model.UserLocation
import com.oussaouab.smartnearby.ui.components.LoadingView
import com.oussaouab.smartnearby.ui.theme.SmartSpacing

@Composable
fun MapScreen(
    viewModel: MapViewModel = hiltViewModel()
) {
    val context = LocalContext.current
    val uiState by viewModel.uiState.collectAsState()
    val cameraPositionState = rememberCameraPositionState {
        position = CameraPosition.fromLatLngZoom(DEFAULT_MAP_CENTER, DEFAULT_ZOOM)
    }
    val permissionLauncher = rememberLauncherForActivityResult(
        contract = ActivityResultContracts.RequestMultiplePermissions()
    ) { permissions ->
        val granted = permissions[Manifest.permission.ACCESS_FINE_LOCATION] == true ||
            permissions[Manifest.permission.ACCESS_COARSE_LOCATION] == true
        if (granted) {
            viewModel.loadUserLocation()
        } else {
            viewModel.onPermissionDenied()
        }
    }

    LaunchedEffect(Unit) {
        if (context.hasLocationPermission()) {
            viewModel.loadUserLocation()
        } else {
            permissionLauncher.launch(LOCATION_PERMISSIONS)
        }
    }

    LaunchedEffect(uiState.userLocation, uiState.shouldMoveCamera) {
        val userLocation = uiState.userLocation
        if (userLocation != null && uiState.shouldMoveCamera) {
            cameraPositionState.animate(
                CameraUpdateFactory.newLatLngZoom(userLocation.toLatLng(), USER_ZOOM)
            )
            viewModel.onCameraMoved()
        }
    }

    Box(modifier = Modifier.fillMaxSize()) {
        GoogleMap(
            modifier = Modifier.fillMaxSize(),
            cameraPositionState = cameraPositionState,
            properties = MapProperties(
                isMyLocationEnabled = context.hasLocationPermission()
            ),
            uiSettings = MapUiSettings(
                zoomControlsEnabled = false,
                myLocationButtonEnabled = false
            )
        ) {
            uiState.userLocation?.let { location ->
                Marker(
                    state = remember(location) {
                        MarkerState(position = location.toLatLng())
                    },
                    title = stringResource(R.string.your_location)
                )
            }

            uiState.nearbyPlaces.forEach { place ->
                Marker(
                    state = remember(place.id, place.latitude, place.longitude) {
                        MarkerState(position = LatLng(place.latitude, place.longitude))
                    },
                    title = place.name,
                    snippet = place.category.localizedLabel()
                )
            }
        }

        MapActions(
            isLoadingLocation = uiState.isLoadingLocation,
            isSearchingPlaces = uiState.isSearchingPlaces,
            errorMessage = uiState.errorMessage,
            emptyMessage = uiState.emptyMessage,
            isPermissionDenied = uiState.isPermissionDenied,
            isGpsDisabled = uiState.isGpsDisabled,
            selectedCategory = uiState.selectedCategory,
            openNow = uiState.openNow == true,
            canSearch = uiState.userLocation != null,
            onRequestPermission = { permissionLauncher.launch(LOCATION_PERMISSIONS) },
            onRecenter = viewModel::recenterMap,
            onSearchNearby = viewModel::searchNearbyPlaces,
            onCategorySelected = viewModel::onCategorySelected,
            onOpenNowChanged = viewModel::onOpenNowChanged
        )
    }
}

@Composable
private fun MapActions(
    isLoadingLocation: Boolean,
    isSearchingPlaces: Boolean,
    errorMessage: String?,
    emptyMessage: String?,
    isPermissionDenied: Boolean,
    isGpsDisabled: Boolean,
    selectedCategory: ServiceCategory?,
    openNow: Boolean,
    canSearch: Boolean,
    onRequestPermission: () -> Unit,
    onRecenter: () -> Unit,
    onSearchNearby: () -> Unit,
    onCategorySelected: (ServiceCategory?) -> Unit,
    onOpenNowChanged: (Boolean) -> Unit
) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(SmartSpacing.medium),
        horizontalAlignment = Alignment.End,
        verticalArrangement = Arrangement.SpaceBetween
    ) {
        Card {
            Column(
                modifier = Modifier.padding(SmartSpacing.medium),
                verticalArrangement = Arrangement.spacedBy(SmartSpacing.small)
            ) {
                Text(
                    text = stringResource(R.string.nearby_map),
                    style = MaterialTheme.typography.titleMedium
                )
                CategoryFilters(
                    selectedCategory = selectedCategory,
                    onCategorySelected = onCategorySelected
                )
                FilterChip(
                    selected = openNow,
                    onClick = { onOpenNowChanged(!openNow) },
                    label = { Text(text = stringResource(R.string.open_now)) }
                )
                if (errorMessage != null) {
                    Text(
                        text = errorMessage,
                        color = MaterialTheme.colorScheme.error
                    )
                }
                if (isPermissionDenied) {
                    Button(onClick = onRequestPermission) {
                        Text(text = stringResource(R.string.allow_location))
                    }
                }
                if (isGpsDisabled) {
                    Text(text = stringResource(R.string.gps_disabled))
                }
                if (emptyMessage != null) {
                    Text(text = emptyMessage)
                }
            }
        }

        Column(
            horizontalAlignment = Alignment.End,
            verticalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            Button(onClick = onRecenter) {
                Text(text = stringResource(R.string.recenter))
            }
            Button(
                onClick = onSearchNearby,
                enabled = canSearch && !isSearchingPlaces && !isLoadingLocation
            ) {
                Text(text = stringResource(R.string.search_around_me))
            }
        }
    }

    if (isLoadingLocation || isSearchingPlaces) {
        LoadingView(
            message = if (isSearchingPlaces) {
                stringResource(R.string.searching_nearby_places)
            } else {
                stringResource(R.string.loading_location)
            }
        )
    }
}

@Composable
private fun CategoryFilters(
    selectedCategory: ServiceCategory?,
    onCategorySelected: (ServiceCategory?) -> Unit
) {
    val scrollState = rememberScrollState()

    Row(
        modifier = Modifier.horizontalScroll(scrollState),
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

private fun android.content.Context.hasLocationPermission(): Boolean {
    val fineLocationGranted = ContextCompat.checkSelfPermission(
        this,
        Manifest.permission.ACCESS_FINE_LOCATION
    ) == PackageManager.PERMISSION_GRANTED
    val coarseLocationGranted = ContextCompat.checkSelfPermission(
        this,
        Manifest.permission.ACCESS_COARSE_LOCATION
    ) == PackageManager.PERMISSION_GRANTED
    return fineLocationGranted || coarseLocationGranted
}

private fun UserLocation.toLatLng(): LatLng = LatLng(latitude, longitude)

private val LOCATION_PERMISSIONS = arrayOf(
    Manifest.permission.ACCESS_FINE_LOCATION,
    Manifest.permission.ACCESS_COARSE_LOCATION
)

private val DEFAULT_MAP_CENTER = LatLng(33.5731, -7.5898)
private const val DEFAULT_ZOOM = 11f
private const val USER_ZOOM = 15f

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
