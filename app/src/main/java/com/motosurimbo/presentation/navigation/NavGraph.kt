package com.motosurimbo.presentation.navigation

import androidx.compose.runtime.Composable
import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import com.motosurimbo.data.repositories.UnitRepositoryImpl
import com.motosurimbo.domain.usecases.*
import com.motosurimbo.presentation.screens.detail.DetailScreen
import com.motosurimbo.presentation.screens.form.FormScreen
import com.motosurimbo.presentation.screens.home.HomeScreen
import com.motosurimbo.presentation.screens.login.LoginScreen
import com.motosurimbo.presentation.viewmodels.UnitViewModel

@Composable
fun NavGraph() {
    val navController = rememberNavController()

    val unitViewModel: UnitViewModel = viewModel(
        factory = object : ViewModelProvider.Factory {
            override fun <T : ViewModel> create(modelClass: Class<T>): T {
                val repository = UnitRepositoryImpl()
                return UnitViewModel(
                    GetUnitsUseCase(repository),
                    GetUnitByIdUseCase(repository),
                    CreateUnitUseCase(repository),
                    UpdateUnitUseCase(repository),
                    DeleteUnitUseCase(repository)
                ) as T
            }
        }
    )

    NavHost(
        navController = navController,
        startDestination = "login"
    ) {
        // PANTALLA DE LOGIN
        composable("login") {
            LoginScreen(
                viewModel = unitViewModel,
                onLoginSuccess = {
                    navController.navigate("home") {

                        popUpTo("login") { inclusive = true }
                    }
                }
            )
        }

        //  PANTALLA PRINCIPAL (LISTA)
        composable("home") {
            HomeScreen(
                viewModel = unitViewModel,
                onUnitClick = { unitId ->
                    navController.navigate("detail/$unitId")
                },
                onAddClick = {
                    navController.navigate("form?mode=add")
                },
                onLogout = {
                    // Acción de cerrar sesión
                    navController.navigate("login") {
                        popUpTo("home") { inclusive = true }
                    }
                }
            )
        }

        // --- PANTALLA DE DETALLE ---
        composable(
            route = "detail/{unitId}",
            arguments = listOf(navArgument("unitId") { type = NavType.IntType })
        ) { backStackEntry ->
            val unitId = backStackEntry.arguments?.getInt("unitId") ?: 0
            DetailScreen(
                viewModel = unitViewModel,
                unitId = unitId,
                onBack = { navController.popBackStack() },
                onEdit = { id ->
                    navController.navigate("form?mode=edit&unitId=$id")
                }
            )
        }

        // --- PANTALLA DE FORMULARIO (MODO DINÁMICO) ---
        composable(
            route = "form?mode={mode}&unitId={unitId}",
            arguments = listOf(
                navArgument("mode") {
                    type = NavType.StringType
                    defaultValue = "add"
                },
                navArgument("unitId") {
                    type = NavType.IntType
                    defaultValue = 0
                }
            )
        ) { backStackEntry ->
            val mode = backStackEntry.arguments?.getString("mode") ?: "add"
            val unitId = backStackEntry.arguments?.getInt("unitId") ?: 0

            FormScreen(
                viewModel = unitViewModel,
                mode = mode,
                unitId = unitId,
                onSave = { navController.popBackStack() },
                onCancel = { navController.popBackStack() }
            )
        }
    }
}