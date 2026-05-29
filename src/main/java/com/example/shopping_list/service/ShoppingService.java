package com.example.shopping_list.service;

import com.example.shopping_list.model.ShoppingItem;
import com.example.shopping_list.repository.ShoppingRepository;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class ShoppingService {

    private final ShoppingRepository shoppingRepository;

    public ShoppingService(ShoppingRepository shoppingRepository) {
        this.shoppingRepository = shoppingRepository;
    }

    public List<ShoppingItem> getAllItems() {
        return shoppingRepository.findAll();
    }

    public ShoppingItem addItem(String name) {

        ShoppingItem item = new ShoppingItem();
        item.setName(name);
        item.setBought(false);
        return shoppingRepository.save(item);
    }

    public void deleteItem(Long id) {
        shoppingRepository.deleteById(id);
    }

    public void markBought(Long id) {

        ShoppingItem item = shoppingRepository.findById(id)
                .orElseThrow();
        item.setBought(true);
        shoppingRepository.save(item);
    }
}