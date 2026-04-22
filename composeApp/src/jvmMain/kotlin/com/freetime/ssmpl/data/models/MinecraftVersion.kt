package com.freetime.ssmpl.data.models

import kotlinx.serialization.Serializable

@Serializable
data class MinecraftVersion(
    val id: String,
    val name: String,
    val type: String = "release", // release, snapshot
    val url: String = "",
    val time: String = "",
    val releaseTime: String = "",
    val sha1: String = "",
    val complianceLevel: Int = 0
) {
    override fun toString(): String = "$name ($id)"
}

