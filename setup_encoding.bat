@echo off
chcp 65001
echo ========================================
echo Настройка кодировки UTF-8 для PostgreSQL
echo ========================================

set PGPASSWORD=postgres
set PGCLIENTENCODING=UTF8

echo.
echo 1. Проверка текущей кодировки базы данных...
"C:\Program Files\PostgreSQL\17\bin\psql.exe" -U postgres -d warehouse_db -c "SHOW SERVER_ENCODING; SHOW CLIENT_ENCODING;"

echo.
echo 2. Установка UTF-8 для базы данных...
"C:\Program Files\PostgreSQL\17\bin\psql.exe" -U postgres -d warehouse_db -c "ALTER DATABASE warehouse_db SET client_encoding TO 'UTF8';"

echo.
echo 3. Обновление данных пользователей...
"C:\Program Files\PostgreSQL\17\bin\psql.exe" -U postgres -d warehouse_db -f update_users_utf8.sql

echo.
echo 4. Проверка результата...
"C:\Program Files\PostgreSQL\17\bin\psql.exe" -U postgres -d warehouse_db -c "SELECT id, email, firstname, lastname, role FROM users ORDER BY id;"

echo.
echo ========================================
echo Готово!
echo ========================================
pause
