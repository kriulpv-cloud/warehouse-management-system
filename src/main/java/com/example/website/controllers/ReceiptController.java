package com.example.website.controllers;

import com.example.website.models.*;
import com.example.website.services.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

@Controller
public class ReceiptController {
    
    @Autowired
    private UsersService usersService;
    
    @Autowired
    private StockItemsService stockItemsService;
    
    @Autowired
    private StocksService stocksService;
    
    @Autowired
    private ReceiptsService receiptsService;
    
    @Autowired
    private ReceiptItemsService receiptItemsService;
    
    @Autowired
    private ItemsService itemsService;
    
    @GetMapping("/receipts")
    public String getAllReceipts(Model model) {
        List<Receipt> receipts = receiptsService.findAll();
        model.addAttribute("receipts", receipts);
        return "receipts";
    }
    
    @GetMapping("/receipts/{id}")
    public String getReceipt(@PathVariable("id") Long id, Model model) {
        Optional<Receipt> optionalReceipt = receiptsService.getById(id);
        if (optionalReceipt.isPresent()) {
            Receipt receipt = optionalReceipt.get();
            model.addAttribute("receipt", receipt);
            return "receipt";
        } else {
            return "error";
        }
    }
    
    @GetMapping("/newReceipt")
    public String getNewReceiptPage(Model model) {
        List<Stock> stocks = stocksService.findAll();
        List<Item> items = itemsService.findAll("");
        model.addAttribute("stocks", stocks);
        model.addAttribute("items", items);
        return "receiptForm";
    }
    
    @PostMapping("/newReceipt")
    public String createReceipt(@RequestParam("stockId") Long stockId,
                               @RequestParam("supplier") String supplier,
                               @RequestParam("item_id[]") Long[] itemId,
                               @RequestParam("item_qty[]") Integer[] quantity) {
        String auth = SecurityContextHolder.getContext().getAuthentication().getName();
        Optional<User> optionalUser = usersService.findUserByEmail(auth);
        
        if (optionalUser.isPresent()) {
            Optional<Stock> optionalStock = stocksService.getById(stockId);
            
            if (optionalStock.isPresent()) {
                Receipt receipt = new Receipt();
                receipt.setUser(optionalUser.get());
                receipt.setStock(optionalStock.get());
                receipt.setSupplier(supplier);
                receipt.setCreatedAt(LocalDateTime.now());
                receiptsService.save(receipt);
                
                for (int i = 0; i < itemId.length; i++) {
                    Optional<Item> optionalItem = itemsService.getById(itemId[i]);
                    if (optionalItem.isPresent()) {
                        if (!stockItemsService.findByItemId(itemId[i]).isEmpty()) {
                            if (stockItemsService.existsStockItemByItemIdAndStockId(itemId[i], stockId)) {
                                StockItem stockItem = stockItemsService.findByItemIdAndStockId(itemId[i], stockId);
                                stockItem.setQuantity(stockItem.getQuantity() + quantity[i]);
                                stockItemsService.save(stockItem);
                                
                                ReceiptItem receiptItem = new ReceiptItem();
                                receiptItem.setItem(stockItem.getItem());
                                receiptItem.setQuantity(quantity[i]);
                                receiptItem.setReceipt(receipt);
                                receiptItemsService.save(receiptItem);
                                receipt.addReceiptItem(receiptItem);
                            } else {
                                List<StockItem> stockItemList = stockItemsService.findByItemId(itemId[i]);
                                StockItem newStockItem = new StockItem();
                                newStockItem.setStock(optionalStock.get());
                                newStockItem.setItem(stockItemList.get(0).getItem());
                                newStockItem.setQuantity(quantity[i]);
                                stockItemsService.save(newStockItem);
                                
                                ReceiptItem receiptItem = new ReceiptItem();
                                receiptItem.setItem(newStockItem.getItem());
                                receiptItem.setQuantity(newStockItem.getQuantity());
                                receiptItem.setReceipt(receipt);
                                receiptItemsService.save(receiptItem);
                                receipt.addReceiptItem(receiptItem);
                            }
                        } else {
                            StockItem newStockItem = new StockItem();
                            newStockItem.setStock(optionalStock.get());
                            newStockItem.setItem(optionalItem.get());
                            newStockItem.setQuantity(quantity[i]);
                            stockItemsService.save(newStockItem);
                            
                            ReceiptItem receiptItem = new ReceiptItem();
                            receiptItem.setItem(optionalItem.get());
                            receiptItem.setQuantity(quantity[i]);
                            receiptItem.setReceipt(receipt);
                            receiptItemsService.save(receiptItem);
                            receipt.addReceiptItem(receiptItem);
                        }
                    }
                }
                
                receipt.setQuantity(receipt.getListSize());
                receiptsService.save(receipt);
                return "redirect:/receipts/" + receipt.getId();
            } else {
                return "error";
            }
        } else {
            return "error";
        }
    }
}
