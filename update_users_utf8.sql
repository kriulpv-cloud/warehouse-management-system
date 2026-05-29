-- бновление пользователей с правильной кодировкой
UPDATE users SET firstname = 'лика', lastname = 'огус' WHERE email = 'admin@example.com';
UPDATE users SET firstname = 'ван', lastname = 'етров' WHERE email = 'user@example.com';
SELECT id, email, firstname, lastname, role FROM users ORDER BY id;