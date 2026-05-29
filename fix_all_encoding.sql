-- Полное исправление кодировки
-- Обновление существующих пользователей с правильной кодировкой UTF-8

-- Обновление администратора
UPDATE users 
SET firstname = 'Алика', lastname = 'Богус'
WHERE email = 'admin@example.com';

-- Обновление обычного пользователя
UPDATE users 
SET firstname = 'Иван', lastname = 'Петров'
WHERE email = 'user@example.com';

-- Проверка результата
SELECT id, email, firstname, lastname, role FROM users ORDER BY id;
