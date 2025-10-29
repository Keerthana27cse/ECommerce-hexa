package com.example.ecommerce.dto;

import com.example.ecommerce.enums.Offer;

import jakarta.validation.constraints.*;

public record ProductReqDto(
        @NotBlank(message = "Title is required")
        String title,

        @NotBlank(message = "Description is required")
        @Size(max = 1000, message = "Description must be at most 1000 characters")
        String description,
        
        @NotNull(message = "Price is required")
        @Positive(message = "Price must be positive")
        Double price,

        @NotNull(message = "Offer is required")
        Offer offer,

        @NotNull(message = "Category ID is required")
        Long categoryId,

        @NotNull(message = "Vendor ID is required")
        Long vendorId
) {}
