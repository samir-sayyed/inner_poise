package com.sam.innerpoise.presentation.navigation

/**
 * Navigation routes for the app.
 */
sealed class Screen(val route: String) {
    data object Quotes : Screen("quotes")
    data object Favorites : Screen("favorites")
    data object Settings : Screen("settings")
}

