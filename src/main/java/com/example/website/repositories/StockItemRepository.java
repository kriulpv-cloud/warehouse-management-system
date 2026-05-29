package com.example.website.repositories;

import com.example.website.models.StockItem;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Repository
public interface StockItemRepository extends JpaRepository<StockItem, Long> {
    
    List<StockItem> findByItemId(Long itemId);
    
    List<StockItem> findByStockId(Long stockId);
    
    StockItem findByItemIdAndStockId(Long itemId, Long stockId);
    
    boolean existsStockItemByItemIdAndStockId(Long itemId, Long stockId);
    
    boolean existsStockItemByItemIdAndStockIdAndQuantityGreaterThan(Long itemId, Long stockId, Integer quantity);
    
    @Transactional
    @Modifying
    @Query("UPDATE StockItem si SET si.quantity = si.quantity - :quantity WHERE si.item.id = :itemId AND si.stock.id = :stockId")
    void writeOff(@Param("itemId") Long itemId, @Param("stockId") Long stockId, @Param("quantity") Integer quantity);
    
    @Transactional
    @Modifying
    @Query("UPDATE StockItem si SET si.quantity = si.quantity - :quantity WHERE si.item.id = :itemId AND si.stock.id = :fromStockId")
    void decreaseQuantity(@Param("itemId") Long itemId, @Param("fromStockId") Long fromStockId, @Param("quantity") Integer quantity);
    
    @Transactional
    @Modifying
    @Query("UPDATE StockItem si SET si.quantity = si.quantity + :quantity WHERE si.item.id = :itemId AND si.stock.id = :toStockId")
    void increaseQuantity(@Param("itemId") Long itemId, @Param("toStockId") Long toStockId, @Param("quantity") Integer quantity);
    
    @Transactional
    default void transfer(Long itemId, Long fromStockId, Long toStockId, Integer quantity) {
        decreaseQuantity(itemId, fromStockId, quantity);
        increaseQuantity(itemId, toStockId, quantity);
    }
}
