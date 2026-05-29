package com.example.website.services;

import com.example.website.models.CompanySettings;
import com.example.website.repositories.CompanySettingsRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class CompanySettingsServiceImpl implements CompanySettingsService {
    
    @Autowired
    private CompanySettingsRepository repository;
    
    @Override
    public CompanySettings getSettings() {
        List<CompanySettings> settings = repository.findAll();
        if (settings.isEmpty()) {
            // Создаем настройки по умолчанию
            CompanySettings defaultSettings = new CompanySettings();
            defaultSettings.setCompanyName("ООО АВТО-ПРО");
            defaultSettings.setCompanyType("ООО");
            defaultSettings.setInn("2312345678");
            defaultSettings.setKpp("231201001");
            defaultSettings.setOgrn("1022301234567");
            defaultSettings.setLegalAddress("г. Краснодар, ул. Красная, д. 1");
            defaultSettings.setActualAddress("г. Краснодар, ул. Красная, д. 1");
            defaultSettings.setPhone("+7 (861) 123-45-67");
            defaultSettings.setEmail("info@avtopro.ru");
            defaultSettings.setDirectorName("Богус Алика Руслановна");
            defaultSettings.setDirectorPosition("Генеральный директор");
            defaultSettings.setAccountantName("Иванова И.И.");
            defaultSettings.setBankName("ПАО Сбербанк");
            defaultSettings.setBankAccount("40702810123456789012");
            defaultSettings.setCorrespondentAccount("30101810100000000602");
            defaultSettings.setBik("040349602");
            repository.save(defaultSettings);
            return defaultSettings;
        }
        return settings.get(0);
    }
    
    @Override
    public void saveSettings(CompanySettings settings) {
        repository.save(settings);
    }
    
    @Override
    public Optional<CompanySettings> getById(Long id) {
        return repository.findById(id);
    }
}
