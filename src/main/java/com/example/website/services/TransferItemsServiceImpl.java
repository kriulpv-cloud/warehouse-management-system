package com.example.website.services;

import com.example.website.models.TransferItem;
import com.example.website.repositories.TransferItemRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class TransferItemsServiceImpl implements TransferItemsService {
    @Autowired
    private TransferItemRepository transferItemRepository;
    
    @Override
    public void save(TransferItem transferItem) {
        transferItemRepository.save(transferItem);
    }
}
