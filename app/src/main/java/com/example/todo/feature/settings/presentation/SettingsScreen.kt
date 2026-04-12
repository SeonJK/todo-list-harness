package com.example.todo.feature.settings.presentation

import android.app.Activity
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Switch
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.navigation.NavController
import com.example.todo.R
import com.example.todo.external.ExternalTodoProvider
import com.example.todo.external.ExternalTodoProviderState

@Composable
fun SettingsRoute(
    navController: NavController,
    viewModel: SettingsViewModel = hiltViewModel()
) {
    val state by viewModel.state.collectAsStateWithLifecycle()
    val activity = LocalContext.current as Activity

    SettingsScreen(
        state = state,
        onNavigateBack = { navController.popBackStack() },
        onProviderToggled = { provider, enabled ->
            viewModel.onProviderToggled(provider, enabled, activity)
        }
    )
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun SettingsScreen(
    state: SettingsState,
    onNavigateBack: () -> Unit,
    onProviderToggled: (ExternalTodoProvider, Boolean) -> Unit,
    modifier: Modifier = Modifier
) {
    Scaffold(
        modifier = modifier,
        topBar = {
            TopAppBar(
                title = { Text(text = stringResource(R.string.settings_title)) },
                navigationIcon = {
                    IconButton(onClick = onNavigateBack) {
                        Icon(
                            imageVector = Icons.AutoMirrored.Filled.ArrowBack,
                            contentDescription = stringResource(R.string.back)
                        )
                    }
                }
            )
        }
    ) { innerPadding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding)
                .padding(horizontal = 16.dp, vertical = 12.dp)
        ) {
            Text(
                text = stringResource(R.string.external_todo_settings_title),
                style = MaterialTheme.typography.titleMedium
            )
            Text(
                text = stringResource(R.string.external_todo_settings_description),
                style = MaterialTheme.typography.bodyMedium,
                modifier = Modifier.padding(top = 6.dp, bottom = 12.dp)
            )
            state.providers.forEach { providerState ->
                ProviderRow(
                    providerState = providerState,
                    enabled = !state.isLoading && providerState.isAvailable,
                    onProviderToggled = onProviderToggled
                )
                HorizontalDivider()
            }
            if (state.isLoading) {
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(top = 16.dp),
                    horizontalArrangement = Arrangement.spacedBy(12.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    CircularProgressIndicator()
                    Text(text = stringResource(R.string.external_todo_loading))
                }
            }
            val error = state.errorMessage
            if (error != null) {
                Text(
                    text = error,
                    style = MaterialTheme.typography.bodyMedium,
                    color = MaterialTheme.colorScheme.error,
                    modifier = Modifier.padding(top = 16.dp)
                )
            }
        }
    }
}

@Composable
private fun ProviderRow(
    providerState: ExternalTodoProviderState,
    enabled: Boolean,
    onProviderToggled: (ExternalTodoProvider, Boolean) -> Unit
) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 14.dp),
        horizontalArrangement = Arrangement.SpaceBetween,
        verticalAlignment = Alignment.CenterVertically
    ) {
        Column(modifier = Modifier.weight(1f)) {
            Text(
                text = providerName(providerState.provider),
                style = MaterialTheme.typography.bodyLarge
            )
            Text(
                text = providerSummary(providerState),
                style = MaterialTheme.typography.bodyMedium,
                color = MaterialTheme.colorScheme.onSurfaceVariant,
                modifier = Modifier.padding(top = 4.dp)
            )
        }
        Switch(
            checked = providerState.isEnabled,
            enabled = enabled,
            onCheckedChange = { onProviderToggled(providerState.provider, it) }
        )
    }
}

@Composable
private fun providerName(provider: ExternalTodoProvider): String = when (provider) {
    ExternalTodoProvider.MICROSOFT_TODO -> stringResource(R.string.provider_microsoft_todo)
    ExternalTodoProvider.SAMSUNG_REMINDER -> stringResource(R.string.provider_samsung_reminder)
    ExternalTodoProvider.APPLE_REMINDERS_CALENDAR -> stringResource(R.string.provider_apple_reminders_calendar)
}

@Composable
private fun providerSummary(providerState: ExternalTodoProviderState): String {
    if (!providerState.isAvailable) {
        return stringResource(R.string.provider_not_supported)
    }
    return if (providerState.isEnabled) {
        stringResource(R.string.provider_connected)
    } else {
        stringResource(R.string.provider_disconnected)
    }
}
