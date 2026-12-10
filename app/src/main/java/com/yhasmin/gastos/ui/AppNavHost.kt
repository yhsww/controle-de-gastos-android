package com.yhasmin.gastos.ui

import androidx.compose.runtime.Composable
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.createSavedStateHandle
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.lifecycle.viewmodel.initializer
import androidx.lifecycle.viewmodel.viewModelFactory
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import com.yhasmin.gastos.GastosApp
import com.yhasmin.gastos.ui.form.ExpenseFormScreen
import com.yhasmin.gastos.ui.form.ExpenseFormViewModel
import com.yhasmin.gastos.ui.list.ExpenseListScreen
import com.yhasmin.gastos.ui.list.ExpenseListViewModel

/** Ensina o Android a criar os ViewModels passando o repositório do GastosApp. */
val AppViewModelFactory: ViewModelProvider.Factory = viewModelFactory {
    initializer {
        val app = this[ViewModelProvider.AndroidViewModelFactory.APPLICATION_KEY] as GastosApp
        ExpenseListViewModel(app.repository)
    }
    initializer {
        val app = this[ViewModelProvider.AndroidViewModelFactory.APPLICATION_KEY] as GastosApp
        // createSavedStateHandle() traz o argumento "expenseId" da rota de navegação.
        ExpenseFormViewModel(app.repository, createSavedStateHandle())
    }
}

/** Duas telas: "lista" e "formulario/{expenseId}" (id = -1 significa gasto novo). */
@Composable
fun AppNavHost() {
    val navController = rememberNavController()

    NavHost(navController = navController, startDestination = "lista") {
        composable("lista") {
            ExpenseListScreen(
                viewModel = viewModel(factory = AppViewModelFactory),
                onAddClick = { navController.navigate("formulario/-1") },
                onExpenseClick = { id -> navController.navigate("formulario/$id") },
            )
        }
        composable(
            route = "formulario/{expenseId}",
            arguments = listOf(navArgument("expenseId") { type = NavType.LongType }),
        ) {
            ExpenseFormScreen(
                viewModel = viewModel(factory = AppViewModelFactory),
                onBack = { navController.popBackStack() },
            )
        }
    }
}
