package com.freetime.ssmpl.data.storage

import com.freetime.ssmpl.data.models.LauncherSettings
import kotlinx.serialization.decodeFromString
import kotlinx.serialization.encodeToString
import kotlinx.serialization.json.Json
import okio.FileSystem
import okio.Path
import okio.SYSTEM

class SettingsRepository(
    private val settingsFile: Path = Path(System.getProperty("user.home") + "/.minecraft-launcher/settings.json")
) {
    private val fs = FileSystem.SYSTEM
    private val json = Json { prettyPrint = true }

    init {
        fs.createDirectories(settingsFile.parent!!)
    }

    fun loadSettings(): LauncherSettings {
        return try {
            val content = fs.read(settingsFile) { readUtf8() }
            json.decodeFromString(content)
        } catch (e: Exception) {
            LauncherSettings()
        }
    }

    fun saveSettings(settings: LauncherSettings) {
        try {
            val content = json.encodeToString(settings)
            fs.write(settingsFile) { writeUtf8(content) }
        } catch (e: Exception) {
            e.printStackTrace()
        }
    }
}

