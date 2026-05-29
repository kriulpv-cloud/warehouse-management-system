@echo off
chcp 65001 >nul
cd /d "%~dp0"

echo ========================================
echo Обновление ExcelGenerationService
echo ========================================

REM Проверяем наличие JAR файла
if not exist "target\warehouse-management-system-1.0.0.jar" (
    echo ОШИБКА: JAR файл не найден!
    pause
    exit /b 1
)

REM Создаем временную директорию
if exist "temp_update" rmdir /S /Q temp_update
mkdir temp_update
cd temp_update

echo Извлечение JAR...
jar xf ..\target\warehouse-management-system-1.0.0.jar

REM Компилируем интерфейс и реализацию
echo Компиляция ExcelGenerationService.java...
javac -encoding UTF-8 ^
  -cp "BOOT-INF\classes;BOOT-INF\lib\*" ^
  -d BOOT-INF\classes ^
  ..\src\main\java\com\example\website\services\ExcelGenerationService.java

if %ERRORLEVEL% NEQ 0 (
    echo ОШИБКА: Компиляция интерфейса не удалась!
    cd ..
    rmdir /S /Q temp_update
    pause
    exit /b 1
)

echo Компиляция ExcelGenerationServiceImpl.java...
javac -encoding UTF-8 ^
  -cp "BOOT-INF\classes;BOOT-INF\lib\*" ^
  -d BOOT-INF\classes ^
  ..\src\main\java\com\example\website\services\ExcelGenerationServiceImpl.java

if %ERRORLEVEL% NEQ 0 (
    echo ОШИБКА: Компиляция реализации не удалась!
    cd ..
    rmdir /S /Q temp_update
    pause
    exit /b 1
)

echo Компиляция успешна!

REM Обновляем оба класса в существующем JAR
echo Обновление JAR файла...
jar uf ..\target\warehouse-management-system-1.0.0.jar -C BOOT-INF\classes com\example\website\services\ExcelGenerationService.class
jar uf ..\target\warehouse-management-system-1.0.0.jar -C BOOT-INF\classes com\example\website\services\ExcelGenerationServiceImpl.class

if %ERRORLEVEL% EQU 0 (
    cd ..
    rmdir /S /Q temp_update
    echo ========================================
    echo ГОТОВО! ExcelGenerationService обновлен
    echo ========================================
    echo.
    echo Теперь можно запустить приложение:
    echo .\start.bat
) else (
    cd ..
    rmdir /S /Q temp_update
    echo ОШИБКА при обновлении JAR!
)

pause
