-- Исправление названий товаров с обрезанными буквами
SET client_encoding = 'UTF8';

-- Проверяем текущие названия
SELECT id, name FROM items ORDER BY id;

-- Исправляем названия товаров
UPDATE items SET name = 'Масло моторное 5W-40' WHERE name LIKE '%асло%' OR name LIKE 'асло%';
UPDATE items SET name = 'Фильтр масляный' WHERE name LIKE '%ильтр%' OR name LIKE 'ильтр%';
UPDATE items SET name = 'Свечи зажигания' WHERE name LIKE '%вечи%' OR name LIKE 'вечи%';
UPDATE items SET name = 'Тормозные колодки' WHERE name LIKE '%ормозные%' OR name LIKE 'ормозные%';
UPDATE items SET name = 'Аккумулятор 60Ah' WHERE name LIKE '%ккумулятор%' OR name LIKE 'ккумулятор%';
UPDATE items SET name = 'Антифриз G12' WHERE name LIKE '%нтифриз%' OR name LIKE 'нтифриз%';
UPDATE items SET name = 'Ремень ГРМ' WHERE name LIKE '%емень%' OR name LIKE 'емень%';
UPDATE items SET name = 'Стеклоочиститель' WHERE name LIKE '%теклоочиститель%' OR name LIKE 'теклоочиститель%';

-- Проверяем результат
SELECT id, name FROM items ORDER BY id;
