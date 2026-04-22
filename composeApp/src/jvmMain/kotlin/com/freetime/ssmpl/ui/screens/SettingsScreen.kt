package com.freetime.ssmpl.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.BasicTextField
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.unit.dp
import com.freetime.ssmpl.ui.components.MinecraftButton
import com.freetime.ssmpl.ui.viewmodel.LauncherViewModel

@Composable
fun SettingsScreen(
    viewModel: LauncherViewModel,
    onBackPressed: () -> Unit
) {
    val settings = viewModel.settings.collectAsState()
    val gameDir = remember { mutableStateOf(settings.value.gameDirectory) }
    val jvmArgs = remember { mutableStateOf(settings.value.jvmArguments) }
    val maxMem = remember { mutableStateOf(settings.value.maxMemoryMB.toString()) }
    val minMem = remember { mutableStateOf(settings.value.minMemoryMB.toString()) }

    LazyColumn(
        modifier = Modifier
            .fillMaxSize()
            .background(MaterialTheme.colorScheme.background)
            .padding(24.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        item {
            // Header
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                IconButton(onClick = onBackPressed) {
                    Icon(Icons.AutoMirrored.Filled.ArrowBack, contentDescription = "Back")
                }
                Text(
                    text = "Settings",
                    style = MaterialTheme.typography.headlineSmall
                )
                Spacer(modifier = Modifier.weight(1f))
            }
        }

        item {
            Spacer(modifier = Modifier.height(12.dp))
        }

        // Game Directory
        item {
            SettingsSection(
                title = "Game Directory",
                content = gameDir.value.ifEmpty { "Not Set" }
            )
        }

        // Memory Settings
        item {
            SettingsSectionWithInputs(
                title = "Memory Settings",
                label1 = "Min Memory (MB)",
                value1 = minMem.value,
                onValue1Change = { minMem.value = it },
                label2 = "Max Memory (MB)",
                value2 = maxMem.value,
                onValue2Change = { maxMem.value = it }
            )
        }

        // JVM Arguments
        item {
            SettingsSectionWithTextArea(
                title = "JVM Arguments",
                value = jvmArgs.value,
                onValueChange = { jvmArgs.value = it }
            )
        }

        // Java Info
        item {
            SettingsSection(
                title = "Java Version",
                content = viewModel.javaVersion.value,
                info = "Status: ${if (viewModel.isJavaValid.value) "Valid" else "Invalid"}"
            )
        }

        item {
            Spacer(modifier = Modifier.height(20.dp))
        }

        // Save/Back Buttons
        item {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                MinecraftButton(
                    text = "Save",
                    onClick = {
                        viewModel.apply {
                            setGameDirectory(gameDir.value)
                            setJvmArguments(jvmArgs.value)
                            try {
                                setMemory(maxMem.value.toInt(), minMem.value.toInt())
                            } catch (e: Exception) {
                                // Invalid memory values
                            }
                        }
                        onBackPressed()
                    },
                    modifier = Modifier.weight(1f)
                )

                MinecraftButton(
                    text = "Cancel",
                    onClick = onBackPressed,
                    modifier = Modifier.weight(1f)
                )
            }
        }
    }
}

@Composable
private fun SettingsSection(
    title: String,
    content: String,
    info: String? = null
) {
    Column(
        modifier = Modifier
            .fillMaxWidth()
            .background(MaterialTheme.colorScheme.surfaceVariant, RoundedCornerShape(8.dp))
            .padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(4.dp)
    ) {
        Text(title, style = MaterialTheme.typography.labelMedium)
        Text(content, style = MaterialTheme.typography.bodySmall)
        if (info != null) {
            Text(info, style = MaterialTheme.typography.labelSmall, color = MaterialTheme.colorScheme.secondary)
        }
    }
}

@Composable
private fun SettingsSectionWithInputs(
    title: String,
    label1: String,
    value1: String,
    onValue1Change: (String) -> Unit,
    label2: String,
    value2: String,
    onValue2Change: (String) -> Unit
) {
    Column(
        modifier = Modifier
            .fillMaxWidth()
            .background(MaterialTheme.colorScheme.surfaceVariant, RoundedCornerShape(8.dp))
            .padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        Text(title, style = MaterialTheme.typography.labelMedium)

        InputField(label1, value1, onValue1Change)
        InputField(label2, value2, onValue2Change)
    }
}

@Composable
private fun SettingsSectionWithTextArea(
    title: String,
    value: String,
    onValueChange: (String) -> Unit
) {
    Column(
        modifier = Modifier
            .fillMaxWidth()
            .background(MaterialTheme.colorScheme.surfaceVariant, RoundedCornerShape(8.dp))
            .padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(8.dp)
    ) {
        Text(title, style = MaterialTheme.typography.labelMedium)

        Box(
            modifier = Modifier
                .fillMaxWidth()
                .background(MaterialTheme.colorScheme.surface, RoundedCornerShape(4.dp))
                .padding(12.dp)
        ) {
            BasicTextField(
                value = value,
                onValueChange = onValueChange,
                modifier = Modifier
                    .fillMaxWidth()
                    .height(80.dp),
                textStyle = TextStyle(color = MaterialTheme.colorScheme.onSurface),
                decorationBox = { innerTextField ->
                    if (value.isEmpty()) {
                        Text(
                            "-Xmx2G -XX:+UseConcMarkSweepGC",
                            color = MaterialTheme.colorScheme.outline,
                            style = MaterialTheme.typography.bodySmall
                        )
                    }
                    innerTextField()
                }
            )
        }
    }
}

@Composable
private fun InputField(
    label: String,
    value: String,
    onValueChange: (String) -> Unit
) {
    Column(
        modifier = Modifier.fillMaxWidth(),
        verticalArrangement = Arrangement.spacedBy(4.dp)
    ) {
        Text(label, style = MaterialTheme.typography.labelSmall)
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .background(MaterialTheme.colorScheme.surface, RoundedCornerShape(4.dp))
                .padding(8.dp)
        ) {
            BasicTextField(
                value = value,
                onValueChange = onValueChange,
                modifier = Modifier.fillMaxWidth(),
                textStyle = TextStyle(color = MaterialTheme.colorScheme.onSurface),
                decorationBox = { innerTextField ->
                    if (value.isEmpty()) {
                        Text("0", color = MaterialTheme.colorScheme.outline)
                    }
                    innerTextField()
                }
            )
        }
    }
}

