package com.example.ecommerce.controller;

import java.util.List;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.ecommerce.dto.ProductInfoDto;
import com.example.ecommerce.service.CustomerProductService;

import lombok.AllArgsConstructor;

@RestController
@AllArgsConstructor
@RequestMapping("/api/customer")
public class CustomerProductController {

    private final CustomerProductService customerProductService;

    // Option 1: GET request (recommended)
    @GetMapping("/{customerId}/products")
    public ResponseEntity<List<ProductInfoDto>> getProductsByCustomer(
            @PathVariable Long customerId) {
        return ResponseEntity.ok(customerProductService.getProductsByCustomer(customerId));
    }

    // Option 2: POST request (if you want to send ID in body)
    @PostMapping("/products")
    public ResponseEntity<List<ProductInfoDto>> getProductsByCustomerPost(
            @RequestBody Long customerId) {
        return ResponseEntity.ok(customerProductService.getProductsByCustomer(customerId));
    }
}