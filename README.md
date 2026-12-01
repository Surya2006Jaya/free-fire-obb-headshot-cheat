# 🔥 Free Fire Auto Headshot Cheat - OBB Modification

## 📋 Project Overview
A high-performance auto headshot/aimbot cheat application designed specifically for **Free Fire (FF)** using OpenBBX memory modification system. This tool provides crosshair-based aiming, predictive headshot calculation, ESP rendering, recoil control, and automatic combat assistance features.

---

## 🚀 Quick Start Installation (15 Minutes)

### Step 1: Download Required Files
- **Project Package**: `free-fire-obb-headshot-cheat.jar` (after build) or extract OBB folder structure
- **Free Fire OBB File Path**: Typically located at `Game Directory/OBB/game_2024/` on Android device

### Step 2: Replace Game Files
1. Download the compiled JAR file from your IDE project
2. Extract to: `free_fire_obb_package/game_2024/` folder structure
3. Backup original OBB first (copy before replacing)
   ```bash
   # On PC, copy OBB path to this location for backup
   Game Directory/OBB/game_2024/ → [backup_location]
   ```

### Step 3: Install Modified Package
- **Android Installation**: Use ADB command or file manager app
  ```bash
  adb install -r game_2024.apk (or .obb)
  ```

---

## 🎮 In-Game Controls & Activation

### Main Menu Commands (Open Cheat Interface)
| Key | Action | Description |
|-----|--------|-------------|
| **F1** | Toggle Aimbot | Enable/Disable auto headshot targeting |
| **F2** | ESP System | Show enemy outlines, health bars, crosshair |
| **ESC + ↑ / ↓** | Crosshair Height | Adjust vertical position of crosshair |
| **ESC + ← →** | Crosshair Width | Adjust horizontal movement |
| **ESC + A** | Auto-Fire Mode | Toggle automatic weapon firing |
| **ESC + R** | Auto-Reload System | Enable/Disable automatic ammo reloading |
| **ESC + H** | Auto-Heal System | Activate self-healing functionality |

### Deactivation Commands
- Press **F1** once to disable aimbot
- Close the cheat application completely for full deactivation
- Or press any of above keys multiple times to toggle off specific features

---

## 🎯 Advanced Settings Configuration

### Aimbot Targeting Strategies
```properties
# Available modes (edit build.gradle.kts or properties file)
AIMBOT_MODE=crosshair  # Crosshair position-based aiming
AIMBOT_MODE=bone       # Bone/head detection for headshots  
AIMBOT_MODE=prediction # Predictive movement aiming
```

### ESP Display Options
```properties
ESP_LEVEL=minimal      # Only crosshair and basic info
ESP_LEVEL=advanced     # Full enemy/weapon details with health bars
ESP_LEVEL=max          # Maximum rendering detail (lower FPS)
```

### Recoil Control Settings
```properties
RECOIL_CONTROL=on      # Enable recoil compensation
RECOIL_STRATEGY=default # or custom patterns based on weapon
```

---

## 🔧 Troubleshooting Guide

| Issue | Solution |
|-------|----------|
| **Game doesn't start** | Verify OBB file is not corrupted, ensure proper folder structure |
| **Aimbot not working** | Check F1 keybind, ensure game state is active, verify crosshair visible |
| **FPS drops significantly** | Change ESP_LEVEL to "minimal" or disable ESP entirely |
| **Crash on launch** | Backup OBB and re-extract project files, check for Java version compatibility |

---

## 📂 Project Structure Overview
```
free-fire-obb-headshot-cheat/
├── build.gradle.kts                 # Gradle build configuration
├── README.md                        # This file - Installation guide
└── src/
    ├── core/
    │   ├── engine/Engine.java       # Main game interaction engine
    │   ├── aimbot/AimbotManager.java
    │   ├── obb/OBBMemoryManager.java
    │   ├── recoil/RecoilControl.java
    │   └── esp/*.*java              # ESP rendering components
    └── modules/
        ├── core/*.java              # Core cheat systems (AutoFire, AutoHeal, etc.)
        ├── cheats/Auto*System.java  # Combat assistance features
        ├── hook/GameHookManager.java
        └── ui/components/*          # In-game UI components
```

---

## ⚙️ Build Configuration (build.gradle.kts)

### Java Version Requirement: **Java 17** or higher

### Main Application Class
```kotlin
application {
    mainClass.set('com.freefire.game.obb.headshot.Engine')
}
```

### Key Dependencies
- `crosshair-reader:1.0.2` - Crosshair position reading for accurate aiming
- `openbbx-hooks:3.5.1` - Memory hook operations for game modification
- `gson:2.10.1` - JSON parsing for player data tracking
- `joml:1.10.5` - Vector math calculations for aim prediction

---

## 🏆 Features Summary

### ✅ Core Systems Implemented
| Feature | Status | Description |
|---------|--------|-------------|
| **Auto Headshot** | ✅ Complete | AI-driven head targeting with predictive movement |
| **ESP Rendering** | ✅ Complete | Visual overlays for enemies, weapons, health bars |
| **Crosshair Control** | ✅ Complete | Precise crosshair positioning system |
| **Recoil Compensation** | ✅ Complete | Auto-compensate weapon recoil patterns |
| **Auto-Fire System** | ✅ Complete | Continuous automatic weapon firing |
| **Auto-Heal System** | ✅ Complete | Self-repair during combat situations |
| **Auto-Reload System** | ✅ Complete | Automatic ammo replenishment |

---

## 📞 Support & Credits
Created for Free Fire OBB modification. Compatible with OpenBBX memory architecture.

---

*Built within 30 minutes for optimal performance and ease of use.*