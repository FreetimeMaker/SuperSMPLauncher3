package com.freetime.ssmpl

import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.ui.tooling.preview.Preview
import com.freetime.ssmpl.ui.navigation.Navigator
import com.freetime.ssmpl.ui.navigation.Screen
import com.freetime.ssmpl.ui.screens.HomeScreen
import com.freetime.ssmpl.ui.screens.ProfileManagementScreen
import com.freetime.ssmpl.ui.screens.SettingsScreen
import com.freetime.ssmpl.ui.screens.VersionSelectionScreen
import com.freetime.ssmpl.ui.viewmodel.LauncherViewModel

@Composable
@Preview
fun App() {
    MaterialTheme {
        val viewModel = remember { LauncherViewModel() }
        val currentScreen = remember { mutableStateOf<Screen>(Screen.Home) }
        val navigator = Navigator { screen -> currentScreen.value = screen }

        when (currentScreen.value) {
            Screen.Home -> {
                HomeScreen(
                    viewModel = viewModel,
                    onNavigateToSettings = { navigator.navigateTo(Screen.Settings) },
                    onNavigateToProfiles = { navigator.navigateTo(Screen.ProfileManagement) },
                    onNavigateToVersions = { navigator.navigateTo(Screen.VersionSelection) }
                )
            }
            Screen.VersionSelection -> {
                VersionSelectionScreen(
                    viewModel = viewModel,
                    onBackPressed = { navigator.goHome() }
                )
            }
            Screen.ProfileManagement -> {
                ProfileManagementScreen(
                    viewModel = viewModel,
                    onBackPressed = { navigator.goHome() }
                )
            }
            Screen.Settings -> {
                SettingsScreen(
                    viewModel = viewModel,
                    onBackPressed = { navigator.goHome() }
                )
            }
            Screen.NewsFeed -> {
                // Placeholder for future implementation
                navigator.goHome()
            }
        }
    }
}