# Running the Android App in VS Code

## Prerequisites

1. **Java JDK 17** - Already required for the project
2. **Android SDK** - Install Android Studio or use command-line tools
3. **Android Emulator or Physical Device**
4. **VS Code Extensions** - Install recommended extensions when prompted

## Recommended VS Code Extensions

VS Code will prompt you to install these extensions. Click "Install" when prompted:

```vscode-extensions
vscjava.vscode-java-pack,vscjava.vscode-gradle,mathiasfrohlich.kotlin,redhat.java
```

Or install manually:
- Extension Pack for Java (vscjava.vscode-java-pack)
- Gradle for Java (vscjava.vscode-gradle)
- Kotlin Language (mathiasfrohlich.kotlin)
- Language Support for Java by Red Hat (redhat.java)

## Quick Start

### 1. Build the Project

Press `Ctrl+Shift+B` (or `Cmd+Shift+B` on Mac) to run the default build task, or:

**Via Command Palette (Ctrl+Shift+P):**
- Type: `Tasks: Run Build Task`
- Select: `Build Android App (Debug)`

**Via Terminal:**
```powershell
.\gradlew.bat assembleDebug
```

### 2. Connect a Device

**Option A: Physical Device**
1. Enable USB Debugging on your Android device
2. Connect via USB
3. Run: `Tasks: Run Task` → `List Android Devices` to verify

**Option B: Android Emulator**
1. Start your emulator from Android Studio's Device Manager
2. Or use command line: `emulator -avd <your_avd_name>`

### 3. Install and Run the App

**Via Tasks (Recommended):**
- Press `Ctrl+Shift+P`
- Type: `Tasks: Run Task`
- Select: `Build and Install on Device`

**Via Terminal:**
```powershell
.\gradlew.bat installDebug
```

The app will be installed on your device/emulator and you can launch it manually.

## Available Tasks

Access via `Ctrl+Shift+P` → `Tasks: Run Task`:

- **Build Android App (Debug)** - Compile the debug APK
- **Clean Build** - Clean the project
- **Build and Install on Device** - Build and install on connected device
- **Gradle Sync** - Refresh Gradle dependencies
- **List Android Devices** - Show connected devices
- **Start Android Logcat** - View real-time logs from the app

## Viewing Logs

To see app logs in real-time:
1. Run task: `Start Android Logcat`
2. This will show logs from the Leak Shield app services

Or use terminal:
```powershell
adb logcat -s DataLeakAccService:* DataLeakVpnService:* AndroidRuntime:E
```

## Project Structure

```
AppDataLeakageDetect/
├── app/
│   ├── src/main/
│   │   ├── java/com/example/dataleakprevent/
│   │   │   ├── MainActivity.kt
│   │   │   ├── DataLeakAccessibilityService.kt
│   │   │   ├── DataLeakVpnService.kt
│   │   │   └── ... (other Kotlin files)
│   │   ├── res/
│   │   └── AndroidManifest.xml
│   └── build.gradle
└── build.gradle
```

## Troubleshooting

### Gradle Build Fails
- Ensure Java JDK 17 is installed: `java -version`
- Run: `Tasks: Run Task` → `Gradle Sync`

### Device Not Detected
- Check USB debugging is enabled
- Run: `adb devices`
- Try: `adb kill-server` then `adb start-server`

### App Won't Install
- Uninstall old version: `adb uninstall com.example.dataleakprevent`
- Clean build: `Tasks: Run Task` → `Clean Build`
- Build again: `Ctrl+Shift+B`

### Kotlin/Java Errors
- Wait for VS Code to finish indexing (check bottom status bar)
- Reload window: `Ctrl+Shift+P` → `Developer: Reload Window`

## Building APK for Distribution

**Debug APK:**
```powershell
.\gradlew.bat assembleDebug
```
Output: `app/build/outputs/apk/debug/app-debug.apk`

**Release APK (unsigned):**
```powershell
.\gradlew.bat assembleRelease
```
Output: `app/build/outputs/apk/release/app-release-unsigned.apk`

## Next Steps

1. Install recommended extensions (VS Code will prompt you)
2. Wait for Gradle sync to complete (watch status bar)
3. Press `Ctrl+Shift+B` to build
4. Connect device/emulator
5. Run task: `Build and Install on Device`
6. Launch the app manually on your device

For more details, see the main SETUP_GUIDE.md file.
