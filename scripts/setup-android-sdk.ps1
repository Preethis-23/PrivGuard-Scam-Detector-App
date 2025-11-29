param(
    [string]$SdkRoot = "C:\\Android\\sdk",
    [string]$BuildToolsVersion = "34.0.0",
    [string]$PlatformVersion = "android-34"
)

$cliZipUrl = "https://dl.google.com/android/repository/commandlinetools-win-9477386_latest.zip"
$tempDir = Join-Path -Path $env:TEMP -ChildPath "android-cli-tools"
$zipPath = Join-Path -Path $tempDir -ChildPath "commandlinetools.zip"

Write-Host "Installing Android SDK tools under $SdkRoot" -ForegroundColor Cyan

New-Item -ItemType Directory -Path $SdkRoot -Force | Out-Null
New-Item -ItemType Directory -Path $tempDir -Force | Out-Null

if (-Not (Test-Path $zipPath)) {
    Write-Host "Downloading command-line tools..." -ForegroundColor Cyan
    try {
        Invoke-WebRequest -Uri $cliZipUrl -OutFile $zipPath -UseBasicParsing
    } catch {
        Write-Error "Failed to download Android command-line tools: $_"
        exit 1
    }
} else {
    Write-Host "Using cached command-line tools archive at $zipPath" -ForegroundColor Yellow
}

Write-Host "Extracting tools..." -ForegroundColor Cyan
Expand-Archive -Path $zipPath -DestinationPath $tempDir -Force
$toolsSource = Join-Path $tempDir "cmdline-tools"
$destTools = Join-Path $SdkRoot "cmdline-tools\\latest"

if (Test-Path $destTools) {
    Write-Host "Removing existing cmdline-tools at $destTools" -ForegroundColor Yellow
    Remove-Item $destTools -Recurse -Force
}

New-Item -ItemType Directory -Path (Split-Path $destTools) -Force | Out-Null
Move-Item -Path (Join-Path $toolsSource "cmdline-tools") -Destination $destTools

$env:ANDROID_SDK_ROOT = $SdkRoot
$env:PATH = "$destTools\bin;$SdkRoot\platform-tools;" + $env:PATH

Write-Host "Installing platform tools, build tools $BuildToolsVersion, and platform $PlatformVersion" -ForegroundColor Cyan
$sdkManager = "sdkmanager.bat"

try {
    & $sdkManager --sdk_root=$SdkRoot --install "platform-tools" "build-tools;$BuildToolsVersion" "platforms;$PlatformVersion" "extras;google;usb_driver"
} catch {
    Write-Error "sdkmanager installation failed: $_"
    exit 1
}

Write-Host "Accepting SDK licenses..." -ForegroundColor Cyan
try {
    yes | & $sdkManager --sdk_root=$SdkRoot --licenses > $null
} catch {
    Write-Warning "Automatic license acceptance failed. Run 'sdkmanager --sdk_root=$SdkRoot --licenses' manually."
}

Write-Host "Updating user environment variables..." -ForegroundColor Cyan
[Environment]::SetEnvironmentVariable("ANDROID_SDK_ROOT", $SdkRoot, "User")
[Environment]::SetEnvironmentVariable("ANDROID_HOME", $SdkRoot, "User")

$currentPath = [Environment]::GetEnvironmentVariable("Path", "User")
$pathsToAdd = @("$SdkRoot\platform-tools", "$SdkRoot\cmdline-tools\latest\bin", "$SdkRoot\emulator", "$SdkRoot\build-tools\$BuildToolsVersion")
foreach ($path in $pathsToAdd) {
    if (-not ($currentPath -split ';' | Where-Object { $_ -eq $path })) {
        $currentPath = if ($currentPath) { "$currentPath;$path" } else { $path }
    }
}
[Environment]::SetEnvironmentVariable("Path", $currentPath, "User")

Write-Host "Android SDK setup complete. Restart VS Code or your terminal to use the updated PATH." -ForegroundColor Green
