package com.example.website.services;

import com.example.website.models.OrganizationSettings;
import com.example.website.repositories.OrganizationSettingsRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.Optional;

@Service
public class OrganizationSettingsServiceImpl implements OrganizationSettingsService {
    
    @Autowired
    private OrganizationSettingsRepository repository;
    
    @Override
    public Optional<OrganizationSettings> getSettings() {
        return repository.findFirstByOrderByIdAsc();
    }
    
    @Override
    public void save(OrganizationSettings settings) {
        settings.setUpdatedAt(LocalDateTime.now());
        repository.save(settings);
    }
}
