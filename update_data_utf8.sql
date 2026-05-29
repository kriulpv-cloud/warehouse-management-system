-- Обновление адресов складов на Краснодар
UPDATE stocks SET address = 'г. Краснодар, ул. Складская, д. 1' WHERE id = 7;
UPDATE stocks SET address = 'г. Краснодар, ул. Промышленная, д. 15' WHERE id = 8;
UPDATE stocks SET address = 'г. Краснодар, пр. Красный, д. 100' WHERE id = 9;

-- Обновление названий складов (исправление первой буквы)
UPDATE stocks SET name = 'Центральный склад' WHERE id = 7;
UPDATE stocks SET name = 'Склад №2' WHERE id = 8;
UPDATE stocks SET name = 'Региональный склад' WHERE id = 9;

-- Обновление названий товаров (исправление первой буквы)
UPDATE items SET name = 'Масло моторное 5W-40' WHERE id = 11;
UPDATE items SET name = 'Фильтр масляный' WHERE id = 12;
UPDATE items SET name = 'Свечи зажигания' WHERE id = 13;
UPDATE items SET name = 'Тормозные колодки' WHERE id = 14;
UPDATE items SET name = 'Аккумулятор 60Ah' WHERE id = 15;

-- Обновление описаний товаров
UPDATE items SET description = 'Синтетическое моторное масло премиум класса' WHERE id = 11;
UPDATE items SET description = 'Оригинальный масляный фильтр' WHERE id = 12;
UPDATE items SET description = 'Иридиевые свечи зажигания' WHERE id = 13;
UPDATE items SET description = 'Передние тормозные колодки' WHERE id = 14;
UPDATE items SET description = 'Автомобильный аккумулятор 60 Ампер-час' WHERE id = 15;

-- Проверка результатов
SELECT 'Склады:' as info;
SELECT id, name, address FROM stocks ORDER BY id;

SELECT 'Товары:' as info;
SELECT id, name, description FROM items ORDER BY id;
