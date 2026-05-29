@echo off
chcp 65001 >nul
cd /d "%~dp0"
echo Starting Warehouse Management System...
java -jar target\warehouse-management-system-1.0.0.jar
