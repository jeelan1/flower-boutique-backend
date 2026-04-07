package com.flowershop.backend.dto;

public class ProductDTO {

    private Long id;
    private String name;
    private String category;
    private String description;
    private String imageUrl;

    private Double priceSmall;
    private Double priceMedium;
    private Double priceLarge;

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public String getCategory() { return category; }
    public void setCategory(String category) { this.category = category; }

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
}
