package com.example.todo

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import com.example.todo.alarm.TodoAlarmScheduler
import com.example.todo.feature.settings.presentation.SettingsRoute
import com.example.todo.feature.todo.presentation.TodoDetailRoute
import com.example.todo.feature.todo.presentation.TodoListRoute
import com.example.todo.ui.theme.TodoTheme
import dagger.hilt.android.AndroidEntryPoint

@AndroidEntryPoint
class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            TodoTheme {
                TodoApp(initialTodoId = intent?.getLongExtra(TodoAlarmScheduler.EXTRA_TODO_ID, -1L))
            }
        }
    }

    override fun onNewIntent(intent: android.content.Intent) {
        super.onNewIntent(intent)
        setIntent(intent)
    }
}

@Composable
private fun TodoApp(initialTodoId: Long?) {
    val navController = rememberNavController()
    var pendingTodoId by remember { mutableStateOf(initialTodoId?.takeIf { it != -1L }) }

    LaunchedEffect(pendingTodoId) {
        val todoId = pendingTodoId ?: return@LaunchedEffect
        navController.navigate(TodoDestination.Edit.createRoute(todoId)) {
            popUpTo(TodoDestination.List.route)
        }
        pendingTodoId = null
    }

    NavHost(
        navController = navController,
        startDestination = TodoDestination.List.route
    ) {
        composable(TodoDestination.List.route) {
            TodoListRoute(navController = navController)
        }
        composable(TodoDestination.Settings.route) {
            SettingsRoute(navController = navController)
        }
        composable(TodoDestination.Detail.route) {
            TodoDetailRoute(navController = navController)
        }
        composable(
            route = TodoDestination.Edit.route,
            arguments = listOf(navArgument(TodoDestination.Edit.todoIdArg) { type = NavType.LongType })
        ) {
            TodoDetailRoute(navController = navController)
        }
    }
}

sealed class TodoDestination(val route: String) {
    data object List : TodoDestination("todo-list")
    data object Settings : TodoDestination("settings")
    data object Detail : TodoDestination("todo-detail")
    data object Edit : TodoDestination("todo-detail/{todoId}") {
        const val todoIdArg = "todoId"

        fun createRoute(todoId: Long): String = "todo-detail/$todoId"
    }
}
