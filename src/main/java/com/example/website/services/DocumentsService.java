package com.example.website.services;

import com.example.website.models.Document;
import java.util.List;
import java.util.Optional;

public interface DocumentsService {
    List<Document> findAll();
    Optional<Document> getById(Long id);
    void save(Document document);
}
