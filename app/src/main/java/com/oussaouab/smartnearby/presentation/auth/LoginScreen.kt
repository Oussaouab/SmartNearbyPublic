package com.oussaouab.smartnearby.presentation.auth

import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.stringResource
import androidx.hilt.lifecycle.viewmodel.compose.hiltViewModel
import com.google.android.gms.auth.api.signin.GoogleSignIn
import com.google.android.gms.auth.api.signin.GoogleSignInOptions
import com.oussaouab.smartnearby.R
import com.oussaouab.smartnearby.ui.components.ErrorView
import com.oussaouab.smartnearby.ui.components.LoadingView
import com.oussaouab.smartnearby.ui.components.SectionTitle
import com.oussaouab.smartnearby.ui.components.SmartButton
import com.oussaouab.smartnearby.ui.theme.SmartSpacing

@Composable
fun LoginScreen(
    onLoginSuccess: () -> Unit,
    viewModel: AuthViewModel = hiltViewModel()
) {
    val context = LocalContext.current
    val webClientId = stringResource(R.string.default_web_client_id)
    val uiState by viewModel.uiState.collectAsState()
    val googleSignInClient = GoogleSignIn.getClient(
        context,
        GoogleSignInOptions.Builder(GoogleSignInOptions.DEFAULT_SIGN_IN)
            .requestIdToken(webClientId)
            .requestEmail()
            .build()
    )
    val launcher = rememberLauncherForActivityResult(
        contract = ActivityResultContracts.StartActivityForResult()
    ) { result ->
        val task = GoogleSignIn.getSignedInAccountFromIntent(result.data)
        if (task.isSuccessful) {
            viewModel.signInWithGoogleToken(task.result.idToken)
        } else {
            viewModel.signInWithGoogleToken(null)
        }
    }

    LaunchedEffect(uiState) {
        if (uiState is AuthUiState.Authenticated) {
            onLoginSuccess()
        }
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(SmartSpacing.screen),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.spacedBy(
            SmartSpacing.medium,
            Alignment.CenterVertically
        )
    ) {
        SectionTitle(text = stringResource(R.string.login_title))
        Text(text = stringResource(R.string.login_subtitle))

        when (val state = uiState) {
            AuthUiState.Initial,
            AuthUiState.Authenticated -> {
                SmartButton(
                    text = stringResource(R.string.login_google),
                    onClick = { launcher.launch(googleSignInClient.signInIntent) }
                )
            }

            AuthUiState.Loading -> LoadingView(message = stringResource(R.string.loading))

            is AuthUiState.Error -> {
                ErrorView(
                    message = state.message,
                    actionText = stringResource(R.string.retry),
                    onActionClick = { launcher.launch(googleSignInClient.signInIntent) }
                )
            }
        }
    }
}
