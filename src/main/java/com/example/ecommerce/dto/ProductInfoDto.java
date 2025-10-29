package com.example.ecommerce.dto;

public record ProductInfoDto(
        Long productId,
        String productTitle,
        Double price,
        String categoryName,
        String vendorName,
        String vendorCity
) {}
