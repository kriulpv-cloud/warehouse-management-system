package com.example.website.models;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import javax.persistence.*;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "transfers")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Transfer {
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    
    @Column(name = "created_at")
    private LocalDateTime createdAt;
    
    @Column(nullable = false)
    private Integer quantity = 0;
    
    @ManyToOne(fetch = FetchType.EAGER)
    @JoinColumn(name = "from_stock_id", nullable = false)
    private Stock fromStock;
    
    @ManyToOne(fetch = FetchType.EAGER)
    @JoinColumn(name = "to_stock_id", nullable = false)
    private Stock toStock;
    
    @ManyToOne(fetch = FetchType.EAGER)
    @JoinColumn(name = "user_id", nullable = false)
    private User user;
    
    @OneToMany(mappedBy = "transfer", cascade = CascadeType.ALL, fetch = FetchType.LAZY)
    private List<TransferItem> transferItems = new ArrayList<>();
    
    @PrePersist
    protected void onCreate() {
        createdAt = LocalDateTime.now();
    }
    
    public void addTransferItem(TransferItem transferItem) {
        transferItem.setTransfer(this);
        transferItems.add(transferItem);
    }
    
    public int getListSize() {
        return transferItems.size();
    }
}
