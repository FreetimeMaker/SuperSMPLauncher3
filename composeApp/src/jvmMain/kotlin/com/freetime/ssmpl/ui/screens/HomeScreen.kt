package com.freetime.ssmpl.ui.screens

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.PlayArrow
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.freetime.ssmpl.data.models.LaunchStatus
import com.freetime.ssmpl.ui.components.MinecraftButton
import com.freetime.ssmpl.ui.components.StatusIndicator
import com.freetime.ssmpl.ui.components.VersionDropdown
import com.freetime.ssmpl.ui.viewmodel.LauncherViewModel

@Composable
fun HomeScreen(
    viewModel: LauncherViewModel,
    onNavigateToSettings: () -> Unit,
    onNavigateToProfiles: () -> Unit,
    onNavigateToVersions: () -> Unit
) {
    val settings = viewModel.settings.collectAsState()
    val profiles = viewModel.profiles.collectAsState()
    val versions = viewModel.versions.collectAsState()
    val launchStatus = viewModel.launchStatus.collectAsState()

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(MaterialTheme.colorScheme.background)
            .padding(24.dp),
        verticalArrangement = Arrangement.SpaceBetween
    ) {
        // Header
        Column {
            Text(
                text = "Minecraft Launcher",
                style = MaterialTheme.typography.headlineLarge
            )
            Text(
                text = "SuperSMPLauncher",
                style = MaterialTheme.typography.labelMedium,
                color = MaterialTheme.colorScheme.secondary
            )
            Spacer(modifier = Modifier.height(24.dp))
        }

        // Main Content
        Column(
            modifier = Modifier.weight(1f),
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            // Profile Selection
            Text(
                text = "Player Profile",
                style = MaterialTheme.typography.labelMedium
            )
            VersionDropdown(
                selectedVersion = settings.value.selectedProfile,
                versions = profiles.value.map { it.name },
                onVersionSelected = { viewModel.setSelectedProfile(it) }
            )

            Spacer(modifier = Modifier.height(12.dp))

            // Version Selection
            Text(
                text = "Game Version",
                style = MaterialTheme.typography.labelMedium
            )
            VersionDropdown(
                selectedVersion = settings.value.selectedVersion,
                versions = versions.value.map { it.name },
                onVersionSelected = { viewModel.setSelectedVersion(it) }
            )

            Spacer(modifier = Modifier.height(12.dp))

            // Game Directory
            Text(
                text = "Game Directory: ${if (settings.value.gameDirectory.isEmpty()) "Not Set" else settings.value.gameDirectory}",
                style = MaterialTheme.typography.bodySmall
            )
        }

        // Status and Controls
        Column(
            modifier = Modifier.fillMaxWidth(),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            // Status Indicator
            when (launchStatus.value) {
                is LaunchStatus.Error -> {
                    val errorMsg = (launchStatus.value as LaunchStatus.Error).message
                    StatusIndicator(
                        status = "Error: $errorMsg",
                        isError = true
                    )
                }
                is LaunchStatus.Running -> {
                    StatusIndicator(
                        status = "Minecraft is running...",
                        isError = false
                    )
                }
                is LaunchStatus.Launching -> {
                    StatusIndicator(
                        status = "Launching...",
                        isError = false
                    )
                }
                is LaunchStatus.Completed -> {
                    StatusIndicator(
                        status = "Game closed successfully",
                        isError = false
                    )
                }
                else -> {}
            }

            // Button Row
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                MinecraftButton(
                    text = "Settings",
                    onClick = onNavigateToSettings,
                    modifier = Modifier.weight(1f),
                    enabled = launchStatus.value !is LaunchStatus.Running
                )

                MinecraftButton(
                    text = "Profiles",
                    onClick = onNavigateToProfiles,
                    modifier = Modifier.weight(1f),
                    enabled = launchStatus.value !is LaunchStatus.Running
                )
            }

            // Launch Button
            MinecraftButton(
                text = "LAUNCH",
                onClick = { viewModel.launchGame() },
                modifier = Modifier
                    .fillMaxWidth()
                    .height(60.dp),
                enabled = launchStatus.value !is LaunchStatus.Running && settings.value.gameDirectory.isNotEmpty(),
                isLoading = launchStatus.value is LaunchStatus.Launching || launchStatus.value is LaunchStatus.Running
            )
        }
    }
}

