@echo off
REM Script para ejecutar Sisnom Android en Windows

setlocal enabledelayedexpansion

echo ========================================
echo   SISNOM ANDROID - CONTROL SCRIPT
echo ========================================
echo.

:menu
echo.
echo Selecciona una opcion:
echo 1 - Limpiar cache y compilar (clean build)
echo 2 - Compilar y instalar en emulador (debug)
echo 3 - Ver logs en tiempo real (logcat)
echo 4 - Listar dispositivos
echo 5 - Abrir emulador SisnomAVD
echo 6 - Instalar APK debug
echo 7 - Lanzar aplicacion
echo 8 - Desinstalar aplicacion
echo 9 - Abrir Android Studio
echo 10 - Salir
echo.

set /p opcion="Ingresa el numero de la opcion: "

if "%opcion%"=="1" goto clean_build
if "%opcion%"=="2" goto install_debug
if "%opcion%"=="3" goto logcat
if "%opcion%"=="4" goto list_devices
if "%opcion%"=="5" goto open_emulator
if "%opcion%"=="6" goto install_apk
if "%opcion%"=="7" goto launch_app
if "%opcion%"=="8" goto uninstall
if "%opcion%"=="9" goto studio
if "%opcion%"=="10" goto end

echo Opcion invalida
goto menu

:clean_build
echo.
echo Limpiando cache y compilando...
call gradlew clean build
pause
goto menu

:install_debug
echo.
echo Compilando e instalando en emulador...
call gradlew installDebug
echo.
echo Instalacion completada!
pause
goto menu

:logcat
echo.
echo Mostrando logs (Ctrl+C para salir)...
adb logcat
pause
goto menu

:list_devices
echo.
echo Dispositivos disponibles:
adb devices
pause
goto menu

:open_emulator
echo.
echo Abriendo emulador SisnomAVD...
start emulator -avd SisnomAVD
goto menu

:install_apk
echo.
echo Instalando APK debug...
adb install app/build/outputs/apk/debug/app-debug.apk
pause
goto menu

:launch_app
echo.
echo Lanzando aplicacion...
adb shell am start -n com.sisnom/.ui.activity.MainActivity
pause
goto menu

:uninstall
echo.
echo Desinstalando aplicacion...
adb uninstall com.sisnom
pause
goto menu

:studio
echo.
echo Abriendo Android Studio...
start "" "C:\Program Files\Android\Android Studio\bin\studio64.exe" .
goto end

:end
echo.
echo Saliendo...
pause
