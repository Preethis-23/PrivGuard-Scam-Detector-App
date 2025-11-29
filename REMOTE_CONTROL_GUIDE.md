# 🎯 QUICK START - Remote Control Installation

## What I Built For You

✅ **Web dashboard** to control multiple phones from your laptop browser  
✅ **Zero manual work** - Click buttons, leaks happen automatically  
✅ **Bulk actions** - Trigger all leak types on multiple devices at once  
✅ **Simple setup** - Just 3 commands below  

---

## Installation (5 minutes total)

### 1️⃣ Install Python Dependencies (30 seconds)

```powershell
cd C:\Users\preethis\PycharmProjects\AppDataLeakageDetect\remote_control
.\setup.bat
```

**Press Enter when prompted.** This installs Flask web server.

---

### 2️⃣ Install Updated Leaky App (1 minute)

Connect your phone via USB, then:

```powershell
cd C:\Users\preethis\PycharmProjects\AppDataLeakageDetect
adb install -r leakyapp\build\outputs\apk\debug\leakyapp-debug.apk
```

✅ **Already built!** The APK is ready at `leakyapp\build\outputs\apk\debug\leakyapp-debug.apk`

**For multiple devices:**
```powershell
# List devices first
adb devices

# Install on each device
adb -s <device_id> install -r leakyapp\build\outputs\apk\debug\leakyapp-debug.apk
```

---

### 3️⃣ Start the Server (10 seconds)

```powershell
cd C:\Users\preethis\PycharmProjects\AppDataLeakageDetect\remote_control
.\start_server.bat
```

---

### 4️⃣ Open Dashboard

**Browser:** http://localhost:5000

You'll see:
- All connected Android devices
- Buttons to trigger leaks remotely
- Bulk action controls

---

## How to Use

### Single Device
Click any button on a device card:
- **📍 Send Location** → GPS leak
- **📋 Send Clipboard** → Clipboard leak  
- **🖼️ Upload Media** → Photo/video upload (set count)

### Multiple Devices
1. Check boxes on devices you want to control
2. Use **Bulk Actions** section:
   - Send location to all
   - Send clipboard to all
   - Upload media from all
   - **🔥 Trigger ALL Leaks** (location + clipboard + media on all selected devices)

---

## What Happens

```
You click "Send Location" → Server sends ADB command → Leaky app triggers → Monitor app detects it
```

**No touching the phone needed!** 🎉

---

## Your Work Summary

| Task | Your Effort | Time |
|------|-------------|------|
| Run `setup.bat` | Double-click file | 30s |
| Install APK on device(s) | One `adb install` command per device | 1 min |
| Start server | Double-click `start_server.bat` | 10s |
| Open browser | Visit http://localhost:5000 | 5s |
| **Total** | **4 commands** | **~2 minutes** |

---

## Future Use (Every Time)

```powershell
# 1. Connect phone(s) via USB
# 2. Start server
cd remote_control
.\start_server.bat

# 3. Open http://localhost:5000
# 4. Click buttons! 🚀
```

---

## Troubleshooting

**"No devices connected"**  
→ Run `adb devices` - accept USB debugging on phone

**"Module flask not found"**  
→ Run `setup.bat` again

**Server won't start**  
→ Check if Python installed: `python --version`  
→ Install from https://www.python.org/downloads/

---

## File Locations

- **Server code**: `remote_control/server.py`
- **Web UI**: `remote_control/templates/dashboard.html`
- **APK**: `leakyapp/build/outputs/apk/debug/leakyapp-debug.apk` ✅ READY
- **Docs**: `remote_control/README.md` (detailed guide)

---

**Ready to test!** Just follow steps 1-4 above. 🎯
