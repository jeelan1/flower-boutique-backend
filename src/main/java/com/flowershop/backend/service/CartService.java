package com.flowershop.backend.service;

import com.flowershop.backend.entity.CartItem;
import com.flowershop.backend.entity.Product;
import com.flowershop.backend.repository.CartItemRepository;
import com.flowershop.backend.repository.ProductRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.*;

@Service
public class CartService {

    @Autowired
    private CartItemRepository cartItemRepository;

    @Autowired
    private ProductRepository productRepository;

    // ✅ ADD / MERGE CART (FINAL CLEAN VERSION)
    public CartItem addToCart(CartItem item) {

        System.out.println("ADD TO CART -> productId: " + item.getProductId()
                + ", size: " + item.getSize()
                + ", qty: " + item.getQuantity());

        Product product = productRepository.findById(item.getProductId())
                .orElseThrow(() -> new RuntimeException("Product not found"));

        // ✅ normalize size
        String size = item.getSize() != null ? item.getSize().toUpperCase() : "";

        // ✅ merge existing items
        List<CartItem> existingItems = cartItemRepository.findAll();

        for (CartItem existing : existingItems) {
            if (existing.getProductId().equals(item.getProductId()) &&
                Objects.equals(existing.getSize(), size)) {

                existing.setQuantity(existing.getQuantity() + item.getQuantity());
                return cartItemRepository.save(existing);
            }
        }

        // ✅ set product details
        item.setProductName(product.getName());
        item.setSize(size);

        // 🔥 FINAL FIX → ONLY DOUBLE
        Double price;

        if ("SMALL".equals(size)) {
            price = product.getPriceSmall();
        } else if ("MEDIUM".equals(size)) {
            price = product.getPriceMedium();
        } else if ("LARGE".equals(size)) {
            price = product.getPriceLarge();
        } else {
            price = product.getPriceSmall();
        }

        if (price == null) {
            throw new RuntimeException("Price not found for size: " + size);
        }

        item.setPrice(price); // ✅ NO conversion, NO Integer

        System.out.println("FINAL -> size: " + size + ", price: " + price);

        return cartItemRepository.save(item);
    }

    // ✅ UPDATE QUANTITY
    public CartItem updateQuantity(Long id, int quantity) {

        CartItem item = cartItemRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Cart item not found"));

        item.setQuantity(quantity);

        return cartItemRepository.save(item);
    }

    // ✅ GET CART
    public List<Map<String, Object>> getCartItems() {

        List<CartItem> cartItems = cartItemRepository.findAll();
        List<Map<String, Object>> response = new ArrayList<>();

        for (CartItem item : cartItems) {

            Map<String, Object> data = new HashMap<>();

            data.put("id", item.getId());
            data.put("productId", item.getProductId());
            data.put("quantity", item.getQuantity());
            data.put("size", item.getSize());
            data.put("price", item.getPrice());
            data.put("productName",
                    item.getProductName() != null ? item.getProductName() : "Unknown");

            response.add(data);
        }

        return response;
    }

    // ✅ REMOVE
    public void removeItem(Long id) {
        cartItemRepository.deleteById(id);
    }
}