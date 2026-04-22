package com.freetime.ssmpl.ui.navigation

sealed class Screen {
    data object Home : Screen()
    data object VersionSelection : Screen()
    data object ProfileManagement : Screen()
    data object Settings : Screen()
    data object NewsFeed : Screen()

    fun route(): String {
        return when (this) {
            is Home -> "home"
            is VersionSelection -> "versions"
            is ProfileManagement -> "profiles"
            is Settings -> "settings"
            is NewsFeed -> "news"
        }
    }
}

class Navigator(private val onScreenChanged: (Screen) -> Unit) {
    var currentScreen: Screen = Screen.Home
        private set

    fun navigateTo(screen: Screen) {
        if (currentScreen != screen) {
            currentScreen = screen
            onScreenChanged(screen)
        }
    }

    fun goHome() = navigateTo(Screen.Home)
}

