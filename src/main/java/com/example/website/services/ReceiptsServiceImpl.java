package com.example.website.services;

import com.example.website.models.Receipt;
import com.example.website.repositories.ReceiptRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class ReceiptsServiceImpl implements ReceiptsService {
    
    @Autowired
    private ReceiptRepository receiptRepository;
    
    @Override
    public List<Receipt> findAll() {
        return receiptRepository.findAll();
    }
    
    @Override
    public Optional<Receipt> getById(Long id) {
        return receiptRepository.findById(id);
    }
    
    @Override
    public void save(Receipt receipt) {
        receiptRepository.save(receipt);
    }
}
