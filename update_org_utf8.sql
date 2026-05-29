-- Update organization settings
UPDATE organization_settings 
SET 
    organization_type = 'IP',
    organization_name = ' ернов горь лександрович',
    ogrn = '306231114500026',
    address = 'раснодар, раснодарский край, ул. Тюляева, 16/1, 350080',
    inn = '306231114500026',
    director_name = 'ернов горь лександрович',
    updated_at = NOW()
WHERE id = 1;

SELECT id, organization_name, ogrn, address FROM organization_settings;