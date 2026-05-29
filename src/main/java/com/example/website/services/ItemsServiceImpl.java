package com.example.website.services;

import com.example.website.models.Image;
import com.example.website.models.Item;
import com.example.website.repositories.ItemRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.util.List;
import java.util.Optional;

@Service
public class ItemsServiceImpl implements ItemsService {
    
    @Autowired
    private ItemRepository itemRepository;
    
    @Override
    public List<Item> findAll(String keyword) {
        if (keyword != null && !keyword.isEmpty()) {
            return itemRepository.findByNameContaining(keyword);
        }
        return itemRepository.findAll();
    }
    
    @Override
    public Optional<Item> getById(Long id) {
        return itemRepository.findById(id);
    }
    
    @Override
    public void save(Item item, MultipartFile file1, MultipartFile file2, MultipartFile file3) throws IOException {
        Image image1;
        Image image2;
        Image image3;
        
        if (file1.getSize() != 0) {
            image1 = toImageEntity(file1);
            image1.setPreviewImage(true);
            item.addImage(image1);
        }
        if (file2.getSize() != 0) {
            image2 = toImageEntity(file2);
            item.addImage(image2);
        }
        if (file3.getSize() != 0) {
            image3 = toImageEntity(file3);
            item.addImage(image3);
        }
        
        Item savedItem = itemRepository.save(item);
        if (!savedItem.getImages().isEmpty()) {
            savedItem.setPreviewImageId(savedItem.getImages().get(0).getId());
        }
        itemRepository.save(savedItem);
    }
    
    @Override
    public void save(Item item) {
        itemRepository.save(item);
    }
    
    @Override
    public void deleteById(Long id) {
        itemRepository.deleteById(id);
    }
    
    private Image toImageEntity(MultipartFile file) throws IOException {
        Image image = new Image();
        image.setName(file.getName());
        image.setOriginalFileName(file.getOriginalFilename());
        image.setContentType(file.getContentType());
        image.setSize(file.getSize());
        image.setBytes(file.getBytes());
        return image;
    }
}
