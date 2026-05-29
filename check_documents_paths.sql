-- Проверка путей документов в базе данных
SELECT id, name, path, created_at, operation_id 
FROM documents 
ORDER BY id;

-- Проверка существования файлов
-- Документы с ID 7-15 были созданы с ошибкой и файлы не были сгенерированы
