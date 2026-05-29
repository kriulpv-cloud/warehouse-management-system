@echo off
chcp 65001 >nul

echo ========================================
echo Скачивание Apache Maven
echo ========================================

set MAVEN_VERSION=3.9.9
set MAVEN_URL=https://archive.apache.org/dist/maven/maven-3/%MAVEN_VERSION%/binaries/apache-maven-%MAVEN_VERSION%-bin.zip
set INSTALL_DIR=%CD%\maven
set ZIP_FILE=%CD%\maven.zip

echo Создание директории...
if not exist "%INSTALL_DIR%" mkdir "%INSTALL_DIR%"

echo Скачивание Maven %MAVEN_VERSION%...
powershell -Command "[Net.ServicePointManager]::SecurityProtocol = [Net.SecurityProtocolType]::Tls12; Invoke-WebRequest -Uri '%MAVEN_URL%' -OutFile '%ZIP_FILE%' -UseBasicParsing"

if %ERRORLEVEL% NEQ 0 (
    echo ОШИБКА при скачивании!
    pause
    exit /b 1
)

echo Распаковка Maven...
powershell -Command "Expand-Archive -Path '%ZIP_FILE%' -DestinationPath '%INSTALL_DIR%' -Force"

if %ERRORLEVEL% NEQ 0 (
    echo ОШИБКА при распаковке!
    pause
    exit /b 1
)

echo Очистка...
del "%ZIP_FILE%"

echo ========================================
echo Maven скачан в: %INSTALL_DIR%
echo ========================================

pause
