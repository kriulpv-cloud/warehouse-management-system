package com.example.website.services;

import com.example.website.models.WriteOff;
import java.util.List;
import java.util.Optional;

public interface WriteOffService {
    List<WriteOff> findAll();
    Optional<WriteOff> getById(Long id);
    void save(WriteOff writeOff);
}
