@echo off
setlocal enabledelayedexpansion

echo ========================================
echo Haiku Client Auto-Build Script
echo ========================================
echo.

set "PROJECT_DIR=%~dp0"
set "JAVA8_URL=https://github.com/adoptium/temurin8-binaries/releases/download/jdk8u402-b06/OpenJDK8U-jdk_x64_windows_hotspot_8u402b06.zip"
set "GRADLE_URL=https://services.gradle.org/distributions/gradle-6.8-bin.zip"
set "TOOLS_DIR=%USERPROFILE%\haiku-tools"
set "JDK_DIR=%TOOLS_DIR%\jdk8"
set "GRADLE_DIR=%TOOLS_DIR%\gradle-6.8"

cd /d "%PROJECT_DIR%"

:: 1. Install JDK 8 if missing
echo [1/4] Checking Java 8...
if not exist "%JDK_DIR%\bin\javac.exe" (
    echo Java 8 not found. Downloading Adoptium OpenJDK 8...
    if not exist "%TOOLS_DIR%" mkdir "%TOOLS_DIR%"
    powershell -Command "Invoke-WebRequest -Uri '%JAVA8_URL%' -OutFile '%TOOLS_DIR%\jdk8.zip'"
    echo Extracting JDK 8...
    powershell -Command "Expand-Archive -Path '%TOOLS_DIR%\jdk8.zip' -DestinationPath '%TOOLS_DIR%' -Force"
    ren "%TOOLS_DIR%\jdk-8u*" jdk8 2>nul
    del "%TOOLS_DIR%\jdk8.zip" 2>nul
) else (
    echo Java 8 found at %JDK_DIR%
)

:: 2. Install Gradle if missing
echo.
echo [2/4] Checking Gradle...
if not exist "%GRADLE_DIR%\bin\gradle.bat" (
    echo Gradle not found. Downloading Gradle 6.8...
    powershell -Command "Invoke-WebRequest -Uri '%GRADLE_URL%' -OutFile '%TOOLS_DIR%\gradle.zip'"
    echo Extracting Gradle...
    powershell -Command "Expand-Archive -Path '%TOOLS_DIR%\gradle.zip' -DestinationPath '%TOOLS_DIR%' -Force"
    del "%TOOLS_DIR%\gradle.zip" 2>nul
) else (
    echo Gradle found at %GRADLE_DIR%
)

:: 3. Set environment variables
echo.
echo [3/4] Setting environment variables...
setx JAVA_HOME "%JDK_DIR%" /M >nul 2>&1 || setx JAVA_HOME "%JDK_DIR%" >nul 2>&1
setx GRADLE_HOME "%GRADLE_DIR%" /M >nul 2>&1 || setx GRADLE_HOME "%GRADLE_DIR%" >nul 2>&1
setx PATH "%PATH%;%JDK_DIR%\bin;%GRADLE_DIR%\bin" /M >nul 2>&1 || setx PATH "%PATH%;%JDK_DIR%\bin;%GRADLE_DIR%\bin" >nul 2>&1
set "JAVA_HOME=%JDK_DIR%"
set "GRADLE_HOME=%GRADLE_DIR%"
set "PATH=%PATH%;%JDK_DIR%\bin;%GRADLE_DIR%\bin"
echo Environment variables set.

:: 4. Build
echo.
echo [4/4] Building Haiku Client...
"%GRADLE_DIR%\bin\gradle.bat" build

if exist "%PROJECT_DIR%\build\libs\haiku-client-1.0.0.jar" (
    echo.
    echo ========================================
    echo BUILD SUCCESSFUL
    echo JAR: %PROJECT_DIR%\build\libs\haiku-client-1.0.0.jar
    echo ========================================
) else (
    echo.
    echo ========================================
    echo BUILD FAILED - check errors above
    echo ========================================
)

pause
