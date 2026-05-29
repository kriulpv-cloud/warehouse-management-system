-- Очистка данных
TRUNCATE TABLE receipt_items, receipts, stock_items, images, items, stocks, users CASCADE;

-- Вставка пользователей с правильной кодировкой
INSERT INTO users (email, firstname, lastname, hash_password, role) VALUES
('admin@example.com', 'Алиса', 'Богус', '$2a$10$cBoaMMPXfSVqoXSvRMbE7OEUIWOXmec03wo5G2IVDq6O94FODuEkG', 'ADMIN'),
('user@example.com', 'Иван', 'Петров', '$2a$10$cBoaMMPXfSVqoXSvRMbE7OEUIWOXmec03wo5G2IVDq6O94FODuEkG', 'USER');

-- Вставка товаров
INSERT INTO items (name, description, price) VALUES
('Масло моторное 5W-40', 'Синтетическое моторное масло премиум класса', 1500),
('Фильтр масляный', 'Оригинальный масляный фильтр', 350),
('Свечи зажигания', 'Иридиевые свечи зажигания', 800),
('Тормозные колодки', 'Передние тормозные колодки', 2500),
('Аккумулятор 60Ah', 'Автомобильный аккумулятор 60 Ампер-час', 5500);

-- Вставка складов
INSERT INTO stocks (name, address) VALUES
('Центральный склад', 'г. Москва, ул. Складская, д. 1'),
('Склад №2', 'г. Москва, ул. Промышленная, д. 15'),
('Региональный склад', 'г. Санкт-Петербург, пр. Невский, д. 100');

-- Вставка товаров на складах
INSERT INTO stock_items (stock_id, item_id, quantity) VALUES
(1, 1, 50),
(1, 2, 30),
(1, 3, 100),
(2, 1, 25),
(2, 4, 40),
(3, 3, 60),
(3, 5, 15);

-- Проверка данных
SELECT 'Пользователи:' as info;
SELECT id, email, firstname, lastname, role FROM users;

SELECT 'Товары:' as info;
SELECT id, name, price FROM items;

SELECT 'Склады:' as info;
SELECT id, name, address FROM stocks;

SELECT 'Товары на складах:' as info;
SELECT s.name as склад, i.name as товар, si.quantity as количество
FROM stock_items si
JOIN stocks s ON si.stock_id = s.id
JOIN items i ON si.item_id = i.id
ORDER BY s.id, i.id;
