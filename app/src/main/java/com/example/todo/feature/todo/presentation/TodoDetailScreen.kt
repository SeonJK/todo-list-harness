package com.example.todo.feature.todo.presentation

import androidx.activity.compose.BackHandler
import androidx.compose.foundation.horizontalScroll
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.AssistChip
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.FilterChip
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Scaffold
import androidx.compose.material3.SnackbarHost
import androidx.compose.material3.SnackbarHostState
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.navigation.NavController
import com.example.todo.R
import com.example.todo.domain.model.TodoPriority
import java.time.LocalDateTime
import java.time.format.DateTimeFormatter

private val DetailDueDateFormatter: DateTimeFormatter = DateTimeFormatter.ofPattern("yyyy.MM.dd HH:mm")

@Composable
fun TodoDetailRoute(
    navController: NavController,
    viewModel: TodoViewModel = hiltViewModel()
) {
    val state by viewModel.state.collectAsStateWithLifecycle()
    val snackbarHostState = remember { SnackbarHostState() }

    LaunchedEffect(Unit) {
        viewModel.effect.collect { effect ->
            when (effect) {
                TodoEffect.NavigateBack -> navController.popBackStack()
                TodoEffect.NavigateToAdd -> Unit
                is TodoEffect.NavigateToEdit -> Unit
                is TodoEffect.ShowMessage -> {
                    snackbarHostState.showSnackbar(
                        message = navController.context.getString(effect.message.resId)
                    )
                }
            }
        }
    }

    TodoDetailScreen(
        state = state,
        snackbarHostState = snackbarHostState,
        onIntent = viewModel::handleIntent,
        onNavigateBack = { navController.popBackStack() }
    )
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun TodoDetailScreen(
    state: TodoState,
    snackbarHostState: SnackbarHostState,
    onIntent: (TodoIntent) -> Unit,
    onNavigateBack: () -> Unit,
    modifier: Modifier = Modifier
) {
    var showDiscardDialog by remember { mutableStateOf(false) }
    val openDateTimePicker = rememberDateTimePicker { onIntent(TodoIntent.UpdateDueDate(it)) }

    BackHandler(enabled = state.hasUnsavedChanges) {
        showDiscardDialog = true
    }

    if (showDiscardDialog) {
        AlertDialog(
            onDismissRequest = { showDiscardDialog = false },
            title = { Text(text = stringResource(R.string.discard_changes_title)) },
            text = { Text(text = stringResource(R.string.discard_changes_message)) },
            confirmButton = {
                TextButton(
                    onClick = {
                        showDiscardDialog = false
                        onNavigateBack()
                    }
                ) {
                    Text(text = stringResource(R.string.discard))
                }
            },
            dismissButton = {
                TextButton(onClick = { showDiscardDialog = false }) {
                    Text(text = stringResource(R.string.continue_editing))
                }
            }
        )
    }

    Scaffold(
        modifier = modifier,
        topBar = {
            TopAppBar(
                title = {
                    Text(
                        text = if (state.editingTodoId == null) {
                            stringResource(R.string.todo_add)
                        } else {
                            stringResource(R.string.todo_edit)
                        }
                    )
                },
                navigationIcon = {
                    IconButton(
                        onClick = {
                            if (state.hasUnsavedChanges) {
                                showDiscardDialog = true
                            } else {
                                onNavigateBack()
                            }
                        }
                    ) {
                        Icon(
                            imageVector = Icons.AutoMirrored.Filled.ArrowBack,
                            contentDescription = stringResource(R.string.back)
                        )
                    }
                },
                actions = {
                    TextButton(
                        onClick = { onIntent(TodoIntent.SaveTodo) },
                        enabled = state.canSave
                    ) {
                        Text(text = stringResource(R.string.save))
                    }
                },
                colors = TopAppBarDefaults.topAppBarColors()
            )
        },
        snackbarHost = { SnackbarHost(hostState = snackbarHostState) }
    ) { innerPadding ->
        if (state.isLoadingEditor) {
            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(innerPadding),
                horizontalAlignment = Alignment.CenterHorizontally,
                verticalArrangement = Arrangement.Center
            ) {
                CircularProgressIndicator()
            }
        } else {
            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(innerPadding)
                    .padding(horizontal = 16.dp, vertical = 20.dp),
                verticalArrangement = Arrangement.spacedBy(16.dp)
            ) {
                OutlinedTextField(
                    value = state.title,
                    onValueChange = { onIntent(TodoIntent.UpdateTitle(it)) },
                    modifier = Modifier.fillMaxWidth(),
                    label = { Text(text = stringResource(R.string.title_label)) },
                    singleLine = true
                )
                OutlinedTextField(
                    value = state.memo,
                    onValueChange = { onIntent(TodoIntent.UpdateMemo(it)) },
                    modifier = Modifier.fillMaxWidth(),
                    label = { Text(text = stringResource(R.string.memo_label)) },
                    minLines = 4
                )
                PrioritySelector(
                    selected = state.priority,
                    onPrioritySelected = { onIntent(TodoIntent.UpdatePriority(it)) }
                )
                DueDateSection(
                    dueDate = state.dueDate,
                    onPick = { openDateTimePicker(state.dueDate) },
                    onClear = { onIntent(TodoIntent.UpdateDueDate(null)) }
                )
                if (state.title.isBlank()) {
                    Text(
                        text = stringResource(R.string.title_label),
                        style = MaterialTheme.typography.bodySmall,
                        color = MaterialTheme.colorScheme.error
                    )
                }
            }
        }
    }
}

@Composable
private fun PrioritySelector(
    selected: TodoPriority,
    onPrioritySelected: (TodoPriority) -> Unit
) {
    Column {
        Text(
            text = stringResource(R.string.priority_label),
            style = MaterialTheme.typography.labelLarge
        )
        Row(
            modifier = Modifier
                .padding(top = 8.dp)
                .horizontalScroll(rememberScrollState()),
            horizontalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            TodoPriority.entries.forEach { priority ->
                FilterChip(
                    selected = selected == priority,
                    onClick = { onPrioritySelected(priority) },
                    label = {
                        Text(
                            text = when (priority) {
                                TodoPriority.HIGH -> stringResource(R.string.priority_high)
                                TodoPriority.MEDIUM -> stringResource(R.string.priority_medium)
                                TodoPriority.LOW -> stringResource(R.string.priority_low)
                            }
                        )
                    }
                )
            }
        }
    }
}

@Composable
private fun DueDateSection(
    dueDate: LocalDateTime?,
    onPick: () -> Unit,
    onClear: () -> Unit
) {
    Column {
        Text(
            text = stringResource(R.string.due_date_label),
            style = MaterialTheme.typography.labelLarge
        )
        Text(
            text = dueDate?.format(DetailDueDateFormatter) ?: stringResource(R.string.due_date_none),
            style = MaterialTheme.typography.bodyMedium,
            modifier = Modifier.padding(top = 8.dp)
        )
        Row(
            modifier = Modifier.padding(top = 8.dp),
            horizontalArrangement = Arrangement.spacedBy(8.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            OutlinedButton(onClick = onPick) {
                Text(text = stringResource(R.string.select_due_date))
            }
            if (dueDate != null) {
                AssistChip(
                    onClick = onClear,
                    label = { Text(text = stringResource(R.string.clear_due_date)) }
                )
            }
        }
    }
}
