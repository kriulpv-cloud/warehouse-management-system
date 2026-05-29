-- Создание тестовой приемки товаров
INSERT INTO receipts (supplier, stock_id, user_id, quantity, created_at) 
VALUES ('ООО "Автозапчасти Плюс"', 1, 1, 35, CURRENT_TIMESTAMP);

-- Получить ID созданной приемки
SELECT id FROM receipts ORDER BY id DESC LIMIT 1;

-- Добавить товары в приемку
INSERT INTO receipt_items (receipt_id, item_id, quantity) VALUES
((SELECT id FROM receipts ORDER BY id DESC LIMIT 1), 1, 10),
((SELECT id FROM receipts ORDER BY id DESC LIMIT 1), 2, 5),
((SELECT id FROM receipts ORDER BY id DESC LIMIT 1), 3, 20);

-- Проверить созданную приемку
SELECT r.id, r.supplier, r.created_at, s.name as stock_name
FROM receipts r
JOIN stocks s ON r.stock_id = s.id
ORDER BY r.id DESC LIMIT 1;

-- Проверить товары в приемке
SELECT ri.id, i.name, ri.quantity, i.price
FROM receipt_items ri
JOIN items i ON ri.item_id = i.id
WHERE ri.receipt_id = (SELECT id FROM receipts ORDER BY id DESC LIMIT 1);
