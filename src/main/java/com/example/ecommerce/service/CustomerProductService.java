package com.example.ecommerce.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.example.ecommerce.dto.ProductInfoDto;
import com.example.ecommerce.repository.CustomerProductRepo;

import lombok.AllArgsConstructor;

    
    
@Service
@AllArgsConstructor
public class CustomerProductService {

    private final CustomerProductRepo customerProductRepo;

    public List<ProductInfoDto> getProductsByCustomer(Long customerId) {
        return customerProductRepo.getProductsByCustomer(customerId);
    }
}

