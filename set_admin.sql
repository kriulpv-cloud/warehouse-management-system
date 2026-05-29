-- Назначить роль ADMIN первому зарегистрированному пользователю
UPDATE users SET role = 'ADMIN' WHERE id = 1;

-- Или назначить по email (замените на свой email)
-- UPDATE users SET role = 'ADMIN' WHERE email = 'admin@example.com';

-- Проверить пользователей
SELECT id, first_name, last_name, email, role FROM users;
