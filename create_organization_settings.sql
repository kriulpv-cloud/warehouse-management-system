-- Создание таблицы для настроек организации
SET client_encoding = 'UTF8';

CREATE TABLE IF NOT EXISTS organization_settings (
    id BIGSERIAL PRIMARY KEY,
    organization_type VARCHAR(50) NOT NULL, -- 'IP' или 'OOO'
    organization_name VARCHAR(255) NOT NULL,
    inn VARCHAR(12) NOT NULL,
    ogrn VARCHAR(15),
    address VARCHAR(500) NOT NULL,
    phone VARCHAR(20),
    email VARCHAR(100),
    director_name VARCHAR(255),
    accountant_name VARCHAR(255),
    bank_name VARCHAR(255),
    bik VARCHAR(9),
    checking_account VARCHAR(20),
    correspondent_account VARCHAR(20),
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    updated_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP
);

-- Вставляем начальные данные для ИП
INSERT INTO organization_settings (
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
) ON CONFLICT DO NOTHING;

SELECT * FROM organization_settings;
