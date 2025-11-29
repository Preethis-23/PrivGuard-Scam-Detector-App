# Test Remote Control - Verify Everything Works

@echo off
cls
echo ========================================
echo Remote Control System Test
echo ========================================
echo.

echo Step 1: Checking Python installation...
python --version >nul 2>&1
if errorlevel 1 (
    echo [FAIL] Python not found
    echo Install from: https://www.python.org/downloads/
    pause
    exit /b 1
)
echo [OK] Python found
echo.

echo Step 2: Checking Flask installation...
python -c "import flask" >nul 2>&1
if errorlevel 1 (
    echo [FAIL] Flask not installed
    echo Run: setup.bat
    pause
    exit /b 1
)
echo [OK] Flask installed
echo.

echo Step 3: Checking ADB...
set ADB_PATH=%LOCALAPPDATA%\Android\Sdk\platform-tools\adb.exe
if not exist "%ADB_PATH%" (
    echo [FAIL] ADB not found at: %ADB_PATH%
    pause
    exit /b 1
)
echo [OK] ADB found
echo.

echo Step 4: Checking connected devices...
"%ADB_PATH%" devices | findstr "device$" >nul
if errorlevel 1 (
    echo [WARN] No devices connected
    echo Connect Android device via USB and enable USB debugging
    echo.
) else (
    echo [OK] Device(s) connected:
    "%ADB_PATH%" devices
    echo.
)

echo Step 5: Checking if leaky app is installed...
"%ADB_PATH%" shell pm list packages | findstr "com.example.leakyapp" >nul
if errorlevel 1 (
    echo [WARN] Leaky app not installed
    echo Run: adb install -r leakyapp\build\outputs\apk\debug\leakyapp-debug.apk
    echo.
) else (
    echo [OK] Leaky app installed
    echo.
)

echo ========================================
echo System Check Complete!
echo ========================================
echo.
echo Next steps:
echo 1. If Flask not installed: Run setup.bat
echo 2. If device not connected: Connect via USB
echo 3. If app not installed: Run the install command above
echo 4. Start server: start_server.bat
echo 5. Open browser: http://localhost:5000
echo.
pause
