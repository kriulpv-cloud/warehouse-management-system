@echo off
chcp 65001 >nul
cd /d "%~dp0"

echo ========================================
echo ПЕРЕСБОРКА И ЗАПУСК ПРИЛОЖЕНИЯ
echo ========================================

echo.
echo [1/3] Остановка текущего приложения...
taskkill /F /FI "WINDOWTITLE eq Warehouse*" 2>nul
timeout /t 2 /nobreak >nul

echo.
echo [2/3] Сборка проекта...
maven\apache-maven-3.9.9\bin\mvn.cmd clean package -DskipTests

if %ERRORLEVEL% NEQ 0 (
    echo.
    echo ОШИБКА: Сборка не удалась!
    pause
    exit /b 1
)

echo.
echo [3/3] Запуск приложения...
start "Warehouse Management System" java -jar target\warehouse-management-system-1.0.0.jar

echo.
echo ========================================
echo ГОТОВО!
echo ========================================
echo.
echo Приложение запускается...
echo Откройте: http://localhost:8080
echo.
echo Для остановки закройте окно "Warehouse Management System"
echo.
pause
