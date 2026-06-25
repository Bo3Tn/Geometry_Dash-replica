# Compiles and runs the Geometry Dash JavaFX project without Maven/Gradle.
#
# By default this looks for the JavaFX SDK already on this machine at
# C:\Users\Legion 5\Downloads\openjfx-26.0.1_windows-x64_bin-sdk\javafx-sdk-26.0.1
# If you move the SDK, set $env:JAVAFX_HOME to its folder (the one containing
# a "lib" subfolder) before running this script, e.g.:
#   $env:JAVAFX_HOME = "C:\path\to\javafx-sdk-26.0.1"
#   .\run.ps1

param(
    [string]$JavaFxHome = $(if ($env:JAVAFX_HOME) { $env:JAVAFX_HOME } else { "C:\Users\Legion 5\Downloads\openjfx-26.0.1_windows-x64_bin-sdk\javafx-sdk-26.0.1" })
)

$javaFxLib = Join-Path $JavaFxHome "lib"
$srcDir = Join-Path $PSScriptRoot "src"
$outDir = Join-Path $PSScriptRoot "out"

if (-not (Test-Path $javaFxLib)) {
    Write-Error "JavaFX 'lib' folder not found at '$javaFxLib'. Set `$env:JAVAFX_HOME to your JavaFX SDK folder or pass -JavaFxHome."
    exit 1
}

if (-not (Test-Path $outDir)) {
    New-Item -ItemType Directory -Path $outDir | Out-Null
}

$sources = Get-ChildItem -Path $srcDir -Recurse -Filter "*.java" | ForEach-Object { $_.FullName }

Write-Host "Compiling $($sources.Count) source files..."
& javac --module-path "$javaFxLib" --add-modules javafx.controls -d "$outDir" $sources
if ($LASTEXITCODE -ne 0) {
    Write-Error "Compilation failed."
    exit $LASTEXITCODE
}

Write-Host "Running..."
& java --module-path "$javaFxLib" --add-modules javafx.controls -cp "$outDir" geometrydash.Main
