@echo off
chcp 65001 >nul
cd /d "%~dp0"

echo ========================================
echo Компиляция ExcelGenerationServiceImpl
echo ========================================

REM Создаем временную директорию
if not exist "temp_compile" mkdir temp_compile
cd temp_compile

REM Извлекаем весь JAR
echo Извлечение JAR...
jar xf ..\target\warehouse-management-system-1.0.0.jar

REM Компилируем ExcelGenerationServiceImpl напрямую в BOOT-INF\classes
echo Компиляция ExcelGenerationServiceImpl.java...
javac -encoding UTF-8 ^
  -cp "BOOT-INF\classes;BOOT-INF\lib\*" ^
  -d BOOT-INF\classes ^
  ..\src\main\java\com\example\website\services\ExcelGenerationServiceImpl.java

if %ERRORLEVEL% NEQ 0 (
    echo ОШИБКА: Компиляция не удалась!
    cd ..
    rmdir /S /Q temp_compile
    pause
    exit /b 1
)

echo Компиляция успешна!

REM Пересоздаем JAR с новым классом
echo Создание нового JAR...
jar cfm ..\target\warehouse-management-system-1.0.0.jar.new META-INF\MANIFEST.MF .

if %ERRORLEVEL% EQU 0 (
    cd ..
    move /Y target\warehouse-management-system-1.0.0.jar target\warehouse-management-system-1.0.0.jar.backup
    move /Y target\warehouse-management-system-1.0.0.jar.new target\warehouse-management-system-1.0.0.jar
    echo Очистка...
    rmdir /S /Q temp_compile
    echo ========================================
    echo ГОТОВО! ExcelGenerationServiceImpl обновлен
    echo ========================================
) else (
    cd ..
    rmdir /S /Q temp_compile
    echo ОШИБКА при создании JAR!
)

pause
