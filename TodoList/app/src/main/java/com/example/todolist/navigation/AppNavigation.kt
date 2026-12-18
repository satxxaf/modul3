package com.example.todolist.navigation

import androidx.compose.runtime.Composable
import androidx.navigation.NavHostController
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import com.example.todolist.presentation.ui.screen.TodoDetailScreen
import com.example.todolist.presentation.ui.screen.TodoListScreen
import com.example.todolist.presentation.viewmodel.TodoViewModel

// Маршруты приложения
sealed class Screen(val route: String) {
    data object TodoList : Screen("todo_list")
    data object TodoDetail : Screen("todo_detail/{todoId}") {
        fun createRoute(id: Int) = "todo_detail/$id"
    }
}

@Composable
fun AppNavigation(
    viewModel: TodoViewModel,
    navController: NavHostController = rememberNavController()
) {
    NavHost(navController = navController, startDestination = Screen.TodoList.route) {

        composable(Screen.TodoList.route) {
            TodoListScreen(
                todos = viewModel.todos,
                onTodoClick = { id -> navController.navigate(Screen.TodoDetail.createRoute(id)) },
                onToggle = viewModel::onToggle
            )
        }

        composable(
            route = Screen.TodoDetail.route,
            arguments = listOf(navArgument("todoId") { type = NavType.IntType })
        ) { backStackEntry ->
            val id = backStackEntry.arguments?.getInt("todoId") ?: -1
            TodoDetailScreen(
                todo = viewModel.todos.firstOrNull { it.id == id },
                onBack = { navController.popBackStack() }
            )
        }
    }
}
