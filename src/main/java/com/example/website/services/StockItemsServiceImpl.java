package com.example.website.services;

import com.example.website.models.StockItem;
import com.example.website.repositories.StockItemRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class StockItemsServiceImpl implements StockItemsService {
    
    @Autowired
    private StockItemRepository stockItemRepository;
    
    @Override
    public List<StockItem> findAll() {
        return stockItemRepository.findAll();
    }
    
    @Override
    public List<StockItem> findByItemId(Long itemId) {
        return stockItemRepository.findByItemId(itemId);
    }
    
    @Override
    public List<StockItem> findByStockId(Long stockId) {
        return stockItemRepository.findByStockId(stockId);
    }
    
    @Override
    public StockItem findByItemIdAndStockId(Long itemId, Long stockId) {
        return stockItemRepository.findByItemIdAndStockId(itemId, stockId);
    }
    
    @Override
    public boolean existsStockItemByItemIdAndStockId(Long itemId, Long stockId) {
        return stockItemRepository.existsStockItemByItemIdAndStockId(itemId, stockId);
    }
    
    @Override
    public boolean existsStockItemByItemIdAndStockIdAndQuantityGreaterThan(Long itemId, Long stockId, Integer quantity) {
        return stockItemRepository.existsStockItemByItemIdAndStockIdAndQuantityGreaterThan(itemId, stockId, quantity);
    }
    
    @Override
    public void save(StockItem stockItem) {
        stockItemRepository.save(stockItem);
    }
    
    @Override
    public void writeOff(Long itemId, Long stockId, Integer quantity) {
        stockItemRepository.writeOff(itemId, stockId, quantity);
    }
    
    @Override
    public void transfer(Long itemId, Long fromStockId, Long toStockId, Integer quantity) {
        stockItemRepository.transfer(itemId, fromStockId, toStockId, quantity);
    }
}
