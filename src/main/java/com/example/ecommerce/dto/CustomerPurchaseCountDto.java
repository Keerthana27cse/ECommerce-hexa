package com.example.ecommerce.dto;


public record CustomerPurchaseCountDto(
        Long customerId,
        String customerName,
        Long numberOfProductsBought
) {}
