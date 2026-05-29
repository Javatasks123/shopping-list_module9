package com.example.shopping_list;

import com.example.shopping_list.model.ShoppingItem;
import com.example.shopping_list.repository.ShoppingRepository;
import com.example.shopping_list.service.ShoppingService;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
public class ShoppingServiceTest {

    @Mock
    private ShoppingRepository shoppingRepository;

    @InjectMocks
    private ShoppingService shoppingService;

    @Test
    void addItem_ShouldCallRepositorySave() {

        ShoppingItem item = new ShoppingItem(1L, "Milk", false);
        when(shoppingRepository.save(any(ShoppingItem.class)))
                .thenReturn(item);

        ShoppingItem savedItem = shoppingService.addItem("Milk");
        assertEquals("Milk", savedItem.getName());

        verify(shoppingRepository, times(1))
                .save(any(ShoppingItem.class));
    }

    @Test
    void getAllItems_ShouldReturnRepositoryItems() {

        List<ShoppingItem> items = List.of(
                new ShoppingItem(1L, "Milk", false),
                new ShoppingItem(2L, "Bread", true)
        );
        when(shoppingRepository.findAll())
                .thenReturn(items);

        List<ShoppingItem> result = shoppingService.getAllItems();
        assertEquals(2, result.size());

        verify(shoppingRepository, times(1))
                .findAll();
    }
}