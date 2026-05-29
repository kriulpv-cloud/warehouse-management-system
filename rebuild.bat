@echo off
chcp 65001 >nul
cd /d "%~dp0"
echo Building project...
call mvn clean package -DskipTests
if %ERRORLEVEL% EQU 0 (
    echo Build successful!
) else (
    echo Build failed!
)
pause
