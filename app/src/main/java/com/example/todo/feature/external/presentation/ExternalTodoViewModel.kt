package com.example.todo.feature.external.presentation

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.todo.external.ExternalTodoRepository
import com.example.todo.external.ExternalTodoState
import dagger.hilt.android.lifecycle.HiltViewModel
import javax.inject.Inject
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch

@HiltViewModel
class ExternalTodoViewModel @Inject constructor(
    private val externalTodoRepository: ExternalTodoRepository
) : ViewModel() {
    val state = externalTodoRepository.state.stateIn(
        scope = viewModelScope,
        started = SharingStarted.WhileSubscribed(5_000),
        initialValue = ExternalTodoState()
    )

    fun refresh() {
        viewModelScope.launch {
            externalTodoRepository.refreshMicrosoftTasks()
        }
    }
}
