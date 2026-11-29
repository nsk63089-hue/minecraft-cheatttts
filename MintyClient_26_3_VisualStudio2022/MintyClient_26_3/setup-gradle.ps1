$ErrorActionPreference = "Stop"

$GradleVersion = "9.8.2"
$InstallRoot = Join-Path $env:LOCALAPPDATA "MintyClient"
$GradleHome = Join-Path $InstallRoot "gradle-$GradleVersion"
$GradleBat = Join-Path $GradleHome "bin\gradle.bat"
$ZipPath = Join-Path $InstallRoot "gradle-$GradleVersion-bin.zip"
$DownloadUrl = "https://services.gradle.org/distributions/gradle-$GradleVersion-bin.zip"

New-Item -ItemType Directory -Force -Path $InstallRoot | Out-Null

if (-not (Test-Path $GradleBat)) {
    Write-Host "Downloading Gradle $GradleVersion..."
    Invoke-WebRequest -Uri $DownloadUrl -OutFile $ZipPath
    Write-Host "Extracting Gradle..."
    Expand-Archive -Path $ZipPath -DestinationPath $InstallRoot -Force
    Remove-Item $ZipPath -Force
}

Push-Location $PSScriptRoot
try {
    Write-Host "Generating the Gradle wrapper..."
    & $GradleBat wrapper --gradle-version $GradleVersion --distribution-type bin
    if ($LASTEXITCODE -ne 0) {
        throw "Gradle wrapper generation failed with exit code $LASTEXITCODE"
    }

    Write-Host "Building MintyClient..."
    & ".\gradlew.bat" build
    if ($LASTEXITCODE -ne 0) {
        throw "Build failed with exit code $LASTEXITCODE"
    }

    Write-Host ""
    Write-Host "Build completed. Check build\libs for the mod JAR."
}
finally {
    Pop-Location
}
