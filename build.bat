@echo off
chcp 65001 >nul
cd /d "%~dp0"

echo ========================================
echo СБОРКА ПРОЕКТА
echo ========================================
echo.

maven\apache-maven-3.9.9\bin\mvn.cmd clean package -DskipTests

if %ERRORLEVEL% EQU 0 (
    echo.
    echo ========================================
    echo СБОРКА УСПЕШНА!
    echo ========================================
    echo.
    echo JAR файл: target\warehouse-management-system-1.0.0.jar
    echo.
) else (
    echo.
    echo ========================================
    echo ОШИБКА СБОРКИ!
    echo ========================================
    echo.
)

pause
