package com.example.dragonballcharacter.ui.nav

import androidx.compose.runtime.Composable
import androidx.navigation.*
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.example.dragonballcharacter.ui.screens.CharacterDetailScreen
import com.example.dragonballcharacter.ui.screens.CharacterListScreen

@Composable
fun AppNavGraph() {
    val navController = rememberNavController()
    NavHost(
        navController = navController,
        startDestination = NavRoutes.CharacterList.route
    ) {
        composable(route = NavRoutes.CharacterList.route) {
            CharacterListScreen(
                onCharacterClick = { id ->
                    navController.navigate(NavRoutes.CharacterDetail.createRoute(id))
                }
            )
        }
        composable(
            route = NavRoutes.CharacterDetail.route,
            arguments = listOf(navArgument("characterId") { type = NavType.IntType })
        ) {
            CharacterDetailScreen(
                onBackClick = { navController.popBackStack() }
            )
        }
    }
}
