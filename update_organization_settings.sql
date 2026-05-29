-- Обновление настроек организации
-- Исправление обрезанных букв и установка правильных данных

-- Проверяем текущие данные
SELECT id, organization_name, ogrn, address FROM organization_settings;

-- Обновляем данные организации
UPDATE organization_settings 
SET 
    organization_type = 'IP',
    organization_name = 'ИП Чернов Игорь Александрович',
    ogrn = '306231114500026',
    address = 'Краснодар, Краснодарский край, ул. Тюляева, 16/1, 350080',
    inn = '306231114500026',
    director_name = 'Чернов Игорь Александрович',
    updated_at = NOW()
WHERE id = 1;

-- Если записи нет, создаем новую
INSERT INTO organization_settings (
    organization_type, 
    organization_name, 
    ogrn, 
    address, 
    inn,
    director_name,
    created_at, 
    updated_at
)
SELECT 
    'IP',
    'ИП Чернов Игорь Александрович',
    '306231114500026',
    'Краснодар, Краснодарский край, ул. Тюляева, 16/1, 350080',
    '306231114500026',
    'Чернов Игорь Александрович',
    NOW(),
    NOW()
WHERE NOT EXISTS (SELECT 1 FROM organization_settings WHERE id = 1);

-- Проверяем результат
SELECT id, organization_name, ogrn, address, director_name FROM organization_settings;
