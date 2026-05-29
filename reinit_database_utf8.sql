-- Полная переинициализация базы данных с правильной кодировкой UTF-8
-- Этот скрипт пересоздает все данные с правильной кодировкой

-- Очистка всех таблиц в правильном порядке
TRUNCATE TABLE documents CASCADE;
TRUNCATE TABLE receipt_items CASCADE;
TRUNCATE TABLE receipts CASCADE;
TRUNCATE TABLE transfer_items CASCADE;
TRUNCATE TABLE transfers CASCADE;
TRUNCATE TABLE write_off_items CASCADE;
TRUNCATE TABLE write_offs CASCADE;
TRUNCATE TABLE stock_items CASCADE;
TRUNCATE TABLE images CASCADE;
TRUNCATE TABLE items CASCADE;
TRUNCATE TABLE stocks CASCADE;
TRUNCATE TABLE users CASCADE;

-- Вставка пользователей
INSERT INTO users (email, firstname, lastname, hash_password, role) VALUES
('admin@example.com', 'Алика', 'Богус', '$2a$10$cBoaMMPXfSVqoXSvRMbE7OEUIWOXmec03wo5G2IVDq6O94FODuEkG', 'ADMIN'),
('user@example.com', 'Иван', 'Петров', '$2a$10$cBoaMMPXfSVqoXSvRMbE7OEUIWOXmec03wo5G2IVDq6O94FODuEkG', 'USER');

-- Вставка товаров
INSERT INTO items (name, description, price) VALUES
('Масло моторное 5W-40', 'Синтетическое моторное масло премиум класса', 1500),
('Фильтр масляный', 'Оригинальный масляный фильтр', 350),
('Свечи зажигания', 'Иридиевые свечи зажигания', 800),
('Тормозные колодки', 'Передние тормозные колодки', 2500),
('Аккумулятор 60Ah', 'Автомобильный аккумулятор 60 Ампер-час', 5500);

-- Вставка складов (все в г. Краснодар)
INSERT INTO stocks (name, address) VALUES
('Центральный склад', 'г. Краснодар, ул. Складская, д. 1'),
('Склад №2', 'г. Краснодар, ул. Промышленная, д. 15'),
('Региональный склад', 'г. Краснодар, пр. Красный, д. 100');

-- Получаем ID созданных записей и вставляем товары на складах
INSERT INTO stock_items (stock_id, item_id, quantity)
SELECT s.id, i.id, 
  CASE 
    WHEN s.name = 'Центральный склад' AND i.name = 'Масло моторное 5W-40' THEN 50
    WHEN s.name = 'Центральный склад' AND i.name = 'Фильтр масляный' THEN 30
    WHEN s.name = 'Центральный склад' AND i.name = 'Свечи зажигания' THEN 100
    WHEN s.name = 'Склад №2' AND i.name = 'Масло моторное 5W-40' THEN 25
    WHEN s.name = 'Склад №2' AND i.name = 'Тормозные колодки' THEN 40
    WHEN s.name = 'Региональный склад' AND i.name = 'Свечи зажигания' THEN 60
    WHEN s.name = 'Региональный склад' AND i.name = 'Аккумулятор 60Ah' THEN 15
  END as quantity
FROM stocks s
CROSS JOIN items i
WHERE (s.name = 'Центральный склад' AND i.name IN ('Масло моторное 5W-40', 'Фильтр масляный', 'Свечи зажигания'))
   OR (s.name = 'Склад №2' AND i.name IN ('Масло моторное 5W-40', 'Тормозные колодки'))
   OR (s.name = 'Региональный склад' AND i.name IN ('Свечи зажигания', 'Аккумулятор 60Ah'));

-- Создание тестовой приемки
INSERT INTO receipts (stock_id, supplier, user_id, created_at)
SELECT s.id, 'ООО Автозапчасти Плюс', u.id, NOW()
FROM stocks s, users u
WHERE s.name = 'Центральный склад' AND u.email = 'admin@example.com';

-- Добавление товаров в приемку
INSERT INTO receipt_items (receipt_id, item_id, quantity)
SELECT r.id, i.id,
  CASE 
    WHEN i.name = 'Масло моторное 5W-40' THEN 10
    WHEN i.name = 'Фильтр масляный' THEN 20
    WHEN i.name = 'Свечи зажигания' THEN 15
  END as quantity
FROM receipts r
CROSS JOIN items i
WHERE i.name IN ('Масло моторное 5W-40', 'Фильтр масляный', 'Свечи зажигания')
  AND r.supplier = 'ООО Автозапчасти Плюс';

-- Проверка данных
SELECT '=== ПОЛЬЗОВАТЕЛИ ===' as info;
SELECT id, email, firstname, lastname, role FROM users;

SELECT '=== ТОВАРЫ ===' as info;
SELECT id, name, price FROM items;

SELECT '=== СКЛАДЫ ===' as info;
SELECT id, name, address FROM stocks;

SELECT '=== ТОВАРЫ НА СКЛАДАХ ===' as info;
SELECT s.name as склад, i.name as товар, si.quantity as количество
FROM stock_items si
JOIN stocks s ON si.stock_id = s.id
JOIN items i ON si.item_id = i.id
ORDER BY s.id, i.id;

SELECT '=== ПРИЕМКИ ===' as info;
SELECT r.id, r.supplier, s.name as склад, u.firstname || ' ' || u.lastname as пользователь
FROM receipts r
JOIN stocks s ON r.stock_id = s.id
JOIN users u ON r.user_id = u.id;
