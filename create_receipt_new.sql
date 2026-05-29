-- Создание новой приемки
INSERT INTO receipts (supplier, stock_id, user_id, quantity, created_at) 
VALUES ('ООО Автозапчасти Плюс', 7, 5, 35, CURRENT_TIMESTAMP)
RETURNING id;

-- Добавить товары в приемку
INSERT INTO receipt_items (receipt_id, item_id, quantity) VALUES
((SELECT id FROM receipts ORDER BY id DESC LIMIT 1), 11, 10),
((SELECT id FROM receipts ORDER BY id DESC LIMIT 1), 12, 5),
((SELECT id FROM receipts ORDER BY id DESC LIMIT 1), 13, 20);

-- Проверить
SELECT r.id, r.supplier, s.name as stock_name
FROM receipts r
JOIN stocks s ON r.stock_id = s.id
ORDER BY r.id DESC LIMIT 1;
