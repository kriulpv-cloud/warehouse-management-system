package com.example.website.services;

import com.example.website.models.Transfer;
import java.util.List;
import java.util.Optional;

public interface TransfersService {
    List<Transfer> findAll();
    Optional<Transfer> getById(Long id);
    void save(Transfer transfer);
}
