package com.example.juegoteca_1.navigation

import androidx.compose.runtime.Composable
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.example.juegoteca_1.screens.ConsolesScreen
import com.example.juegoteca_1.screens.GameDetailScreen
import com.example.juegoteca_1.screens.GamesScreen
import com.example.juegoteca_1.viewmodels.GameViewModel

sealed class Screen(val route: String) {
    object Consoles : Screen("consoles")
    object Games : Screen("games")
    object GameDetail : Screen("game_detail")
}

@Composable
fun NavGraph(gameViewModel: GameViewModel) {
    val navController = rememberNavController()

    NavHost(
        navController = navController,
        startDestination = Screen.Consoles.route
    ) {
        composable(Screen.Consoles.route) {
            ConsolesScreen(
                viewModel = gameViewModel,
                onConsoleSelected = { console ->
                    gameViewModel.selectConsole(console)
                    navController.navigate(Screen.Games.route)
                }
            )
        }

        composable(Screen.Games.route) {
            GamesScreen(
                viewModel = gameViewModel,
                onGameSelected = { game ->
                    gameViewModel.selectGame(game)
                    navController.navigate(Screen.GameDetail.route)
                },
                onBack = { navController.popBackStack() }
            )
        }

        composable(Screen.GameDetail.route) {
            GameDetailScreen(
                viewModel = gameViewModel,
                onBack = { navController.popBackStack() }
            )
        }
    }
}