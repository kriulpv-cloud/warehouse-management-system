package com.example.website.services;

import com.example.website.models.Stock;
import com.example.website.repositories.StockRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class StocksServiceImpl implements StocksService {
    
    @Autowired
    private StockRepository stockRepository;
    
    @Override
    public List<Stock> findAll() {
        return stockRepository.findAll();
    }
    
    @Override
    public Optional<Stock> getById(Long id) {
        return stockRepository.findById(id);
    }
    
    @Override
    public void save(Stock stock) {
        stockRepository.save(stock);
    }
    
    @Override
    public void deleteById(Long id) {
        stockRepository.deleteById(id);
    }
}
