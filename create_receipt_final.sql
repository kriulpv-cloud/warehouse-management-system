-- Создание тестовой приемки с правильными ID
INSERT INTO receipts (stock_id, supplier, user_id, created_at) VALUES (16, ' втозапчасти люс', 12, NOW()) RETURNING id;