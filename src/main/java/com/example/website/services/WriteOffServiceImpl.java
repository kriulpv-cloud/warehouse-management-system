package com.example.website.services;

import com.example.website.models.WriteOff;
import com.example.website.repositories.WriteOffRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.Optional;

@Service
public class WriteOffServiceImpl implements WriteOffService {
    @Autowired
    private WriteOffRepository writeOffRepository;
    
    @Override
    public List<WriteOff> findAll() {
        return writeOffRepository.findAll();
    }
    
    @Override
    public Optional<WriteOff> getById(Long id) {
        return writeOffRepository.findById(id);
    }
    
    @Override
    public void save(WriteOff writeOff) {
        writeOffRepository.save(writeOff);
    }
}
