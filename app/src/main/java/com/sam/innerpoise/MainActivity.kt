package com.sam.innerpoise

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.sam.innerpoise.presentation.favorites.FavoritesScreen
import com.sam.innerpoise.presentation.navigation.Screen
import com.sam.innerpoise.presentation.quotes.QuotesScreen
import com.sam.innerpoise.presentation.settings.SettingsScreen
import com.sam.innerpoise.presentation.settings.SettingsViewModel
import com.sam.innerpoise.ui.theme.InnerPoiseTheme
import dagger.hilt.android.AndroidEntryPoint

/**
 * Main activity for InnerPoise app.
 * Sets up navigation and theme.
 */
@AndroidEntryPoint
class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            InnerPoiseApp()
        }
    }
}

@Composable
fun InnerPoiseApp() {
    val settingsViewModel: SettingsViewModel = hiltViewModel()
    val themeMode by settingsViewModel.themeMode.collectAsStateWithLifecycle()

    val darkTheme = when (themeMode) {
        "LIGHT" -> false
        "DARK" -> true
        else -> isSystemInDarkTheme()
    }

    InnerPoiseTheme(darkTheme = darkTheme) {
        Surface(
            modifier = Modifier.fillMaxSize(),
            color = MaterialTheme.colorScheme.background
        ) {
            val navController = rememberNavController()

            NavHost(
                navController = navController,
                startDestination = Screen.Quotes.route
            ) {
                composable(Screen.Quotes.route) {
                    QuotesScreen(
                        onNavigateToFavorites = {
                            navController.navigate(Screen.Favorites.route)
                        },
                        onNavigateToSettings = {
                            navController.navigate(Screen.Settings.route)
                        }
                    )
                }

                composable(Screen.Favorites.route) {
                    FavoritesScreen(
                        onNavigateBack = {
                            navController.navigateUp()
                        }
                    )
                }

                composable(Screen.Settings.route) {
                    SettingsScreen(
                        onNavigateBack = {
                            navController.navigateUp()
                        }
                    )
                }
            }
        }
    }
}