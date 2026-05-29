package com.example.website.models;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import javax.persistence.*;

@Entity
@Table(name = "images")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Image {
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    
    private String name;
    
    @Column(name = "original_file_name")
    private String originalFileName;
    
    private Long size;
    
    @Column(name = "content_type")
    private String contentType;
    
    @Column(name = "is_preview_image")
    private boolean isPreviewImage;
    
    @Lob
    @Column(columnDefinition = "BYTEA")
    private byte[] bytes;
    
    @ManyToOne(fetch = FetchType.EAGER)
    @JoinColumn(name = "item_id")
    private Item item;
}
