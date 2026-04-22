# Minecraft SuperSMP Launcher

Ein moderner Desktop-Launcher für Minecraft, entwickelt mit Kotlin und Compose Multiplatform.

## Features

### ✨ Hauptfunktionen

- **🎮 Minecraft Launcher**
  - Starten von Minecraft mit verschiedenen Versionen
  - Spielerprofile-Verwaltung
  - JVM-Argumente konfigurieren
  - Memory-Einstellungen anpassen

- **👥 Profilverwaltung**
  - Mehrere Spielerprofile erstellen und verwalten
  - Eindeutige UUIDs für jedes Profil
  - Einfaches Hinzufügen/Löschen von Profilen

- **📦 Versionsverwaltung**
  - Unterstützung für verschiedene Minecraft-Versionen
  - Einfache Versionauswahl
  - Release und Snapshot-Versionen

- **⚙️ Anpassbare Einstellungen**
  - Spielverzeichnis konfigurieren
  - JVM-Argumente anpassen (z.B. `-Xmx2G`)
  - Min/Max Memory-Einstellungen
  - Java-Version erkennen und validieren

- **🎨 Modernes UI**
  - Schönes Material Design 3
  - Responsive Benutzeroberfläche
  - Mehrschirmige Navigation
  - Status-Indikatoren

## Projektstruktur

```
com/freetime/ssmpl/
├── data/
│   ├── models/
│   │   ├── MinecraftVersion.kt
│   │   ├── GameProfile.kt
│   │   ├── LauncherSettings.kt
│   │   └── LaunchStatus.kt
│   └── storage/
│       ├── SettingsRepository.kt
│       ├── ProfileRepository.kt
│       └── VersionRepository.kt
├── services/
│   ├── GameLaunchService.kt
│   └── JavaVersionDetector.kt
├── ui/
│   ├── navigation/
│   │   └── Navigation.kt
│   ├── screens/
│   │   ├── HomeScreen.kt
│   │   ├── VersionSelectionScreen.kt
│   │   ├── ProfileManagementScreen.kt
│   │   └── SettingsScreen.kt
│   ├── components/
│   │   └── Components.kt
│   └── viewmodel/
│       └── LauncherViewModel.kt
├── App.kt
└── main.kt
```

## Datenspeicherung

Die Launcher-Einstellungen und Profile werden in JSON-Dateien gespeichert:

- **Einstellungen**: `~/.minecraft-launcher/settings.json`
- **Profile**: `~/.minecraft-launcher/profiles.json`

## Technische Details

### Verwendete Technologien

- **Kotlin 2.3.20** - Programmiersprache
- **Compose Multiplatform 1.10.3** - UI-Framework
- **Material Design 3** - Design System
- **Coroutines 1.10.2** - Asynchrone Operationen
- **Serialization 1.7.3** - JSON-Serialisierung
- **Okio 3.11.0** - Datei-IO

### Architektur

Das Projekt folgt einer modernen MVVM-Architektur:

1. **Data Layer** (`data/`)
   - Modelle für Datenstrukturen
   - Repositories für persistente Speicherung

2. **Service Layer** (`services/`)
   - GameLaunchService: Startet Minecraft-Prozesse
   - JavaVersionDetector: Erkennt Java-Installation

3. **UI Layer** (`ui/`)
   - ViewModel: Zentrale State-Verwaltung
   - Screens: Individuelle UI-Bildschirme
   - Components: Wiederverwendbare UI-Komponenten
   - Navigation: Screen-Routing

## Build und Ausführung

### Voraussetzungen

- Java 11+ oder neuer
- Gradle 8.0+

### Bauen

```bash
./gradlew build
```

### Ausführen

```bash
./gradlew composeApp:run
```

### Distributieren

```bash
# DMG (macOS)
./gradlew composeApp:packageDistributionForCurrentOS

# MSI (Windows)
./gradlew composeApp:packageMsi

# DEB (Linux)
./gradlew composeApp:packageDeb
```

## Verwendung

### Erste Schritte

1. **Einstellungen konfigurieren**
   - Navigiere zu "Settings"
   - Gib das Minecraft-Spielverzeichnis an
   - Passe JVM-Argumente und Memory an

2. **Spielerprofil erstellen**
   - Gehe zu "Profiles"
   - Gib einen Spielernamen ein
   - Klicke "Create Profile"

3. **Version wählen**
   - Wähle eine Minecraft-Version aus dem Dropdown
   - Oder navigiere zu "Version Selection" für alle Versionen

4. **Minecraft starten**
   - Stelle sicher, dass ein Gameplay-Verzeichnis konfiguriert ist
   - Klicke den "LAUNCH" Button
   - Der Launcher wird Minecraft mit den gewählten Einstellungen starten

## Zukünftige Verbesserungen

- [ ] Integration mit Mojang API für Versionsmanagement
- [ ] Microsoft Account-Authentifizierung
- [ ] Mod-Manager Integration
- [ ] News/Updates Feed
- [ ] Custom Launcher Themes
- [ ] Game Stats und History
- [ ] Cloud-Speicher für Profile

## Lizenz

Dieses Projekt ist Teil des SuperSMP-Projekts.

## Support

Für Probleme oder Feature-Anfragen bitte ein Issue erstellen oder den Support kontaktieren.

