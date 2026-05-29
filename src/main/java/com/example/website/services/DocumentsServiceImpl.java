package com.example.website.services;

import com.example.website.models.Document;
import com.example.website.repositories.DocumentRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.Optional;

@Service
public class DocumentsServiceImpl implements DocumentsService {
    @Autowired
    private DocumentRepository documentRepository;
    
    @Override
    public List<Document> findAll() {
        return documentRepository.findAll();
    }
    
    @Override
    public Optional<Document> getById(Long id) {
        return documentRepository.findById(id);
    }
    
    @Override
    public void save(Document document) {
        documentRepository.save(document);
    }
}
