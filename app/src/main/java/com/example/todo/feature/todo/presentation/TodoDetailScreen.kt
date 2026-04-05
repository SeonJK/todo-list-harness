package com.example.todo.feature.todo.presentation

import android.Manifest
import android.content.pm.PackageManager
import android.os.Build
import androidx.activity.compose.BackHandler
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.contract.ActivityResultContracts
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
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import androidx.core.content.ContextCompat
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
    var permissionDeniedMessage by remember { mutableStateOf(false) }
    val openDateTimePicker = rememberDateTimePicker { onIntent(TodoIntent.UpdateDueDate(it)) }
    val openAlarmTimePicker = rememberDateTimePicker { onIntent(TodoIntent.UpdateAlarmTime(it)) }
    val context = LocalContext.current
    val permissionLauncher = rememberLauncherForActivityResult(
        contract = ActivityResultContracts.RequestPermission()
    ) { granted ->
        if (granted) {
            onIntent(TodoIntent.UpdateAlarmEnabled(true))
        } else {
            permissionDeniedMessage = true
        }
    }

    LaunchedEffect(permissionDeniedMessage) {
        if (permissionDeniedMessage) {
            snackbarHostState.showSnackbar(
                message = context.getString(R.string.alarm_permission_denied)
            )
            permissionDeniedMessage = false
        }
    }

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
                AlarmSection(
                    isAlarmEnabled = state.isAlarmEnabled,
                    dueDate = state.dueDate,
                    alarmTime = state.alarmTime,
                    onToggle = { enabled ->
                        if (!enabled) {
                            onIntent(TodoIntent.UpdateAlarmEnabled(false))
                        } else if (
                            Build.VERSION.SDK_INT >= Build.VERSION_CODES.TIRAMISU &&
                            ContextCompat.checkSelfPermission(
                                context,
                                Manifest.permission.POST_NOTIFICATIONS
                            ) != PackageManager.PERMISSION_GRANTED
                        ) {
                            permissionLauncher.launch(Manifest.permission.POST_NOTIFICATIONS)
                        } else {
                            onIntent(TodoIntent.UpdateAlarmEnabled(true))
                        }
                    },
                    onPickCustomTime = { openAlarmTimePicker(state.alarmTime) },
                    onClearCustomTime = { onIntent(TodoIntent.UpdateAlarmTime(null)) }
                )
                if (state.title.isBlank()) {
                    Text(
                        text = stringResource(R.string.title_required_message),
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

@Composable
private fun AlarmSection(
    isAlarmEnabled: Boolean,
    dueDate: LocalDateTime?,
    alarmTime: LocalDateTime?,
    onToggle: (Boolean) -> Unit,
    onPickCustomTime: () -> Unit,
    onClearCustomTime: () -> Unit
) {
    Column {
        Text(
            text = stringResource(R.string.alarm_label),
            style = MaterialTheme.typography.labelLarge
        )
        Row(
            modifier = Modifier
                .padding(top = 8.dp)
                .horizontalScroll(rememberScrollState()),
            horizontalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            FilterChip(
                selected = isAlarmEnabled,
                onClick = { onToggle(!isAlarmEnabled) },
                label = {
                    Text(
                        text = if (isAlarmEnabled) {
                            stringResource(R.string.alarm_on)
                        } else {
                            stringResource(R.string.alarm_off)
                        }
                    )
                }
            )
            OutlinedButton(
                onClick = onPickCustomTime,
                enabled = isAlarmEnabled
            ) {
                Text(text = stringResource(R.string.select_due_time))
            }
            if (isAlarmEnabled && alarmTime != null) {
                AssistChip(
                    onClick = onClearCustomTime,
                    label = { Text(text = stringResource(R.string.clear_alarm_time)) }
                )
            }
        }
        Text(
            text = when {
                !isAlarmEnabled -> stringResource(R.string.alarm_disabled_summary)
                alarmTime != null -> alarmTime.format(DetailDueDateFormatter)
                dueDate != null -> stringResource(R.string.alarm_due_date_summary)
                else -> stringResource(R.string.alarm_requires_time_summary)
            },
            style = MaterialTheme.typography.bodyMedium,
            modifier = Modifier.padding(top = 8.dp)
        )
    }
}
