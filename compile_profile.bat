@echo off
chcp 65001 >nul
cd /d "%~dp0"

echo Compiling ProfileController...

javac -encoding UTF-8 -cp "target\warehouse-management-system-1.0.0.jar" -d target\classes src\main\java\com\example\website\controllers\ProfileController.java

if %ERRORLEVEL% EQU 0 (
    echo Compilation successful!
    echo Updating JAR file...
    cd target\classes
    jar uf ..\warehouse-management-system-1.0.0.jar com\example\website\controllers\ProfileController.class
    cd ..\..
    echo JAR updated successfully!
) else (
    echo Compilation failed!
)

pause
