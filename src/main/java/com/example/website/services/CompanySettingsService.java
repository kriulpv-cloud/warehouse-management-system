package com.example.website.services;

import com.example.website.models.CompanySettings;
import java.util.Optional;

public interface CompanySettingsService {
    CompanySettings getSettings();
    void saveSettings(CompanySettings settings);
    Optional<CompanySettings> getById(Long id);
}
