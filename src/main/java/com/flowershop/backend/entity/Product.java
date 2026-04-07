package com.flowershop.backend.entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.*;

@Entity
public class Product {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotBlank(message = "Product name is required")
    private String name;

    private String description;
    private String imageUrl;

    @NotNull(message = "Small price is required")
    @Min(value = 1, message = "Price must be greater than 0")
    private Double priceSmall;

    private Double priceMedium;
    private Double priceLarge;

    @NotBlank(message = "Category is required")
    private String category;

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }

    public String getImageUrl() { return imageUrl; }
    public void setImageUrl(String imageUrl) { this.imageUrl = imageUrl; }

    public Double getPriceSmall() { return priceSmall; }
    public void setPriceSmall(Double priceSmall) { this.priceSmall = priceSmall; }

    public Double getPriceMedium() { return priceMedium; }
    public void setPriceMedium(Double priceMedium) { this.priceMedium = priceMedium; }

    public Double getPriceLarge() { return priceLarge; }
    public void setPriceLarge(Double priceLarge) { this.priceLarge = priceLarge; }

    public String getCategory() { return category; }
    public void setCategory(String category) { this.category = category; }
}
