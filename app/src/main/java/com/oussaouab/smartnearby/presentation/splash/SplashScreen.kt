package com.oussaouab.smartnearby.presentation.splash

import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.hilt.lifecycle.viewmodel.compose.hiltViewModel
import com.oussaouab.smartnearby.R
import com.oussaouab.smartnearby.ui.components.LoadingView

@Composable
fun SplashScreen(
    onUserLoggedIn: () -> Unit,
    onUserNotLoggedIn: () -> Unit,
    viewModel: SplashViewModel = hiltViewModel()
) {
    val uiState by viewModel.uiState.collectAsState()

    LaunchedEffect(Unit) {
        viewModel.checkAuthenticationState()
    }

    LaunchedEffect(uiState) {
        when (uiState) {
            SplashUiState.Authenticated -> onUserLoggedIn()
            SplashUiState.Unauthenticated -> onUserNotLoggedIn()
            SplashUiState.Loading -> Unit
        }
    }

    LoadingView(
        message = stringResource(R.string.loading_app),
        modifier = Modifier.fillMaxSize()
    )
}
