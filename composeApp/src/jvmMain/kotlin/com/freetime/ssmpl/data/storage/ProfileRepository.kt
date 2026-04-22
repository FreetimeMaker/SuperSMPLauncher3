package com.freetime.ssmpl.data.storage

import com.freetime.ssmpl.data.models.GameProfile
import kotlinx.serialization.decodeFromString
import kotlinx.serialization.encodeToString
import kotlinx.serialization.json.Json
import okio.FileSystem
import okio.Path
import java.util.UUID

class ProfileRepository(
    private val profilesFile: Path = Path(System.getProperty("user.home") + "/.minecraft-launcher/profiles.json")
) {
    private val fs = FileSystem.SYSTEM
    private val json = Json { prettyPrint = true }

    init {
        fs.createDirectories(profilesFile.parent!!)
    }

    fun loadProfiles(): List<GameProfile> {
        return try {
            val content = fs.read(profilesFile) { readUtf8() }
            json.decodeFromString(content)
        } catch (e: Exception) {
            // Create default profile if file doesn't exist
            val defaultProfile = GameProfile(
                name = "Steve",
                uuid = UUID.randomUUID().toString()
            )
            saveProfiles(listOf(defaultProfile))
            listOf(defaultProfile)
        }
    }

    fun saveProfiles(profiles: List<GameProfile>) {
        try {
            val content = json.encodeToString(profiles)
            fs.write(profilesFile) { writeUtf8(content) }
        } catch (e: Exception) {
            e.printStackTrace()
        }
    }

    fun addProfile(profile: GameProfile) {
        val profiles = loadProfiles().toMutableList()
        profiles.add(profile)
        saveProfiles(profiles)
    }

    fun deleteProfile(name: String) {
        val profiles = loadProfiles().filter { it.name != name }
        saveProfiles(profiles)
    }

    fun getProfile(name: String): GameProfile? {
        return loadProfiles().find { it.name == name }
    }
}

