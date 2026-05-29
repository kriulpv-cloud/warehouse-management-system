package com.example.website.services;

import com.example.website.models.OrganizationSettings;

import java.util.Optional;

public interface OrganizationSettingsService {
    Optional<OrganizationSettings> getSettings();
    void save(OrganizationSettings settings);
}
