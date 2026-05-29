package com.example.website.services;

import com.example.website.models.Item;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.util.List;
import java.util.Optional;

public interface ItemsService {
    List<Item> findAll(String keyword);
    Optional<Item> getById(Long id);
    void save(Item item, MultipartFile file1, MultipartFile file2, MultipartFile file3) throws IOException;
    void save(Item item);
    void deleteById(Long id);
}
