package com.example.website.services;

import com.example.website.models.StockItem;

import java.util.List;

public interface StockItemsService {
    List<StockItem> findAll();
    List<StockItem> findByItemId(Long itemId);
    List<StockItem> findByStockId(Long stockId);
    StockItem findByItemIdAndStockId(Long itemId, Long stockId);
    boolean existsStockItemByItemIdAndStockId(Long itemId, Long stockId);
    boolean existsStockItemByItemIdAndStockIdAndQuantityGreaterThan(Long itemId, Long stockId, Integer quantity);
    void save(StockItem stockItem);
    void writeOff(Long itemId, Long stockId, Integer quantity);
    void transfer(Long itemId, Long fromStockId, Long toStockId, Integer quantity);
}
