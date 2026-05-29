package com.example.website.services;

import com.example.website.models.WriteOffItem;
import com.example.website.repositories.WriteOffItemRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class WriteOffItemsServiceImpl implements WriteOffItemsService {
    @Autowired
    private WriteOffItemRepository writeOffItemRepository;
    
    @Override
    public void save(WriteOffItem writeOffItem) {
        writeOffItemRepository.save(writeOffItem);
    }
}
