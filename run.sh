#!/bin/bash
# Script para ejecutar Sisnom Android en Linux/Mac

echo "========================================"
echo "   SISNOM ANDROID - CONTROL SCRIPT"
echo "========================================"
echo ""

while true; do
    echo ""
    echo "Selecciona una opcion:"
    echo "1 - Limpiar cache y compilar (clean build)"
    echo "2 - Compilar e instalar en emulador (debug)"
    echo "3 - Ver logs en tiempo real (logcat)"
    echo "4 - Listar dispositivos"
    echo "5 - Abrir emulador SisnomAVD"
    echo "6 - Instalar APK debug"
    echo "7 - Lanzar aplicacion"
    echo "8 - Desinstalar aplicacion"
    echo "9 - Abrir Android Studio"
    echo "10 - Salir"
    echo ""

    read -p "Ingresa el numero de la opcion: " opcion

    case $opcion in
        1)
            echo ""
            echo "Limpiando cache y compilando..."
            ./gradlew clean build
            read -p "Presiona Enter para continuar..."
            ;;
        2)
            echo ""
            echo "Compilando e instalando en emulador..."
            ./gradlew installDebug
            echo ""
            echo "Instalacion completada!"
            read -p "Presiona Enter para continuar..."
            ;;
        3)
            echo ""
            echo "Mostrando logs (Ctrl+C para salir)..."
            adb logcat
            ;;
        4)
            echo ""
            echo "Dispositivos disponibles:"
            adb devices
            read -p "Presiona Enter para continuar..."
            ;;
        5)
            echo ""
            echo "Abriendo emulador SisnomAVD..."
            emulator -avd SisnomAVD &
            ;;
        6)
            echo ""
            echo "Instalando APK debug..."
            adb install app/build/outputs/apk/debug/app-debug.apk
            read -p "Presiona Enter para continuar..."
            ;;
        7)
            echo ""
            echo "Lanzando aplicacion..."
            adb shell am start -n com.sisnom/.ui.activity.MainActivity
            read -p "Presiona Enter para continuar..."
            ;;
        8)
            echo ""
            echo "Desinstalando aplicacion..."
            adb uninstall com.sisnom
            read -p "Presiona Enter para continuar..."
            ;;
        9)
            echo ""
            echo "Abriendo Android Studio..."
            open -a "Android Studio" .
            ;;
        10)
            echo ""
            echo "Saliendo..."
            exit 0
            ;;
        *)
            echo "Opcion invalida"
            ;;
    esac
done
