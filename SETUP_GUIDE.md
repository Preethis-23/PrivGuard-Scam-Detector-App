# Running the Leak Shield App in Android Studio - Complete Guide

## Prerequisites Installation

### Step 1: Install Java Development Kit (JDK)
1. Download JDK 17 from: https://www.oracle.com/java/technologies/javase/jdk17-archive-downloads.html
2. Run the installer and follow the prompts
3. Verify installation: Open PowerShell and run `java -version`

### Step 2: Download and Install Android Studio
1. Go to: https://developer.android.com/studio
2. Click "Download Android Studio"
3. Run the installer (Android Studio Hedgehog or later recommended)
4. During installation, ensure these are checked:
   - Android SDK
   - Android SDK Platform
   - Android Virtual Device (AVD)
5. Complete the setup wizard

## Opening the Project

### Step 3: Launch Android Studio
1. Open Android Studio
2. If you see the Welcome screen:
   - Click "Open"
   - Navigate to: `C:\Users\preethis\PycharmProjects\AppDataLeakageDetect`
   - Click "OK"

3. If you already have a project open:
   - Go to File > Open
   - Navigate to the project folder
   - Click "OK"

### Step 4: Wait for Gradle Sync
1. Android Studio will automatically detect it's a Gradle project
2. You'll see "Gradle Build Running" at the bottom
3. Wait for the sync to complete (may take 5-10 minutes the first time)
4. If prompted to update Gradle or plugins, click "Update"

### Step 5: Install Required SDK Components
1. If you see any SDK-related errors:
   - Click "Install missing SDK packages" link in the error message
   - OR go to Tools > SDK Manager
   - Ensure these are installed:
     - Android SDK Platform 34
     - Android SDK Build-Tools 34.0.0
     - Android SDK Platform-Tools
     - Android Emulator
   - Click "Apply" and "OK"

## Setting Up a Device

### Option A: Using an Emulator (Virtual Device)

#### Step 6a: Create an Emulator
1. Click the Device Manager icon (phone with Android logo) in the top-right toolbar
2. Click "Create Device"
3. Select a device definition (recommended: Pixel 6)
4. Click "Next"
5. Select a system image:
   - Recommended: API Level 34 (UpsideDownCake)
   - If not downloaded, click the download icon next to it
   - Accept the license and wait for download
6. Click "Next"
7. Keep default settings, click "Finish"

#### Step 7a: Launch the Emulator
1. In Device Manager, click the play button next to your emulator
2. Wait for the emulator to boot (may take 2-3 minutes)
3. You should see the Android home screen

### Option B: Using a Physical Device

#### Step 6b: Enable Developer Options on Your Phone
1. Go to Settings > About Phone
2. Tap "Build Number" 7 times
3. You'll see "You are now a developer"

#### Step 7b: Enable USB Debugging
1. Go to Settings > System > Developer Options
2. Enable "USB Debugging"
3. Connect your phone to the computer via USB
4. Accept the "Allow USB Debugging" prompt on your phone

## Building and Running the App

### Step 8: Build the Project
1. In Android Studio, go to Build > Make Project
2. Wait for the build to complete
3. Check the Build output at the bottom for any errors

### Step 9: Run the App
1. Click the green "Run" button (play icon) in the top toolbar
2. OR press Shift + F10
3. Select your device/emulator from the dropdown
4. Click "OK"
5. The app will install and launch automatically

## Using the App

### Step 10: Grant Permissions

#### Enable Clipboard Monitor:
1. In the app, toggle "Monitor clipboard for sensitive data"
2. Click "Enable" in the dialog
3. You'll be taken to Accessibility Settings
4. Find "Leak shield clipboard monitor"
5. Toggle it ON
6. Accept the warning and click "Allow"
7. Return to the app

#### Enable Network Monitor:
1. Toggle "Monitor network usage for leaks"
2. Click "Enable" in the dialog
3. Accept the VPN connection request
4. Click "OK"
5. The service will start

### Step 11: Test the App
1. Copy some text with an email or phone number to trigger clipboard detection
2. Open other apps to generate network traffic
3. Return to Leak Shield to see detected events
4. Click "Export logs" to share the report

## Troubleshooting

### Gradle Sync Failed
- Go to File > Invalidate Caches > Invalidate and Restart
- Check your internet connection
- Go to File > Settings > Build > Gradle, try "Use Gradle from: wrapper"

### Build Errors
- Check the Build output for specific error messages
- Ensure all SDK components are installed (Tools > SDK Manager)
- Try Build > Clean Project, then Build > Rebuild Project

### App Crashes on Launch
- Check Logcat (bottom panel) for error messages
- Ensure your emulator/device is running API 23 or higher
- Try uninstalling the app and running again

### Emulator Won't Start
- Ensure virtualization is enabled in BIOS (Intel VT-x or AMD-V)
- Go to Tools > SDK Manager > SDK Tools
- Install "Intel x86 Emulator Accelerator (HAXM)" or "Android Emulator Hypervisor Driver"

## Project Structure Overview

```
AppDataLeakageDetect/
├── app/
│   ├── src/main/
│   │   ├── java/com/example/dataleakprevent/
│   │   │   ├── MainActivity.kt                    # Main UI
│   │   │   ├── DataLeakAccessibilityService.kt   # Clipboard monitor
│   │   │   ├── DataLeakVpnService.kt             # Network monitor
│   │   │   ├── AppDatabase.kt                     # Room database
│   │   │   ├── LeakEvent.kt                       # Data model
│   │   │   └── ...
│   │   ├── res/
│   │   │   ├── layout/                            # UI layouts
│   │   │   ├── values/                            # Strings, colors
│   │   │   └── xml/                               # Service configs
│   │   └── AndroidManifest.xml                    # App configuration
│   └── build.gradle                               # App dependencies
├── build.gradle                                   # Project config
└── settings.gradle                                # Project settings
```

## Next Steps

1. Test clipboard monitoring by copying sensitive data
2. Test network monitoring by using other apps
3. Review detected events in the app
4. Customize detection rules in the service files if needed
5. Adjust thresholds in DataLeakVpnService.kt (lines 30-32)
6. Extend regex patterns in DataLeakAccessibilityService.kt (lines 33-36)

## Additional Resources

- Android Developer Documentation: https://developer.android.com/docs
- Kotlin Language Guide: https://kotlinlang.org/docs/home.html
- Room Database: https://developer.android.com/training/data-storage/room
- Accessibility Service: https://developer.android.com/guide/topics/ui/accessibility/service
