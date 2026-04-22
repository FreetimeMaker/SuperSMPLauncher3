package com.freetime.ssmpl.data.storage

import com.freetime.ssmpl.data.models.MinecraftVersion

class VersionRepository {

    fun getDefaultVersions(): List<MinecraftVersion> {
        // Hardcoded popular versions - in real app would fetch from Mojang API
        return listOf(
            MinecraftVersion(
                id = "1.20.1",
                name = "Minecraft 1.20.1",
                type = "release"
            ),
            MinecraftVersion(
                id = "1.20",
                name = "Minecraft 1.20 - Trails & Tales",
                type = "release"
            ),
            MinecraftVersion(
                id = "1.19.2",
                name = "Minecraft 1.19.2",
                type = "release"
            ),
            MinecraftVersion(
                id = "1.19",
                name = "Minecraft 1.19 - Wild Update",
                type = "release"
            ),
            MinecraftVersion(
                id = "1.18.2",
                name = "Minecraft 1.18.2",
                type = "release"
            ),
            MinecraftVersion(
                id = "1.16.5",
                name = "Minecraft 1.16.5",
                type = "release"
            ),
            MinecraftVersion(
                id = "latest-release",
                name = "Latest Release",
                type = "release"
            )
        )
    }

    fun getVersions(): List<MinecraftVersion> {
        return getDefaultVersions()
    }
}

