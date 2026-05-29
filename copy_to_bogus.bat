@echo off
chcp 65001 >nul

echo ========================================
echo КОПИРОВАНИЕ ПРОЕКТА В ПАПКУ Bogus
echo ========================================
echo.

set SOURCE=%~dp0
set DEST=C:\Users\pavel\Desktop\Bogus\warehouse-management-system

echo Источник: %SOURCE%
echo Назначение: %DEST%
echo.

if not exist "%DEST%" (
    echo Создание папки назначения...
    mkdir "%DEST%"
)

echo Копирование файлов...
xcopy "%SOURCE%*" "%DEST%\" /E /I /H /Y /EXCLUDE:%SOURCE%copy_to_bogus.bat

if %ERRORLEVEL% EQU 0 (
    echo.
    echo ========================================
    echo КОПИРОВАНИЕ ЗАВЕРШЕНО!
    echo ========================================
    echo.
    echo Проект скопирован в:
    echo %DEST%
    echo.
    echo Теперь используйте проект из новой папки!
    echo.
) else (
    echo.
    echo ОШИБКА при копировании!
    echo.
)

pause
