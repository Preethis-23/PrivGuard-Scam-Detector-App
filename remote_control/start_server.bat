# Start Remote Control Server

@echo off
cls
echo ========================================
echo Starting Remote Control Server
echo ========================================
echo.

REM Check if ADB is available
set ADB_PATH=%LOCALAPPDATA%\Android\Sdk\platform-tools\adb.exe

if not exist "%ADB_PATH%" (
    echo [WARNING] ADB not found at: %ADB_PATH%
    echo Please install Android SDK Platform Tools
    echo.
)

REM Check connected devices
echo Checking for connected devices...
"%ADB_PATH%" devices
echo.

echo Starting Flask server...
echo.
echo ========================================
echo Open your browser to:
echo http://localhost:5000
echo ========================================
echo.
echo Press Ctrl+C to stop the server
echo.

python server.py

pause
