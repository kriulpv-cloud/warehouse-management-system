-- Исправление имен пользователей
-- Проблема: первые буквы были обрезаны из-за неправильной кодировки

-- Обновление имени администратора
UPDATE users 
SET firstname = 'Алика', lastname = 'Богус'
WHERE email = 'admin@example.com';

-- Обновление имени обычного пользователя
UPDATE users 
SET firstname = 'Иван', lastname = 'Петров'
WHERE email = 'user@example.com';

-- Проверка результата
SELECT id, email, firstname, lastname, role FROM users ORDER BY id;
