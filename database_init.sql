-- Скрипт инициализации базы данных для системы учета товаров на складах

-- Создание базы данных
CREATE DATABASE warehouse_db;

-- Подключение к базе данных
\c warehouse_db;

-- Таблица пользователей
CREATE TABLE IF NOT EXISTS users (
    id BIGSERIAL PRIMARY KEY,
    firstname VARCHAR(255) NOT NULL,
    lastname VARCHAR(255) NOT NULL,
    email VARCHAR(255) NOT NULL UNIQUE,
    hash_password VARCHAR(255) NOT NULL,
    role VARCHAR(50) NOT NULL DEFAULT 'USER'
);

-- Таблица товаров
CREATE TABLE IF NOT EXISTS items (
    id BIGSERIAL PRIMARY KEY,
    created_at TIMESTAMP,
    name VARCHAR(255) NOT NULL,
    description TEXT,
    price INTEGER NOT NULL,
    preview_image_id BIGINT
);

-- Таблица изображений
CREATE TABLE IF NOT EXISTS images (
    id BIGSERIAL PRIMARY KEY,
    name VARCHAR(255),
    original_file_name VARCHAR(255),
    size BIGINT,
    content_type VARCHAR(255),
    is_preview_image BOOLEAN DEFAULT FALSE,
    bytes BYTEA,
    item_id BIGINT REFERENCES items(id) ON DELETE CASCADE
);

-- Таблица складов
CREATE TABLE IF NOT EXISTS stocks (
    id BIGSERIAL PRIMARY KEY,
    name VARCHAR(255) NOT NULL,
    address VARCHAR(255) NOT NULL
);

-- Таблица товаров на складах
CREATE TABLE IF NOT EXISTS stock_items (
    id BIGSERIAL PRIMARY KEY,
    item_id BIGINT NOT NULL REFERENCES items(id) ON DELETE CASCADE,
    stock_id BIGINT NOT NULL REFERENCES stocks(id) ON DELETE CASCADE,
    quantity INTEGER NOT NULL DEFAULT 0
);

-- Таблица приемок
CREATE TABLE IF NOT EXISTS receipts (
    id BIGSERIAL PRIMARY KEY,
    created_at TIMESTAMP,
    supplier VARCHAR(255) NOT NULL,
    quantity INTEGER NOT NULL DEFAULT 0,
    stock_id BIGINT NOT NULL REFERENCES stocks(id),
    user_id BIGINT NOT NULL REFERENCES users(id)
);

-- Таблица товаров в приемках
CREATE TABLE IF NOT EXISTS receipt_items (
    id BIGSERIAL PRIMARY KEY,
    item_id BIGINT NOT NULL REFERENCES items(id),
    quantity INTEGER NOT NULL,
    receipt_id BIGINT NOT NULL REFERENCES receipts(id) ON DELETE CASCADE
);

-- Таблица перемещений
CREATE TABLE IF NOT EXISTS transfers (
    id BIGSERIAL PRIMARY KEY,
    created_at TIMESTAMP,
    quantity INTEGER NOT NULL DEFAULT 0,
    from_stock_id BIGINT NOT NULL REFERENCES stocks(id),
    to_stock_id BIGINT NOT NULL REFERENCES stocks(id),
    user_id BIGINT NOT NULL REFERENCES users(id)
);

-- Таблица товаров в перемещениях
CREATE TABLE IF NOT EXISTS transfer_items (
    id BIGSERIAL PRIMARY KEY,
    item_id BIGINT NOT NULL REFERENCES items(id),
    quantity INTEGER NOT NULL,
    transfer_id BIGINT NOT NULL REFERENCES transfers(id) ON DELETE CASCADE
);

-- Таблица списаний
CREATE TABLE IF NOT EXISTS write_offs (
    id BIGSERIAL PRIMARY KEY,
    created_at TIMESTAMP,
    quantity INTEGER NOT NULL DEFAULT 0,
    stock_id BIGINT NOT NULL REFERENCES stocks(id),
    user_id BIGINT NOT NULL REFERENCES users(id)
);

-- Таблица товаров в списаниях
CREATE TABLE IF NOT EXISTS write_off_items (
    id BIGSERIAL PRIMARY KEY,
    item_id BIGINT NOT NULL REFERENCES items(id),
    quantity INTEGER NOT NULL,
    write_off_id BIGINT NOT NULL REFERENCES write_offs(id) ON DELETE CASCADE
);

-- Таблица документов
CREATE TABLE IF NOT EXISTS documents (
    id BIGSERIAL PRIMARY KEY,
    created_at TIMESTAMP,
    name VARCHAR(255) NOT NULL,
    path VARCHAR(500) NOT NULL,
    operation_id BIGINT
);

-- Создание индексов для улучшения производительности
CREATE INDEX idx_items_name ON items(name);
CREATE INDEX idx_stock_items_item ON stock_items(item_id);
CREATE INDEX idx_stock_items_stock ON stock_items(stock_id);
CREATE INDEX idx_receipts_stock ON receipts(stock_id);
CREATE INDEX idx_transfers_from_stock ON transfers(from_stock_id);
CREATE INDEX idx_transfers_to_stock ON transfers(to_stock_id);
CREATE INDEX idx_write_offs_stock ON write_offs(stock_id);

-- Вставка тестовых данных (опционально)

-- Создание администратора (пароль: admin123)
INSERT INTO users (firstname, lastname, email, hash_password, role) 
VALUES ('Администратор', 'Системы', 'admin@example.com', '$2a$10$N9qo8uLOickgx2ZMRZoMyeIjZAgcfl7p92ldGxad68LJZdL17lhWy', 'ADMIN');

-- Создание обычного пользователя (пароль: user123)
INSERT INTO users (firstname, lastname, email, hash_password, role) 
VALUES ('Иван', 'Иванов', 'user@example.com', '$2a$10$N9qo8uLOickgx2ZMRZoMyeIjZAgcfl7p92ldGxad68LJZdL17lhWy', 'USER');

-- Создание складов
INSERT INTO stocks (name, address) VALUES 
('Центральный склад', 'г. Краснодар, ул. Складская, д. 1'),
('Склад №2', 'г. Краснодар, ул. Промышленная, д. 15'),
('Склад №3', 'г. Новороссийск, ул. Портовая, д. 7');

-- Создание товаров
INSERT INTO items (created_at, name, description, price) VALUES 
(NOW(), 'Масло моторное 5W-40', 'Синтетическое моторное масло для бензиновых и дизельных двигателей', 1500),
(NOW(), 'Фильтр масляный', 'Масляный фильтр для легковых автомобилей', 350),
(NOW(), 'Свечи зажигания', 'Комплект свечей зажигания (4 шт)', 800),
(NOW(), 'Тормозные колодки передние', 'Передние тормозные колодки', 2500),
(NOW(), 'Аккумулятор 60Ah', 'Автомобильный аккумулятор 60 Ампер-часов', 5000);

-- Добавление товаров на склады
INSERT INTO stock_items (item_id, stock_id, quantity) VALUES 
(1, 1, 50),
(2, 1, 100),
(3, 1, 75),
(4, 2, 30),
(5, 2, 20),
(1, 3, 25),
(3, 3, 40);

COMMIT;
