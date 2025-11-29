"""
Remote Control Server for Leaky App
Allows controlling multiple Android devices from a web interface via ADB
"""

from flask import Flask, render_template, request, jsonify
import subprocess
import os
import json
from datetime import datetime

app = Flask(__name__)

# Path to ADB executable
ADB_PATH = os.path.expandvars(r"$env:LOCALAPPDATA\Android\Sdk\platform-tools\adb.exe")

def run_adb_command(command, device_id=None):
    """Execute ADB command and return output"""
    try:
        if device_id:
            cmd = [ADB_PATH, "-s", device_id] + command
        else:
            cmd = [ADB_PATH] + command
        
        result = subprocess.run(
            cmd,
            capture_output=True,
            text=True,
            timeout=10
        )
        return {
            "success": result.returncode == 0,
            "output": result.stdout,
            "error": result.stderr
        }
    except Exception as e:
        return {
            "success": False,
            "error": str(e)
        }

def get_connected_devices():
    """Get list of connected Android devices"""
    result = run_adb_command(["devices", "-l"])
    if not result["success"]:
        return []
    
    devices = []
    lines = result["output"].strip().split('\n')[1:]  # Skip header
    
    for line in lines:
        if line.strip() and 'device' in line:
            parts = line.split()
            device_id = parts[0]
            
            # Get device model
            model_result = run_adb_command(
                ["shell", "getprop", "ro.product.model"],
                device_id
            )
            model = model_result["output"].strip() if model_result["success"] else "Unknown"
            
            devices.append({
                "id": device_id,
                "model": model,
                "status": "connected"
            })
    
    return devices

def trigger_location(device_id):
    """Trigger location send on device"""
    return run_adb_command([
        "shell", "am", "start",
        "-n", "com.example.leakyapp/.LeakyMainActivity",
        "-a", "android.intent.action.MAIN"
    ], device_id)

def trigger_clipboard(device_id):
    """Trigger clipboard read & send on device"""
    # First launch the app
    launch = run_adb_command([
        "shell", "am", "start",
        "-n", "com.example.leakyapp/.LeakyMainActivity"
    ], device_id)
    
    if not launch["success"]:
        return launch
    
    # Wait a bit then simulate click on clipboard button
    import time
    time.sleep(1)
    
    # Click clipboard button coordinates (you may need to adjust these)
    return run_adb_command([
        "shell", "input", "tap", "540", "1400"  # Approximate coordinates
    ], device_id)

def trigger_media(device_id, count):
    """Trigger media upload on device"""
    # Launch app with media count
    return run_adb_command([
        "shell", "am", "start",
        "-n", "com.example.leakyapp/.LeakyMainActivity",
        "-a", "android.intent.action.MAIN",
        "--es", "media_count", str(count)
    ], device_id)

def send_broadcast_command(device_id, action, extras=None):
    """Send broadcast intent to trigger actions"""
    cmd = [
        "shell", "am", "broadcast",
        "-a", action,
        "-n", "com.example.leakyapp/.RemoteCommandReceiver"
    ]
    
    if extras:
        for key, value in extras.items():
            if isinstance(value, int):
                cmd.extend(["--ei", key, str(value)])
            else:
                cmd.extend(["--es", key, str(value)])
    
    return run_adb_command(cmd, device_id)

@app.route('/')
def index():
    """Main dashboard page"""
    return render_template('dashboard.html')

@app.route('/api/devices')
def api_devices():
    """Get connected devices"""
    devices = get_connected_devices()
    return jsonify({
        "success": True,
        "devices": devices,
        "count": len(devices)
    })

@app.route('/api/trigger/location', methods=['POST'])
def api_trigger_location():
    """Trigger location leak"""
    data = request.json
    device_id = data.get('device_id')
    
    if not device_id:
        return jsonify({"success": False, "error": "No device_id provided"})
    
    # Send broadcast to trigger location
    result = send_broadcast_command(
        device_id,
        "com.example.leakyapp.REMOTE_COMMAND",
        {"command": "send_location"}
    )
    
    return jsonify({
        "success": result["success"],
        "message": "Location trigger sent" if result["success"] else "Failed to send command",
        "details": result.get("error", "")
    })

@app.route('/api/trigger/clipboard', methods=['POST'])
def api_trigger_clipboard():
    """Trigger clipboard leak"""
    data = request.json
    device_id = data.get('device_id')
    
    if not device_id:
        return jsonify({"success": False, "error": "No device_id provided"})
    
    result = send_broadcast_command(
        device_id,
        "com.example.leakyapp.REMOTE_COMMAND",
        {"command": "send_clipboard"}
    )
    
    return jsonify({
        "success": result["success"],
        "message": "Clipboard trigger sent" if result["success"] else "Failed to send command",
        "details": result.get("error", "")
    })

@app.route('/api/trigger/media', methods=['POST'])
def api_trigger_media():
    """Trigger media leak"""
    data = request.json
    device_id = data.get('device_id')
    count = data.get('count', 2)
    
    if not device_id:
        return jsonify({"success": False, "error": "No device_id provided"})
    
    result = send_broadcast_command(
        device_id,
        "com.example.leakyapp.REMOTE_COMMAND",
        {"command": "send_media", "count": count}
    )
    
    return jsonify({
        "success": result["success"],
        "message": f"Media upload trigger sent ({count} files)" if result["success"] else "Failed to send command",
        "details": result.get("error", "")
    })

@app.route('/api/trigger/all', methods=['POST'])
def api_trigger_all():
    """Trigger all leak types on selected devices"""
    data = request.json
    device_ids = data.get('device_ids', [])
    media_count = data.get('media_count', 2)
    
    if not device_ids:
        return jsonify({"success": False, "error": "No devices selected"})
    
    results = []
    for device_id in device_ids:
        # Send location
        send_broadcast_command(device_id, "com.example.leakyapp.REMOTE_COMMAND", {"command": "send_location"})
        
        # Send clipboard
        send_broadcast_command(device_id, "com.example.leakyapp.REMOTE_COMMAND", {"command": "send_clipboard"})
        
        # Send media
        send_broadcast_command(device_id, "com.example.leakyapp.REMOTE_COMMAND", {"command": "send_media", "count": media_count})
        
        results.append({
            "device_id": device_id,
            "status": "triggered"
        })
    
    return jsonify({
        "success": True,
        "message": f"All leaks triggered on {len(device_ids)} device(s)",
        "results": results
    })

@app.route('/api/logcat/<device_id>')
def api_logcat(device_id):
    """Get recent logcat from device"""
    result = run_adb_command([
        "logcat", "-d", "-v", "brief", "-s",
        "LeakyMainActivity:D",
        "RemoteCommandReceiver:D"
    ], device_id)
    
    if result["success"]:
        lines = result["output"].split('\n')[-50:]  # Last 50 lines
        return jsonify({
            "success": True,
            "logs": lines
        })
    else:
        return jsonify({
            "success": False,
            "error": result.get("error", "Failed to get logs")
        })

if __name__ == '__main__':
    print("=" * 60)
    print("🚀 Leaky App Remote Control Server")
    print("=" * 60)
    print(f"📱 Connect your Android device(s) via USB")
    print(f"🌐 Open browser: http://localhost:5000")
    print(f"📊 Dashboard will show all connected devices")
    print("=" * 60)
    
    # Check if ADB is available
    if not os.path.exists(ADB_PATH):
        print(f"⚠️  ADB not found at: {ADB_PATH}")
        print("Please install Android SDK Platform Tools")
    else:
        devices = get_connected_devices()
        print(f"✅ Found {len(devices)} connected device(s)")
        for dev in devices:
            print(f"   - {dev['model']} ({dev['id']})")
    
    print("=" * 60)
    app.run(debug=True, host='0.0.0.0', port=5000)
