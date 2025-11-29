# Remote Control Server Setup

@echo off
echo ========================================
echo Remote Control Server Setup
echo ========================================
echo.

REM Check if Python is installed
python --version >nul 2>&1
if errorlevel 1 (
    echo [ERROR] Python is not installed!
    echo Please install Python 3.8+ from https://www.python.org/downloads/
    pause
    exit /b 1
)

echo [OK] Python found
echo.

REM Install dependencies
echo Installing Flask web server...
pip install -r requirements.txt

if errorlevel 1 (
    echo.
    echo [ERROR] Failed to install dependencies
    pause
    exit /b 1
)

echo.
echo ========================================
echo Setup Complete!
echo ========================================
echo.
echo Next steps:
echo 1. Connect your Android device(s) via USB
echo 2. Enable USB debugging on the device(s)
echo 3. Run: start_server.bat
echo.
pause
