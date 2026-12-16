package com.carlos.divinekey.navigation

import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import com.carlos.divinekey.ui.components.PlaceholderScreen
import com.carlos.divinekey.ui.home.HomeRoute

@Composable
fun AppNavHost(navController: NavHostController, modifier: Modifier = Modifier) {
    NavHost(
        navController = navController,
        startDestination = Destination.Home,
        modifier = modifier
    ) {
        // composable<T>: el tipo del destino reemplaza a las rutas en String
        composable<Destination.Home> { HomeRoute() }
        composable<Destination.Personajes> { PlaceholderScreen("Personajes") }
        composable<Destination.Sacramentos> { PlaceholderScreen("Sacramentos") }
        composable<Destination.Historias> { PlaceholderScreen("Historias") }
    }
}