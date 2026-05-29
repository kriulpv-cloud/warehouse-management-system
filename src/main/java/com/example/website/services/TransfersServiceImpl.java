package com.example.website.services;

import com.example.website.models.Transfer;
import com.example.website.repositories.TransferRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.Optional;

@Service
public class TransfersServiceImpl implements TransfersService {
    @Autowired
    private TransferRepository transferRepository;
    
    @Override
    public List<Transfer> findAll() {
        return transferRepository.findAll();
    }
    
    @Override
    public Optional<Transfer> getById(Long id) {
        return transferRepository.findById(id);
    }
    
    @Override
    public void save(Transfer transfer) {
        transferRepository.save(transfer);
    }
}
