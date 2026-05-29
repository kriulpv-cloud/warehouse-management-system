@echo off
chcp 65001 >nul
cd /d "%~dp0"

echo ========================================
echo Компиляция ProfileController
echo ========================================

REM Создаем временную директорию для классов
if not exist "temp_classes" mkdir temp_classes

REM Извлекаем JAR для получения classpath
echo Извлечение зависимостей...
jar xf target\warehouse-management-system-1.0.0.jar BOOT-INF\lib

REM Компилируем ProfileController с полным classpath
echo Компиляция ProfileController.java...
javac -encoding UTF-8 ^
  -cp "target\warehouse-management-system-1.0.0.jar;BOOT-INF\lib\*" ^
  -d temp_classes ^
  src\main\java\com\example\website\controllers\ProfileController.java

if %ERRORLEVEL% NEQ 0 (
    echo ОШИБКА: Компиляция не удалась!
    pause
    exit /b 1
)

echo Компиляция успешна!

REM Копируем скомпилированный класс в target\classes
echo Копирование класса...
xcopy /Y /I temp_classes\com\example\website\controllers\ProfileController.class target\classes\com\example\website\controllers\

REM Обновляем JAR
echo Обновление JAR файла...
cd target\classes
jar uf ..\warehouse-management-system-1.0.0.jar com\example\website\controllers\ProfileController.class
cd ..\..

REM Очистка
echo Очистка временных файлов...
rmdir /S /Q temp_classes
rmdir /S /Q BOOT-INF

echo ========================================
echo ГОТОВО! ProfileController добавлен в JAR
echo Перезапустите приложение для применения изменений
echo ========================================
pause
