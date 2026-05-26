package com.example.shopping_list.controller;

import com.example.shopping_list.model.ShoppingItem;
import com.example.shopping_list.service.ShoppingService;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/items")
public class ShoppingController {

    private final ShoppingService shoppingService;

    public ShoppingController(ShoppingService shoppingService) {
        this.shoppingService = shoppingService;
    }

    @GetMapping
    public List<ShoppingItem> getItems() {
        return shoppingService.getAllItems();
    }

    @PostMapping
    public ShoppingItem addItem(@RequestBody Map<String, String> body) {
        return shoppingService.addItem(body.get("name"));
    }

    @DeleteMapping("/{id}")
    public void deleteItem(@PathVariable Long id) {
        shoppingService.deleteItem(id);
    }

    @PutMapping("/{id}/buy")
    public void markBought(@PathVariable Long id) {
        shoppingService.markBought(id);
    }
}