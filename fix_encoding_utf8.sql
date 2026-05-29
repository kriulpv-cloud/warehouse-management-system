-- чистка данных
TRUNCATE TABLE receipt_items, receipts, transfer_items, transfers, write_off_items, write_offs, stock_items, images, items, stocks, users, documents CASCADE;

-- ставка пользователей
INSERT INTO users (email, firstname, lastname, hash_password, role) VALUES
('admin@example.com', 'лиса', 'огус', '$2a$10$cBoaMMPXfSVqoXSvRMbE7OEUIWOXmec03wo5G2IVDq6O94FODuEkG', 'ADMIN'),
('user@example.com', 'ван', 'етров', '$2a$10$cBoaMMPXfSVqoXSvRMbE7OEUIWOXmec03wo5G2IVDq6O94FODuEkG', 'USER');

-- ставка товаров
INSERT INTO items (name, description, price) VALUES
('асло моторное 5W-40', 'Синтетическое моторное масло премиум класса', 1500),
('ильтр масляный', 'ригинальный масляный фильтр', 350),
('Свечи зажигания', 'ридиевые свечи зажигания', 800),
('Тормозные колодки', 'ередние тормозные колодки', 2500),
('ккумулятор 60Ah', 'втомобильный аккумулятор 60 мпер-час', 5500);

-- ставка складов
INSERT INTO stocks (name, address) VALUES
('ентральный склад', 'г. осква, ул. Складская, д. 1'),
('Склад 2', 'г. осква, ул. ромышленная, д. 15'),
('егиональный склад', 'г. Санкт-етербург, пр. евский, д. 100');

-- ставка товаров на складах
INSERT INTO stock_items (stock_id, item_id, quantity) VALUES
(1, 1, 50),
(1, 2, 30),
(1, 3, 100),
(2, 1, 25),
(2, 4, 40),
(3, 3, 60),
(3, 5, 15);