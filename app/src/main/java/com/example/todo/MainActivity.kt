package com.example.todo

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.runtime.Composable
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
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
                TodoApp()
            }
        }
    }
}

@Composable
private fun TodoApp() {
    val navController = rememberNavController()

    NavHost(
        navController = navController,
        startDestination = TodoDestination.List.route
    ) {
        composable(TodoDestination.List.route) {
            TodoListRoute(navController = navController)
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
    data object Detail : TodoDestination("todo-detail")
    data object Edit : TodoDestination("todo-detail/{todoId}") {
        const val todoIdArg = "todoId"

        fun createRoute(todoId: Long): String = "todo-detail/$todoId"
    }
}
