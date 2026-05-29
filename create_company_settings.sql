-- Создание таблицы настроек организации
CREATE TABLE IF NOT EXISTS company_settings (
    id BIGSERIAL PRIMARY KEY,
    company_name VARCHAR(255) NOT NULL,
    company_type VARCHAR(50),
    inn VARCHAR(12),
    ogrn VARCHAR(15),
    kpp VARCHAR(9),
    legal_address TEXT,
    actual_address TEXT,
    phone VARCHAR(50),
    email VARCHAR(100),
    director_name VARCHAR(255),
    director_position VARCHAR(255),
    accountant_name VARCHAR(255),
    bank_name VARCHAR(255),
    bank_account VARCHAR(20),
    correspondent_account VARCHAR(20),
    bik VARCHAR(9)
);

-- Вставка настроек по умолчанию
INSERT INTO company_settings (
    company_name, company_type, inn, ogrn, kpp,
    legal_address, actual_address, phone, email,
    director_name, director_position, accountant_name,
    bank_name, bank_account, correspondent_account, bik
) VALUES (
    'ИП Богус Алика Руслановна',
    'ИП',
    '231234567890',
    '312234567890123',
    NULL,
    'г. Краснодар, ул. Красная, д. 1',
    'г. Краснодар, ул. Красная, д. 1',
    '+7 (861) 123-45-67',
    'info@avtopro.ru',
    'Богус Алика Руслановна',
    'Индивидуальный предприниматель',
    'Богус Алика Руслановна',
    'ПАО Сбербанк',
    '40802810123456789012',
    '30101810100000000602',
    '040349602'
) ON CONFLICT DO NOTHING;
