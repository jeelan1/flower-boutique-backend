package com.flowershop.backend.service;

import com.flowershop.backend.dto.ProductDTO;
import com.flowershop.backend.entity.Product;
import com.flowershop.backend.repository.ProductRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import org.springframework.data.domain.*;

import java.util.List;

@Service
public class ProductService {

    @Autowired
    private ProductRepository productRepository;

    // ✅ Save
    public Product saveProduct(Product product) {
        return productRepository.save(product);
    }

    // ✅ Pagination
    public Page<ProductDTO> getProductsPaginated(int page, int size) {

        Pageable pageable = PageRequest.of(page, size);

        return productRepository.findAll(pageable)
                .map(this::convertToDTO);
    }

    // ✅ FILTER + SORT + PAGINATION (MAIN FEATURE)
    public Page<ProductDTO> filterProducts(
            String category,
            String sortBy,
            String direction,
            int page,
            int size
    ) {

        Sort sort = Sort.by(Sort.Direction.fromString(direction), sortBy);
        Pageable pageable = PageRequest.of(page, size, sort);

        Page<Product> result;

        if (category != null && !category.equalsIgnoreCase("all")) {
            result = productRepository.findByCategory(category, pageable);
        } else {
            result = productRepository.findAll(pageable);
        }

        return result.map(this::convertToDTO);
    }

    // ✅ Category
    public List<Product> getByCategory(String category) {
        return productRepository.findByCategory(category);
    }

    // ✅ Get by ID
    public Product getById(Long id) {
        return productRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Product not found"));
    }

    // ✅ Update
    public Product updateProduct(Long id, Product updatedProduct) {

        Product existing = productRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Product not found"));

        existing.setName(updatedProduct.getName());
        existing.setDescription(updatedProduct.getDescription());
        existing.setImageUrl(updatedProduct.getImageUrl());

        existing.setPriceSmall(updatedProduct.getPriceSmall());
        existing.setPriceMedium(updatedProduct.getPriceMedium());
        existing.setPriceLarge(updatedProduct.getPriceLarge());

        existing.setCategory(updatedProduct.getCategory());

        return productRepository.save(existing);
    }

    // ✅ Delete
    public void deleteProduct(Long id) {
        productRepository.deleteById(id);
    }

    // ✅ DTO conversion
    public ProductDTO convertToDTO(Product product) {

        ProductDTO dto = new ProductDTO();

        dto.setId(product.getId());
        dto.setName(product.getName());
        dto.setCategory(product.getCategory());
        dto.setDescription(product.getDescription());
        dto.setImageUrl(product.getImageUrl());

        dto.setPriceSmall(product.getPriceSmall());
        dto.setPriceMedium(product.getPriceMedium());
        dto.setPriceLarge(product.getPriceLarge());

        return dto;
    }
}