package com.freetime.ssmpl.ui.viewmodel

import androidx.compose.runtime.mutableStateOf
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.freetime.ssmpl.data.models.GameProfile
import com.freetime.ssmpl.data.models.LaunchStatus
import com.freetime.ssmpl.data.models.LauncherSettings
import com.freetime.ssmpl.data.models.MinecraftVersion
import com.freetime.ssmpl.data.storage.ProfileRepository
import com.freetime.ssmpl.data.storage.SettingsRepository
import com.freetime.ssmpl.data.storage.VersionRepository
import com.freetime.ssmpl.services.GameLaunchService
import com.freetime.ssmpl.services.JavaVersionDetector
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

class LauncherViewModel(
    private val settingsRepository: SettingsRepository = SettingsRepository(),
    private val profileRepository: ProfileRepository = ProfileRepository(),
    private val versionRepository: VersionRepository = VersionRepository(),
    private val gameLaunchService: GameLaunchService = GameLaunchService(),
    private val javaDetector: JavaVersionDetector = JavaVersionDetector()
) : ViewModel() {

    private val _settings = MutableStateFlow(LauncherSettings())
    val settings: StateFlow<LauncherSettings> = _settings.asStateFlow()

    private val _profiles = MutableStateFlow<List<GameProfile>>(emptyList())
    val profiles: StateFlow<List<GameProfile>> = _profiles.asStateFlow()

    private val _versions = MutableStateFlow<List<MinecraftVersion>>(emptyList())
    val versions: StateFlow<List<MinecraftVersion>> = _versions.asStateFlow()

    private val _launchStatus = MutableStateFlow<LaunchStatus>(LaunchStatus.Idle)
    val launchStatus: StateFlow<LaunchStatus> = _launchStatus.asStateFlow()

    private val _javaVersion = mutableStateOf(javaDetector.getJavaVersion())
    val javaVersion = _javaVersion

    private val _isJavaValid = mutableStateOf(javaDetector.validateJavaInstallation())
    val isJavaValid = _isJavaValid

    init {
        loadData()
        observeLaunchStatus()
    }

    private fun loadData() {
        viewModelScope.launch {
            val loadedSettings = settingsRepository.loadSettings()
            _settings.value = loadedSettings
            _profiles.value = profileRepository.loadProfiles()
            _versions.value = versionRepository.getVersions()
        }
    }

    private fun observeLaunchStatus() {
        viewModelScope.launch {
            gameLaunchService.launchStatus.collect { status ->
                _launchStatus.value = status
            }
        }
    }

    fun updateSettings(newSettings: LauncherSettings) {
        _settings.value = newSettings
        viewModelScope.launch {
            settingsRepository.saveSettings(newSettings)
        }
    }

    fun addProfile(profile: GameProfile) {
        viewModelScope.launch {
            profileRepository.addProfile(profile)
            _profiles.value = profileRepository.loadProfiles()
        }
    }

    fun deleteProfile(name: String) {
        viewModelScope.launch {
            profileRepository.deleteProfile(name)
            _profiles.value = profileRepository.loadProfiles()
        }
    }

    fun launchGame() {
        val currentSettings = _settings.value
        if (currentSettings.gameDirectory.isEmpty()) {
            _launchStatus.value = LaunchStatus.Error("Game directory not set")
            return
        }

        viewModelScope.launch {
            gameLaunchService.launchGame(
                gameDirectory = currentSettings.gameDirectory,
                selectedVersion = currentSettings.selectedVersion,
                profileName = currentSettings.selectedProfile,
                jvmArguments = currentSettings.jvmArguments
            )
        }
    }

    fun setGameDirectory(path: String) {
        val newSettings = _settings.value.copy(gameDirectory = path)
        updateSettings(newSettings)
    }

    fun setSelectedProfile(profileName: String) {
        val newSettings = _settings.value.copy(selectedProfile = profileName)
        updateSettings(newSettings)
    }

    fun setSelectedVersion(versionId: String) {
        val newSettings = _settings.value.copy(selectedVersion = versionId)
        updateSettings(newSettings)
    }

    fun setJvmArguments(args: String) {
        val newSettings = _settings.value.copy(jvmArguments = args)
        updateSettings(newSettings)
    }

    fun setMemory(maxMemory: Int, minMemory: Int) {
        val newSettings = _settings.value.copy(maxMemoryMB = maxMemory, minMemoryMB = minMemory)
        updateSettings(newSettings)
    }
}

