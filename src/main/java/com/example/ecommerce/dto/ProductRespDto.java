package com.example.ecommerce.dto;

import com.example.ecommerce.enums.Offer;

public record ProductRespDto(
        Long id,
        String title,
        String description,
        Double price,
        Offer offer,
        String categoryName,
        String vendorName,
        String vendorCity
) {}
