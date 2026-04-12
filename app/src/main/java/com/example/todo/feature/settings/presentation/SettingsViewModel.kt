package com.example.todo.feature.settings.presentation

import android.app.Activity
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.todo.external.ExternalTodoProvider
import com.example.todo.external.ExternalTodoRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import javax.inject.Inject
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch

@HiltViewModel
class SettingsViewModel @Inject constructor(
    private val externalTodoRepository: ExternalTodoRepository
) : ViewModel() {
    val state = externalTodoRepository.state
        .map {
            SettingsState(
                providers = it.providers,
                isLoading = it.isLoading,
                errorMessage = it.error?.message
            )
        }
        .stateIn(
            scope = viewModelScope,
            started = SharingStarted.WhileSubscribed(5_000),
            initialValue = SettingsState()
        )

    fun onProviderToggled(provider: ExternalTodoProvider, enabled: Boolean, activity: Activity) {
        if (provider != ExternalTodoProvider.MICROSOFT_TODO) return
        viewModelScope.launch {
            if (enabled) {
                externalTodoRepository.connectMicrosoft(activity)
            } else {
                externalTodoRepository.disconnectMicrosoft()
            }
        }
    }
}
