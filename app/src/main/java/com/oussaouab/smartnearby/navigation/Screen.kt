package com.oussaouab.smartnearby.navigation

sealed class Screen(val route: String) {
    data object Splash : Screen("splash")
    data object Login : Screen("login")
    data object Home : Screen("home")
    data object Map : Screen("map")
    data object Search : Screen("search")
    data object Details : Screen("details")
    data object Favorites : Screen("favorites")
    data object Settings : Screen("settings")
}
