package com.freetime.ssmpl.data.models

import kotlinx.serialization.Serializable

@Serializable
data class GameProfile(
    val name: String,
    val uuid: String = "",
    val isDemo: Boolean = false,
    val createdAt: String = ""
)

