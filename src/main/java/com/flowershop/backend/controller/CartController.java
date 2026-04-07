package com.flowershop.backend.controller;

import com.flowershop.backend.entity.CartItem;
import com.flowershop.backend.service.CartService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/cart")
@CrossOrigin
public class CartController {

    @Autowired
    private CartService cartService;

    // ✅ ADD
    @PostMapping
    public CartItem addToCart(@RequestBody CartItem item) {
        return cartService.addToCart(item);
    }

    // ✅ GET
    @GetMapping
    public List<Map<String, Object>> getCartItems() {
        return cartService.getCartItems();
    }

    // ✅ UPDATE (+ / -)
    @PutMapping("/{id}")
    public CartItem updateQuantity(
            @PathVariable Long id,
            @RequestBody Map<String, Integer> body) {

        Integer quantity = body.get("quantity");

        if (quantity == null || quantity <= 0) {
            throw new RuntimeException("Invalid quantity");
        }

        return cartService.updateQuantity(id, quantity);
    }

    // ✅ DELETE
    @DeleteMapping("/{id}")
    public void removeItem(@PathVariable Long id) {
        cartService.removeItem(id);
    }
}