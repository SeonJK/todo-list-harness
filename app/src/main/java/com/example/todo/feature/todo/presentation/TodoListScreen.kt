package com.example.todo.feature.todo.presentation

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.Settings
import androidx.compose.material3.Checkbox
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.FilterChip
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.FloatingActionButton
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.SnackbarDuration
import androidx.compose.material3.SnackbarHost
import androidx.compose.material3.SnackbarHostState
import androidx.compose.material3.Surface
import androidx.compose.material3.SwipeToDismissBox
import androidx.compose.material3.SwipeToDismissBoxValue
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.rememberSwipeToDismissBoxState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.style.TextDecoration
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.navigation.NavController
import com.example.todo.R
import com.example.todo.TodoDestination
import com.example.todo.domain.model.Todo
import com.example.todo.domain.model.TodoPriority
import com.example.todo.external.ExternalTodoState
import com.example.todo.external.ExternalTodoTask
import com.example.todo.feature.external.presentation.ExternalTodoViewModel
import java.time.LocalDate
import java.time.LocalDateTime
import java.time.OffsetDateTime
import java.time.format.DateTimeFormatter

private val DueDateFormatter: DateTimeFormatter = DateTimeFormatter.ofPattern("M월 d일 HH:mm")
private val ExternalDueDateFormatter: DateTimeFormatter = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm")

private enum class TodoListFilter {
    LOCAL,
    EXTERNAL
}

@Composable
fun TodoListRoute(
    navController: NavController,
    viewModel: TodoViewModel = hiltViewModel(),
    externalTodoViewModel: ExternalTodoViewModel = hiltViewModel()
) {
    val state by viewModel.state.collectAsStateWithLifecycle()
    val externalTodoState by externalTodoViewModel.state.collectAsStateWithLifecycle()
    val snackbarHostState = remember { SnackbarHostState() }

    LaunchedEffect(Unit) {
        viewModel.effect.collect { effect ->
            when (effect) {
                TodoEffect.NavigateBack -> navController.popBackStack()
                TodoEffect.NavigateToAdd -> navController.navigate(TodoDestination.Detail.route)
                is TodoEffect.NavigateToEdit -> navController.navigate(
                    TodoDestination.Edit.createRoute(effect.todoId)
                )

                is TodoEffect.ShowMessage -> {
                    val result = snackbarHostState.showSnackbar(
                        message = navController.context.getString(effect.message.resId),
                        actionLabel = effect.actionLabel?.let { navController.context.getString(it.resId) },
                        duration = SnackbarDuration.Short
                    )
                    if (result == androidx.compose.material3.SnackbarResult.ActionPerformed &&
                        effect.actionId == TodoViewModel.ACTION_UNDO_DELETE
                    ) {
                        viewModel.handleIntent(TodoIntent.UndoDelete)
                    }
                }
            }
        }
    }

    TodoListScreen(
        state = state,
        externalTodoState = externalTodoState,
        snackbarHostState = snackbarHostState,
        onIntent = viewModel::handleIntent,
        onNavigateToSettings = { navController.navigate(TodoDestination.Settings.route) },
        onRefreshExternalTodos = externalTodoViewModel::refresh
    )
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun TodoListScreen(
    state: TodoState,
    externalTodoState: ExternalTodoState,
    snackbarHostState: SnackbarHostState,
    onIntent: (TodoIntent) -> Unit,
    onNavigateToSettings: () -> Unit,
    onRefreshExternalTodos: () -> Unit,
    modifier: Modifier = Modifier
) {
    var selectedFilter by remember { mutableStateOf(TodoListFilter.LOCAL) }

    LaunchedEffect(selectedFilter, externalTodoState.isMicrosoftConnected) {
        if (selectedFilter == TodoListFilter.EXTERNAL && externalTodoState.isMicrosoftConnected) {
            onRefreshExternalTodos()
        }
    }

    Scaffold(
        modifier = modifier,
        topBar = {
            TopAppBar(
                title = { Text(text = stringResource(R.string.todo_list_title)) },
                actions = {
                    IconButton(onClick = onNavigateToSettings) {
                        Icon(
                            imageVector = Icons.Default.Settings,
                            contentDescription = stringResource(R.string.settings)
                        )
                    }
                }
            )
        },
        floatingActionButton = {
            if (selectedFilter == TodoListFilter.LOCAL) {
                FloatingActionButton(onClick = { onIntent(TodoIntent.OpenAdd) }) {
                    Icon(
                        imageVector = Icons.Default.Add,
                        contentDescription = stringResource(R.string.add_todo)
                    )
                }
            }
        },
        snackbarHost = { SnackbarHost(hostState = snackbarHostState) }
    ) { innerPadding ->
        Column(modifier = Modifier.padding(innerPadding)) {
            FilterRow(
                selectedFilter = selectedFilter,
                onFilterSelected = { selectedFilter = it }
            )
            when (selectedFilter) {
                TodoListFilter.LOCAL -> LocalTodoListContent(
                    state = state,
                    onIntent = onIntent
                )

                TodoListFilter.EXTERNAL -> ExternalTodoListContent(
                    externalTodoState = externalTodoState,
                    onNavigateToSettings = onNavigateToSettings
                )
            }
        }
    }
}

@Composable
private fun FilterRow(
    selectedFilter: TodoListFilter,
    onFilterSelected: (TodoListFilter) -> Unit
) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = 16.dp, vertical = 8.dp),
        horizontalArrangement = Arrangement.spacedBy(8.dp)
    ) {
        FilterChip(
            selected = selectedFilter == TodoListFilter.LOCAL,
            onClick = { onFilterSelected(TodoListFilter.LOCAL) },
            label = { Text(text = stringResource(R.string.local_todos)) }
        )
        FilterChip(
            selected = selectedFilter == TodoListFilter.EXTERNAL,
            onClick = { onFilterSelected(TodoListFilter.EXTERNAL) },
            label = { Text(text = stringResource(R.string.external_todos)) }
        )
    }
}

@Composable
private fun LocalTodoListContent(
    state: TodoState,
    onIntent: (TodoIntent) -> Unit
) {
    if (state.items.isEmpty()) {
        EmptyTodoList()
    } else {
        LazyColumn(
            contentPadding = PaddingValues(
                start = 16.dp,
                top = 0.dp,
                end = 16.dp,
                bottom = 88.dp
            ),
            verticalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            items(state.items, key = { it.id }) { todo ->
                DismissibleTodoItem(
                    todo = todo,
                    onToggle = { onIntent(TodoIntent.ToggleCompletion(todo)) },
                    onClick = { onIntent(TodoIntent.OpenEdit(todo.id)) },
                    onDelete = { onIntent(TodoIntent.DeleteTodo(todo)) }
                )
            }
        }
    }
}

@Composable
private fun ExternalTodoListContent(
    externalTodoState: ExternalTodoState,
    onNavigateToSettings: () -> Unit
) {
    when {
        externalTodoState.isLoading -> {
            Box(
                modifier = Modifier.fillMaxSize(),
                contentAlignment = Alignment.Center
            ) {
                CircularProgressIndicator()
            }
        }

        !externalTodoState.isMicrosoftConnected -> {
            EmptyExternalTodoList(
                title = stringResource(R.string.external_todo_not_connected_title),
                description = stringResource(R.string.external_todo_not_connected_description),
                onNavigateToSettings = onNavigateToSettings
            )
        }

        externalTodoState.tasks.isEmpty() -> {
            EmptyExternalTodoList(
                title = stringResource(R.string.external_todo_empty_title),
                description = stringResource(R.string.external_todo_empty_description),
                onNavigateToSettings = onNavigateToSettings
            )
        }

        else -> {
            LazyColumn(
                contentPadding = PaddingValues(
                    start = 16.dp,
                    top = 0.dp,
                    end = 16.dp,
                    bottom = 32.dp
                ),
                verticalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                items(externalTodoState.tasks, key = { it.id }) { task ->
                    ExternalTodoItem(task = task)
                }
            }
        }
    }
}

@Composable
private fun EmptyTodoList(modifier: Modifier = Modifier) {
    Box(
        modifier = modifier
            .fillMaxSize()
            .padding(24.dp),
        contentAlignment = Alignment.Center
    ) {
        Column(horizontalAlignment = Alignment.CenterHorizontally) {
            Text(
                text = stringResource(R.string.empty_title),
                style = MaterialTheme.typography.titleMedium
            )
            Text(
                text = stringResource(R.string.empty_description),
                style = MaterialTheme.typography.bodyMedium,
                modifier = Modifier.padding(top = 8.dp)
            )
        }
    }
}

@Composable
private fun EmptyExternalTodoList(
    title: String,
    description: String,
    onNavigateToSettings: () -> Unit
) {
    Box(
        modifier = Modifier
            .fillMaxSize()
            .padding(24.dp),
        contentAlignment = Alignment.Center
    ) {
        Column(horizontalAlignment = Alignment.CenterHorizontally) {
            Text(
                text = title,
                style = MaterialTheme.typography.titleMedium
            )
            Text(
                text = description,
                style = MaterialTheme.typography.bodyMedium,
                modifier = Modifier.padding(top = 8.dp)
            )
            Text(
                text = stringResource(R.string.open_settings),
                style = MaterialTheme.typography.labelLarge,
                color = MaterialTheme.colorScheme.primary,
                modifier = Modifier
                    .padding(top = 16.dp)
                    .clickable(onClick = onNavigateToSettings)
            )
        }
    }
}

@Composable
private fun ExternalTodoItem(task: ExternalTodoTask) {
    Column(
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = 8.dp, vertical = 12.dp)
    ) {
        Text(
            text = task.title,
            style = MaterialTheme.typography.bodyLarge
        )
        Text(
            text = task.sourceListName,
            style = MaterialTheme.typography.bodySmall,
            color = MaterialTheme.colorScheme.onSurfaceVariant,
            modifier = Modifier.padding(top = 4.dp)
        )
        val dueDateText = task.dueDateText
        if (dueDateText != null) {
            Text(
                text = formatExternalDueDate(dueDateText),
                style = MaterialTheme.typography.bodySmall,
                color = MaterialTheme.colorScheme.onSurfaceVariant,
                modifier = Modifier.padding(top = 4.dp)
            )
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
private fun DismissibleTodoItem(
    todo: Todo,
    onToggle: () -> Unit,
    onClick: () -> Unit,
    onDelete: () -> Unit
) {
    val dismissState = rememberSwipeToDismissBoxState(
        confirmValueChange = { value ->
            if (value == SwipeToDismissBoxValue.EndToStart) {
                onDelete()
                true
            } else {
                false
            }
        }
    )

    SwipeToDismissBox(
        state = dismissState,
        backgroundContent = {},
        content = {
            TodoItem(
                todo = todo,
                onToggle = onToggle,
                onClick = onClick
            )
        }
    )
}

@Composable
private fun TodoItem(
    todo: Todo,
    onToggle: () -> Unit,
    onClick: () -> Unit
) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .clickable(onClick = onClick)
            .padding(horizontal = 8.dp, vertical = 12.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Checkbox(
            checked = todo.isCompleted,
            onCheckedChange = { onToggle() }
        )
        Column(
            modifier = Modifier
                .padding(start = 12.dp)
                .weight(1f)
        ) {
            Text(
                text = todo.title,
                style = MaterialTheme.typography.bodyLarge,
                textDecoration = if (todo.isCompleted) TextDecoration.LineThrough else null
            )
            TodoMetaRow(todo = todo)
        }
    }
}

@Composable
private fun TodoMetaRow(todo: Todo) {
    Row(
        modifier = Modifier.padding(top = 6.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        PriorityBadge(priority = todo.priority)
        val dueDate = todo.dueDate
        if (dueDate != null) {
            Text(
                text = dueDate.format(DueDateFormatter),
                style = MaterialTheme.typography.bodySmall,
                color = dueDateColor(dueDate),
                modifier = Modifier.padding(start = 8.dp),
                maxLines = 1
            )
        }
    }
}

@Composable
private fun PriorityBadge(priority: TodoPriority) {
    val (label, color) = when (priority) {
        TodoPriority.HIGH -> stringResource(R.string.priority_high) to MaterialTheme.colorScheme.error
        TodoPriority.MEDIUM -> stringResource(R.string.priority_medium) to MaterialTheme.colorScheme.primary
        TodoPriority.LOW -> stringResource(R.string.priority_low) to MaterialTheme.colorScheme.outline
    }

    Surface(
        shape = RoundedCornerShape(999.dp),
        color = color.copy(alpha = 0.12f),
        contentColor = color
    ) {
        Text(
            text = label,
            style = MaterialTheme.typography.labelMedium,
            modifier = Modifier.padding(horizontal = 10.dp, vertical = 4.dp)
        )
    }
}

@Composable
private fun dueDateColor(dueDate: LocalDateTime): Color {
    val today = LocalDate.now()
    return when {
        dueDate.toLocalDate().isBefore(today) -> MaterialTheme.colorScheme.error
        dueDate.toLocalDate().isEqual(today) -> Color(0xFFB96A00)
        else -> MaterialTheme.colorScheme.onSurfaceVariant
    }
}

private fun formatExternalDueDate(dueDateText: String): String {
    return runCatching {
        OffsetDateTime.parse(dueDateText)
            .toLocalDateTime()
            .format(ExternalDueDateFormatter)
    }.recoverCatching {
        LocalDateTime.parse(dueDateText, DateTimeFormatter.ISO_LOCAL_DATE_TIME)
            .format(ExternalDueDateFormatter)
    }.getOrDefault(dueDateText.take(16).replace('T', ' '))
}
