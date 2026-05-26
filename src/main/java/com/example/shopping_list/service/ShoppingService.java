package com.example.shopping_list.service;

import com.example.shopping_list.model.ShoppingItem;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class ShoppingService {

    private final List<ShoppingItem> items = new ArrayList<>();
    private Long nextId = 1L;

    public List<ShoppingItem> getAllItems() {
        return items;
    }

    public ShoppingItem addItem(String name) {
        ShoppingItem item = new ShoppingItem(nextId++, name, false);
        items.add(item);
        return item;
    }

    public void deleteItem(Long id) {
        items.removeIf(item -> item.getId().equals(id));
    }

    public void markBought(Long id) {
        for (ShoppingItem item : items) {
            if (item.getId().equals(id)) {
                item.setBought(true);
            }
        }
    }
}