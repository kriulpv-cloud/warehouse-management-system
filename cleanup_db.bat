@echo off
chcp 65001 >nul
echo ========================================
echo Удаление битых записей документов
echo ========================================
echo.

REM Проверяем наличие psql
where psql >nul 2>&1
if %ERRORLEVEL% EQU 0 (
    echo PostgreSQL найден, выполняем SQL...
    set PGPASSWORD=postgres
    psql -U postgres -d warehouse_db -f delete_broken_docs.sql
    echo.
    echo Готово!
) else (
    echo PostgreSQL не найден в PATH.
    echo.
    echo Выполните SQL вручную:
    echo 1. Откройте pgAdmin или другой клиент PostgreSQL
    echo 2. Подключитесь к базе warehouse_db
    echo 3. Выполните команду:
    echo.
    echo    DELETE FROM documents WHERE id BETWEEN 7 AND 15;
    echo.
    echo Или найдите psql.exe и добавьте его в PATH
)

pause
