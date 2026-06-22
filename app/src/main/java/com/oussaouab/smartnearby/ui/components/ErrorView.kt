package com.oussaouab.smartnearby.ui.components

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import com.oussaouab.smartnearby.ui.theme.SmartSpacing

@Composable
fun ErrorView(
    message: String,
    modifier: Modifier = Modifier,
    actionText: String? = null,
    onActionClick: (() -> Unit)? = null
) {
    Column(
        modifier = modifier
            .fillMaxWidth()
            .padding(SmartSpacing.small),
        verticalArrangement = Arrangement.spacedBy(SmartSpacing.small)
    ) {
        Text(
            text = message,
            color = MaterialTheme.colorScheme.error,
            style = MaterialTheme.typography.bodyMedium
        )
        if (actionText != null && onActionClick != null) {
            SmartButton(
                text = actionText,
                onClick = onActionClick
            )
        }
    }
}
