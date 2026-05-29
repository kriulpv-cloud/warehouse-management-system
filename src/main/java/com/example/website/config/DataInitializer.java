package com.example.website.config;

import com.example.website.models.OrganizationSettings;
import com.example.website.repositories.OrganizationSettingsRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import java.util.Optional;

@Component
public class DataInitializer implements CommandLineRunner {
    
    @Autowired
    private OrganizationSettingsRepository organizationSettingsRepository;
    
    @Override
    public void run(String... args) throws Exception {
        // Проверяем и исправляем данные организации при каждом запуске
        Optional<OrganizationSettings> optionalSettings = organizationSettingsRepository.findFirstByOrderByIdAsc();
        
        if (optionalSettings.isPresent()) {
            OrganizationSettings settings = optionalSettings.get();
            
            // Проверяем, нужно ли исправить данные (если первая буква обрезана)
            if (settings.getOrganizationName() != null && 
                (settings.getOrganizationName().startsWith("огус") || 
                 settings.getOrganizationName().length() < 10)) {
                
                // Исправляем данные
                settings.setOrganizationType("IP");
                settings.setOrganizationName("ИП Богус Алика Александровна");
                settings.setInn("123456789012");
                settings.setOgrn("123456789012345");
                settings.setAddress("г. Краснодар, ул. Красная, д. 1");
                settings.setPhone("+7 (861) 123-45-67");
                settings.setEmail("admin@example.com");
                settings.setDirectorName("Богус Алика Александровна");
                settings.setAccountantName("Богус Алика Александровна");
                settings.setBankName("ПАО Сбербанк");
                settings.setBik("040349602");
                settings.setCheckingAccount("40802810123456789012");
                settings.setCorrespondentAccount("30101810600000000602");
                
                organizationSettingsRepository.save(settings);
                System.out.println("✓ Данные организации исправлены");
            }
        }
    }
}
