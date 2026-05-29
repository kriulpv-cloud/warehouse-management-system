package com.example.website.repositories;

import com.example.website.models.WriteOffItem;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface WriteOffItemRepository extends JpaRepository<WriteOffItem, Long> {
}
