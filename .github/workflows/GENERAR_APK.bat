@echo off
title Generar APK - Control Clientes Offline
cd /d "%~dp0"
echo ==========================================
echo   CONTROL CLIENTES OFFLINE - GENERAR APK
echo ==========================================
echo.

where java >nul 2>nul
if errorlevel 1 (
  echo ERROR: Java JDK no esta instalado o no esta en PATH.
  echo Instala Java JDK 17 y vuelve a ejecutar este archivo.
  pause
  exit /b 1
)

where gradle >nul 2>nul
if errorlevel 1 (
  echo ERROR: Gradle no esta instalado o no esta en PATH.
  echo Opcion sin Android Studio:
  echo 1. Instala Gradle.
  echo 2. Instala Android SDK Command-line Tools.
  echo 3. Configura ANDROID_HOME.
  pause
  exit /b 1
)

if "%ANDROID_HOME%"=="" (
  echo ADVERTENCIA: ANDROID_HOME no esta configurado.
  echo Si falla la compilacion, configura ANDROID_HOME con la ruta del Android SDK.
  echo.
)

echo Compilando APK...
gradle assembleDebug

if errorlevel 1 (
  echo.
  echo ERROR: No se pudo generar la APK.
  echo Revisa que tengas Android SDK instalado y configurado.
  pause
  exit /b 1
)

echo.
echo APK generada correctamente:
echo app\build\outputs\apk\debug\app-debug.apk
echo.
pause
