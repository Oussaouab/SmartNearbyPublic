package com.oussaouab.smartnearby.navigation

import androidx.compose.runtime.Composable
import androidx.navigation.NavGraph.Companion.findStartDestination
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.oussaouab.smartnearby.presentation.auth.LoginScreen
import com.oussaouab.smartnearby.presentation.details.ServiceDetailsScreen
import com.oussaouab.smartnearby.presentation.favorites.FavoritesScreen
import com.oussaouab.smartnearby.presentation.home.HomeScreen
import com.oussaouab.smartnearby.presentation.map.MapScreen
import com.oussaouab.smartnearby.presentation.search.SearchScreen
import com.oussaouab.smartnearby.presentation.settings.SettingsScreen
import com.oussaouab.smartnearby.presentation.splash.SplashScreen

@Composable
fun AppNavigation(startDestination: String = Screen.Splash.route) {
    val navController = rememberNavController()

    NavHost(
        navController = navController,
        startDestination = startDestination
    ) {
        composable(Screen.Splash.route) {
            SplashScreen(
                onUserLoggedIn = {
                    navController.navigate(Screen.Home.route) {
                        popUpTo(navController.graph.findStartDestination().id) {
                            inclusive = true
                        }
                    }
                },
                onUserNotLoggedIn = {
                    navController.navigate(Screen.Login.route) {
                        popUpTo(navController.graph.findStartDestination().id) {
                            inclusive = true
                        }
                    }
                }
            )
        }
        composable(Screen.Login.route) {
            LoginScreen(
                onLoginSuccess = {
                    navController.navigate(Screen.Home.route) {
                        popUpTo(Screen.Login.route) {
                            inclusive = true
                        }
                    }
                }
            )
        }
        composable(Screen.Home.route) {
            HomeScreen(
                onNavigateToMap = { navController.navigate(Screen.Map.route) },
                onNavigateToSearch = { navController.navigate(Screen.Search.route) },
                onNavigateToFavorites = { navController.navigate(Screen.Favorites.route) },
                onNavigateToSettings = { navController.navigate(Screen.Settings.route) },
                onCategorySelected = { navController.navigate(Screen.Search.route) }
            )
        }
        composable(Screen.Map.route) {
            MapScreen()
        }
        composable(Screen.Search.route) {
            SearchScreen(
                onOpenDetails = { navController.navigate(Screen.Details.route) }
            )
        }
        composable(Screen.Details.route) {
            ServiceDetailsScreen(
                onBack = { navController.popBackStack() }
            )
        }
        composable(Screen.Favorites.route) {
            FavoritesScreen(
                onOpenDetails = { navController.navigate(Screen.Details.route) }
            )
        }
        composable(Screen.Settings.route) {
            SettingsScreen(
                onLogoutSuccess = {
                    navController.navigate(Screen.Login.route) {
                        popUpTo(navController.graph.findStartDestination().id) {
                            inclusive = true
                        }
                    }
                }
            )
        }
    }
}
