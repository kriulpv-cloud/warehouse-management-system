package com.example.website.models;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import javax.persistence.*;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "write_offs")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class WriteOff {
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    
    @Column(name = "created_at")
    private LocalDateTime createdAt;
    
    @Column(nullable = false)
    private Integer quantity = 0;
    
    @ManyToOne(fetch = FetchType.EAGER)
    @JoinColumn(name = "stock_id", nullable = false)
    private Stock stock;
    
    @ManyToOne(fetch = FetchType.EAGER)
    @JoinColumn(name = "user_id", nullable = false)
    private User user;
    
    @OneToMany(mappedBy = "writeOff", cascade = CascadeType.ALL, fetch = FetchType.LAZY)
    private List<WriteOffItem> writeOffItems = new ArrayList<>();
    
    @PrePersist
    protected void onCreate() {
        createdAt = LocalDateTime.now();
    }
    
    public void addWriteOffItem(WriteOffItem writeOffItem) {
        writeOffItem.setWriteOff(this);
        writeOffItems.add(writeOffItem);
    }
    
    public int getListSize() {
        return writeOffItems.size();
    }
}
