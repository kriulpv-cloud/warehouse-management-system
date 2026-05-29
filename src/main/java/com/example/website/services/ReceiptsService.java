package com.example.website.services;

import com.example.website.models.Receipt;

import java.util.List;
import java.util.Optional;

public interface ReceiptsService {
    List<Receipt> findAll();
    Optional<Receipt> getById(Long id);
    void save(Receipt receipt);
}
