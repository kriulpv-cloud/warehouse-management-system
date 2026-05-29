@echo off
chcp 65001 >nul
cd /d "%~dp0"

echo ========================================
echo Пересборка проекта с Maven
echo ========================================

REM Устанавливаем путь к Maven
set MAVEN_HOME=%CD%\maven\apache-maven-3.9.9
set PATH=%MAVEN_HOME%\bin;%PATH%

echo Maven Home: %MAVEN_HOME%
echo.

REM Проверяем Maven
call mvn --version
if %ERRORLEVEL% NEQ 0 (
    echo ОШИБКА: Maven не найден!
    pause
    exit /b 1
)

echo.
echo Очистка и сборка проекта...
call mvn clean package -DskipTests

if %ERRORLEVEL% EQU 0 (
    echo ========================================
    echo ГОТОВО! Проект пересобран
    echo ========================================
    echo.
    echo Теперь можно запустить приложение:
    echo .\start.bat
) else (
    echo ОШИБКА при сборке проекта!
)

pause
