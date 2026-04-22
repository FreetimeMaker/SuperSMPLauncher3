package com.freetime.ssmpl.data.models

import kotlinx.serialization.Serializable

@Serializable
data class LauncherSettings(
    val gameDirectory: String = "",
    val jvmArguments: String = "-Xmx2G -XX:+UseConcMarkSweepGC",
    val maxMemoryMB: Int = 2048,
    val minMemoryMB: Int = 512,
    val selectedProfile: String = "Steve",
    val selectedVersion: String = "latest-release",
    val width: Int = 1024,
    val height: Int = 768,
    val fullscreen: Boolean = false,
    val theme: String = "dark"
)

