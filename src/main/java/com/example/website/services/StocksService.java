package com.example.website.services;

import com.example.website.models.Stock;

import java.util.List;
import java.util.Optional;

public interface StocksService {
    List<Stock> findAll();
    Optional<Stock> getById(Long id);
    void save(Stock stock);
    void deleteById(Long id);
}
