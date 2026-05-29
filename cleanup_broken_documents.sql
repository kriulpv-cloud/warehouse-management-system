-- Очистка битых записей документов
-- Эти документы были созданы во время ошибки форматирования
-- Файлы не были сгенерированы из-за исключения IllegalFormatConversionException

-- Показать битые документы (ID 7-15)
SELECT id, name, path, created_at 
FROM documents 
WHERE id BETWEEN 7 AND 15;

-- Удалить битые записи
-- РАСКОММЕНТИРУЙТЕ СЛЕДУЮЩУЮ СТРОКУ ДЛЯ ВЫПОЛНЕНИЯ:
-- DELETE FROM documents WHERE id BETWEEN 7 AND 15;

-- Проверка после удаления
-- SELECT id, name, path, created_at FROM documents ORDER BY id;
