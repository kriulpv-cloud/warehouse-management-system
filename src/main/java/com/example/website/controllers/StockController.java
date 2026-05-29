package com.example.website.controllers;

import com.example.website.models.Stock;
import com.example.website.models.StockItem;
import com.example.website.services.StockItemsService;
import com.example.website.services.StocksService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@Controller
public class StockController {
    
    @Autowired
    private StocksService stocksService;
    
    @Autowired
    private StockItemsService stockItemsService;
    
    @GetMapping("/stocks")
    public String getAllStocks(Model model) {
        List<Stock> stocks = stocksService.findAll();
        model.addAttribute("stocks", stocks);
        return "stocks";
    }
    
    @GetMapping("/stocks/{id}")
    public String getStock(@PathVariable("id") Long id, Model model) {
        Optional<Stock> optionalStock = stocksService.getById(id);
        if (optionalStock.isPresent()) {
            Stock stock = optionalStock.get();
            List<StockItem> stockItems = stockItemsService.findByStockId(stock.getId());
            model.addAttribute("stock", stock);
            model.addAttribute("stockItems", stockItems);
            return "stock";
        } else {
            return "error";
        }
    }
    
    @GetMapping("/newStock")
    public String getNewStockPage() {
        return "stockForm";
    }
    
    @PostMapping("/newStock")
    public String createStock(Stock stock) {
        stocksService.save(stock);
        return "redirect:/stocks/" + stock.getId();
    }
    
    @GetMapping("/editStock/{id}")
    public String editStock(@PathVariable Long id, Model model) {
        Optional<Stock> optionalStock = stocksService.getById(id);
        if (optionalStock.isPresent()) {
            Stock stock = optionalStock.get();
            model.addAttribute("stock", stock);
            return "editStockForm";
        } else {
            return "error";
        }
    }
    
    @PostMapping("/editStock/{id}")
    public String editStock(@PathVariable Long id, Stock stock) {
        Optional<Stock> optionalStock = stocksService.getById(id);
        if (optionalStock.isPresent()) {
            Stock editedStock = optionalStock.get();
            editedStock.setName(stock.getName());
            editedStock.setAddress(stock.getAddress());
            stocksService.save(editedStock);
            return "redirect:/stocks/" + editedStock.getId();
        } else {
            return "error";
        }
    }
    
    @DeleteMapping("/deleteStock/{id}")
    public String deleteStock(@PathVariable Long id) {
        Optional<Stock> optionalStock = stocksService.getById(id);
        if (optionalStock.isPresent()) {
            stocksService.deleteById(id);
            return "redirect:/stocks";
        } else {
            return "error";
        }
    }
}
