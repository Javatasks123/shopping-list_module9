package com.example.shopping_list.repository;

import com.example.shopping_list.model.ShoppingItem;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ShoppingRepository extends JpaRepository<ShoppingItem, Long> {
}