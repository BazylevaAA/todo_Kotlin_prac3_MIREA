package com.example.task3_part3.navigation

import androidx.compose.runtime.Composable
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import com.example.task3_part3.presentation.ui.screen.TodoDetailScreen
import com.example.task3_part3.presentation.ui.screen.TodoListScreen
import com.example.task3_part3.presentation.viewmodel.TodoViewModel

sealed class Screen(val route: String) {
    object List : Screen("list")
    object Detail : Screen("detail/{id}") {
        fun makeRoute(id: Int) = "detail/$id"
    }
}

@Composable
fun AppNavGraph(vm: TodoViewModel) {
    val navController = rememberNavController()

    NavHost(
        navController = navController,
        startDestination = Screen.List.route
    ) {
        composable(Screen.List.route) {
            val state = vm.list.collectAsStateWithLifecycle()
            TodoListScreen(
                list = state.value,
                onItemClick = { id -> navController.navigate(Screen.Detail.makeRoute(id)) },
                onToggle = { id -> vm.onToggle(id) }
            )
        }

        composable(
            Screen.Detail.route,
            arguments = listOf(navArgument("id") { type = NavType.IntType })
        ) { backStackEntry ->
            val id = backStackEntry.arguments?.getInt("id") ?: -1
            val state = vm.list.collectAsStateWithLifecycle()
            val item = state.value.firstOrNull { it.id == id }
            TodoDetailScreen(
                item = item,
                onBack = { navController.popBackStack() }
            )
        }
    }
}
