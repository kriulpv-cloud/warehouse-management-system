package com.example.website.services;

import com.example.website.models.ReceiptItem;
import com.example.website.repositories.ReceiptItemRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class ReceiptItemsServiceImpl implements ReceiptItemsService {
    
    @Autowired
    private ReceiptItemRepository receiptItemRepository;
    
    @Override
    public void save(ReceiptItem receiptItem) {
        receiptItemRepository.save(receiptItem);
    }
}
