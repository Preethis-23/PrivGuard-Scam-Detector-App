# 🚀 Remote Control Setup Guide

Control multiple Android devices running the Leaky App from your laptop browser!

## ✅ What You'll Get

- **Web Dashboard**: Beautiful interface to control all connected phones
- **Bulk Actions**: Trigger leaks on multiple devices simultaneously
- **Real-time Status**: See which devices are connected
- **Simple Setup**: Just 3 commands to get running

---

## 📋 Prerequisites

1. **Python 3.8+** installed on your laptop
   - Check: Run `python --version` in PowerShell
   - Download from: https://www.python.org/downloads/

2. **Android SDK Platform Tools** (you already have this for ADB)

3. **USB Cable(s)** to connect Android device(s)

4. **USB Debugging** enabled on Android device(s)

---

## 🛠️ Installation Steps

### Step 1: Install Server Dependencies (One-time setup)

Open PowerShell in the `remote_control` folder and run:

```powershell
cd C:\Users\preethis\PycharmProjects\AppDataLeakageDetect\remote_control
.\setup.bat
```

This installs Flask web server (takes ~30 seconds).

---

### Step 2: Build & Install Updated Leaky App

The leaky app now has remote control support. Build and install it:

```powershell
cd C:\Users\preethis\PycharmProjects\AppDataLeakageDetect
.\gradlew.bat :leakyapp:assembleDebug
adb install -r leakyapp\build\outputs\apk\debug\leakyapp-debug.apk
```

**Note**: If you have multiple devices, install on each one:
```powershell
adb -s <device_id> install -r leakyapp\build\outputs\apk\debug\leakyapp-debug.apk
```

---

### Step 3: Start the Server

```powershell
cd C:\Users\preethis\PycharmProjects\AppDataLeakageDetect\remote_control
.\start_server.bat
```

The server will:
- Detect all connected Android devices
- Start web server on http://localhost:5000
- Keep running until you press Ctrl+C

---

### Step 4: Open the Dashboard

1. Open your browser
2. Navigate to: **http://localhost:5000**
3. You'll see all connected devices with control buttons

---

## 🎮 How to Use

### Single Device Control

Each device card has individual buttons:
- **📍 Send Location** - Triggers GPS leak
- **📋 Send Clipboard** - Reads & sends clipboard data
- **🖼️ Upload Media** - Uploads N photos/videos (adjust count)

### Bulk Control (Multiple Devices)

1. **Select devices** using checkboxes at top-right of each card
2. Use **Bulk Actions** section at top:
   - **Send Location (All)** - Location leak on all selected
   - **Send Clipboard (All)** - Clipboard leak on all selected
   - **Upload Media** - Set count, uploads from all selected
   - **🔥 Trigger ALL Leaks** - Runs location + clipboard + media on all

---

## 📱 How It Works

```
[Your Laptop]                    [Android Phone(s)]
                                 
Web Browser ←→ Flask Server ←→ ADB Commands ←→ Leaky App
localhost:5000  Python          USB Cable       BroadcastReceiver
```

1. You click a button in the browser
2. Flask server sends ADB command over USB
3. ADB delivers broadcast intent to leaky app
4. BroadcastReceiver triggers the leak action
5. Monitor app detects and logs the leak

---

## 🔧 Troubleshooting

### "No devices connected"

**Solution:**
1. Check USB cable is connected
2. Run `adb devices` - you should see your device(s)
3. If "unauthorized", accept "Allow USB debugging" on phone
4. Refresh the dashboard (auto-refreshes every 3 seconds)

### "Failed to send command"

**Solution:**
1. Ensure leaky app is installed with remote control support
2. Check logcat: `adb logcat -s RemoteCommandReceiver:D`
3. Reinstall the updated APK

### Python not found

**Solution:**
Install Python 3.8+ from https://www.python.org/downloads/
Make sure to check "Add Python to PATH" during installation

### Server won't start

**Solution:**
1. Check if port 5000 is free: `netstat -ano | findstr :5000`
2. Kill any process using it or change port in `server.py` (line 219)

---

## 📊 Features

✅ **Multi-device support** - Control 1 or 100 devices simultaneously  
✅ **Auto-discovery** - Devices appear automatically when connected  
✅ **Real-time status** - See connection state and command results  
✅ **Individual & bulk actions** - Fine-grained or mass control  
✅ **Beautiful UI** - Modern gradient design, responsive layout  
✅ **Toast notifications** - Instant feedback on every action  
✅ **Zero phone interaction** - Fully remote, no touching devices needed  

---

## 🚫 Stopping the Server

Press **Ctrl+C** in the PowerShell window running the server.

---

## 💡 Pro Tips

1. **Keep server running** - Leave it open in background, just refresh browser
2. **Check monitor app** - Verify leaks are detected in real-time
3. **Logcat monitoring** - Run `adb logcat` in another window to debug
4. **Clipboard testing** - Copy sensitive data on phone, then trigger remotely
5. **Media testing** - Ensure gallery has photos, verify monitor shows uploads

---

## 📁 File Structure

```
remote_control/
├── server.py              # Flask web server
├── templates/
│   └── dashboard.html     # Web UI
├── requirements.txt       # Python dependencies
├── setup.bat             # One-time installation
├── start_server.bat      # Start the server
└── README.md             # This file
```

---

## 🎯 Quick Start Summary

```powershell
# 1. Setup (once)
cd remote_control
.\setup.bat

# 2. Build & install updated leaky app
cd ..
.\gradlew.bat :leakyapp:assembleDebug
adb install -r leakyapp\build\outputs\apk\debug\leakyapp-debug.apk

# 3. Start server
cd remote_control
.\start_server.bat

# 4. Open browser
# http://localhost:5000

# 5. Click buttons to trigger leaks remotely! 🎉
```

---

## ❓ Need Help?

Check these logs:
- **Server logs**: In the PowerShell window
- **Device logs**: `adb logcat -s RemoteCommandReceiver LeakyMainActivity`
- **Monitor logs**: `adb logcat -s LeakyAppBroadcastReceiver`

---

**Enjoy remote leak testing! 🚀**
