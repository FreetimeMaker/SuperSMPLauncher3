package com.freetime.ssmpl

import androidx.compose.ui.unit.DpSize
import androidx.compose.ui.unit.dp
import androidx.compose.ui.window.Window
import androidx.compose.ui.window.WindowPosition
import androidx.compose.ui.window.application
import androidx.compose.ui.window.rememberWindowState

fun main() = application {
    val windowState = rememberWindowState(
        size = DpSize(1000.dp, 700.dp),
        position = WindowPosition(100.dp, 100.dp)
    )

    Window(
        onCloseRequest = ::exitApplication,
        title = "Minecraft SuperSMP Launcher",
        state = windowState
    ) {
        App()
    }
}