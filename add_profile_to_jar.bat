@echo off
chcp 65001 >nul
cd /d "%~dp0"

echo ========================================
echo Добавление ProfileController в JAR
echo ========================================

REM Создаем временную директорию
if not exist "temp_work" mkdir temp_work

REM Извлекаем только BOOT-INF/classes из JAR
echo Извлечение классов из JAR...
cd temp_work
jar xf ..\target\warehouse-management-system-1.0.0.jar BOOT-INF/classes BOOT-INF/lib

REM Компилируем ProfileController
echo Компиляция ProfileController.java...
javac -encoding UTF-8 ^
  -cp "BOOT-INF\classes;BOOT-INF\lib\*" ^
  -d BOOT-INF\classes ^
  ..\src\main\java\com\example\website\controllers\ProfileController.java

if %ERRORLEVEL% NEQ 0 (
    echo ОШИБКА: Компиляция не удалась!
    cd ..
    rmdir /S /Q temp_work
    pause
    exit /b 1
)

echo Компиляция успешна!

REM Обновляем JAR, добавляя только новый класс
echo Обновление JAR файла...
jar uf ..\target\warehouse-management-system-1.0.0.jar -C BOOT-INF\classes com\example\website\controllers\ProfileController.class

if %ERRORLEVEL% EQU 0 (
    cd ..
    rmdir /S /Q temp_work
    echo ========================================
    echo ГОТОВО! ProfileController добавлен в JAR
    echo Теперь можно запустить приложение
    echo ========================================
) else (
    cd ..
    rmdir /S /Q temp_work
    echo ОШИБКА при обновлении JAR!
)

pause
