-- Исправление кодировки данных организации
SET client_encoding = 'UTF8';

-- Удаляем старую запись
DELETE FROM organization_settings WHERE id = 1;

-- Вставляем правильные данные
INSERT INTO organization_settings (
    id,
    organization_type,
    organization_name,
    inn,
    ogrn,
    address,
    phone,
    email,
    director_name,
    accountant_name,
    bank_name,
    bik,
    checking_account,
    correspondent_account
) VALUES (
    1,
    'IP',
    'ИП Богус Алика Александровна',
    '123456789012',
    '123456789012345',
    'г. Краснодар, ул. Красная, д. 1',
    '+7 (861) 123-45-67',
    'admin@example.com',
    'Богус Алика Александровна',
    'Богус Алика Александровна',
    'ПАО Сбербанк',
    '040349602',
    '40802810123456789012',
    '30101810600000000602'
);

-- Проверяем результат
SELECT id, organization_name, address, director_name FROM organization_settings;
