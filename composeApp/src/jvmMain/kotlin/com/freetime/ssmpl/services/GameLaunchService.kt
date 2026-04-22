package com.freetime.ssmpl.services

import com.freetime.ssmpl.data.models.LaunchStatus
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.withContext
import java.io.File

class GameLaunchService {

    private val _launchStatus = MutableStateFlow<LaunchStatus>(LaunchStatus.Idle)
    val launchStatus: StateFlow<LaunchStatus> = _launchStatus

    suspend fun launchGame(
        gameDirectory: String,
        selectedVersion: String,
        profileName: String,
        jvmArguments: String = "-Xmx2G -XX:+UseConcMarkSweepGC"
    ) {
        withContext(Dispatchers.Default) {
            try {
                _launchStatus.value = LaunchStatus.Launching()

                // Validate game directory
                val gameDir = File(gameDirectory)
                if (!gameDir.exists()) {
                    _launchStatus.value = LaunchStatus.Error("Game directory does not exist: $gameDirectory")
                    return@withContext
                }

                // Build launch command
                val command = buildLaunchCommand(gameDirectory, selectedVersion, profileName, jvmArguments)

                // Start process
                val process = ProcessBuilder(command)
                    .redirectErrorStream(true)
                    .start()

                _launchStatus.value = LaunchStatus.Running

                // Wait for process to complete
                val exitCode = withContext(Dispatchers.IO) {
                    process.waitFor()
                }

                if (exitCode == 0) {
                    _launchStatus.value = LaunchStatus.Completed
                } else {
                    _launchStatus.value = LaunchStatus.Error("Game exited with code $exitCode")
                }

                // Reset to idle after a delay
                kotlinx.coroutines.delay(3000)
                _launchStatus.value = LaunchStatus.Idle

            } catch (e: Exception) {
                _launchStatus.value = LaunchStatus.Error(e.message ?: "Unknown error", e)
            }
        }
    }

    private fun buildLaunchCommand(
        gameDirectory: String,
        selectedVersion: String,
        profileName: String,
        jvmArguments: String
    ): List<String> {
        val command = mutableListOf<String>()

        // Java path
        val javaHome = System.getProperty("java.home")
        val javaBinary = if (System.getProperty("os.name").toLowerCase().contains("win")) {
            "$javaHome/bin/java.exe"
        } else {
            "$javaHome/bin/java"
        }
        command.add(javaBinary)

        // JVM arguments
        jvmArguments.split(" ").filter { it.isNotEmpty() }.forEach { command.add(it) }

        // Main class (mock - in real launcher would point to minecraft jar)
        command.add("-cp")
        command.add("${gameDirectory}/.minecraft/versions/${selectedVersion}/${selectedVersion}.jar")
        command.add("net.minecraft.client.main.Main")

        // Game arguments
        command.add("--username")
        command.add(profileName)
        command.add("--gameDir")
        command.add(gameDirectory)

        return command
    }

    fun resetStatus() {
        _launchStatus.value = LaunchStatus.Idle
    }
}

