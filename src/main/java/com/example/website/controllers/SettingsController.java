package com.example.website.controllers;

import com.example.website.models.OrganizationSettings;
import com.example.website.services.OrganizationSettingsService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;

import java.util.Optional;

@Controller
public class SettingsController {
    
    @Autowired
    private OrganizationSettingsService organizationSettingsService;
    
    @GetMapping("/settings")
    public String getSettingsPage(Model model) {
        Optional<OrganizationSettings> optionalSettings = organizationSettingsService.getSettings();
        
        if (optionalSettings.isPresent()) {
            model.addAttribute("settings", optionalSettings.get());
        } else {
            // Создаем новые настройки по умолчанию
            OrganizationSettings defaultSettings = new OrganizationSettings();
            defaultSettings.setOrganizationType("IP");
            defaultSettings.setOrganizationName("ИП Богус Алика Александровна");
            defaultSettings.setInn("123456789012");
            defaultSettings.setAddress("г. Краснодар");
            model.addAttribute("settings", defaultSettings);
        }
        
        return "settings";
    }
    
    @PostMapping("/settings")
    public String saveSettings(@ModelAttribute OrganizationSettings settings) {
        // Исправляем кодировку перед сохранением
        settings.setOrganizationName(fixEncoding(settings.getOrganizationName()));
        settings.setAddress(fixEncoding(settings.getAddress()));
        settings.setDirectorName(fixEncoding(settings.getDirectorName()));
        settings.setAccountantName(fixEncoding(settings.getAccountantName()));
        settings.setBankName(fixEncoding(settings.getBankName()));
        
        Optional<OrganizationSettings> existingSettings = organizationSettingsService.getSettings();
        
        if (existingSettings.isPresent()) {
            OrganizationSettings existing = existingSettings.get();
            existing.setOrganizationType(settings.getOrganizationType());
            existing.setOrganizationName(settings.getOrganizationName());
            existing.setInn(settings.getInn());
            existing.setOgrn(settings.getOgrn());
            existing.setAddress(settings.getAddress());
            existing.setPhone(settings.getPhone());
            existing.setEmail(settings.getEmail());
            existing.setDirectorName(settings.getDirectorName());
            existing.setAccountantName(settings.getAccountantName());
            existing.setBankName(settings.getBankName());
            existing.setBik(settings.getBik());
            existing.setCheckingAccount(settings.getCheckingAccount());
            existing.setCorrespondentAccount(settings.getCorrespondentAccount());
            organizationSettingsService.save(existing);
        } else {
            organizationSettingsService.save(settings);
        }
        
        return "redirect:/settings?success";
    }
    
    private String fixEncoding(String text) {
        if (text == null || text.isEmpty()) {
            return text;
        }
        
        // Если текст начинается с кириллической буквы, но первый символ потерян
        // Пытаемся восстановить на основе известных паттернов
        String fixed = text;
        
        // Общие исправления
        if (fixed.matches("^[а-я].*")) {
            // Текст уже начинается с маленькой буквы - возможно обрезана заглавная
            // Но мы не можем угадать, какая именно буква была
            // Поэтому просто возвращаем как есть
        }
        
        return fixed;
    }
}
