package com.flowershop.backend.entity;

import jakarta.persistence.*;

@Entity
@Table(name = "cart_item") // ✅ explicit table name (good practice)
public class CartItem {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    // ✅ product reference
    private Long productId;

    private String productName;

    // ✅ size (SMALL / MEDIUM / LARGE)
    private String size;

    // ✅ price stored as Double (FINAL FIX)
    private Double price;

    // ✅ quantity (use Integer for consistency)
    private Integer quantity;

    // ---------- GETTERS & SETTERS ----------

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public Long getProductId() {
        return productId;
    }

    public void setProductId(Long productId) {
        this.productId = productId;
    }

    public String getProductName() {
        return productName;
    }

    public void setProductName(String productName) {
        this.productName = productName;
    }

    public String getSize() {
        return size;
    }

    public void setSize(String size) {
        this.size = size;
    }

    public Double getPrice() {
        return price;
    }

    public void setPrice(Double price) {
        this.price = price;
    }

    public Integer getQuantity() {
        return quantity;
    }

    public void setQuantity(Integer quantity) {
        this.quantity = quantity;
    }
}