-- Удаление битых записей документов (ID 7-15)
DELETE FROM documents WHERE id BETWEEN 7 AND 15;

-- Показать оставшиеся документы
SELECT id, name, path, created_at FROM documents ORDER BY id;
