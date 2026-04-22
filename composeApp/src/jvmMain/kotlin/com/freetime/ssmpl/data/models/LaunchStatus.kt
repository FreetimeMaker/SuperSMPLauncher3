package com.freetime.ssmpl.data.models

sealed class LaunchStatus {
    data object Idle : LaunchStatus()
    data object Downloading : LaunchStatus()
    data class Launching(val progress: Float = 0f) : LaunchStatus()
    data object Running : LaunchStatus()
    data class Error(val message: String, val throwable: Throwable? = null) : LaunchStatus()
    data object Completed : LaunchStatus()
}

