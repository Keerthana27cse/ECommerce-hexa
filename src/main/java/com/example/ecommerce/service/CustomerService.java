package com.example.ecommerce.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.example.ecommerce.dto.CustomerPurchaseCountDto;
import com.example.ecommerce.repository.CustomerRepo;

import lombok.AllArgsConstructor;

@Service
@AllArgsConstructor
public class CustomerService {

    private final CustomerRepo customerRepo;

    public List<CustomerPurchaseCountDto> getCustomerWithProductCount() {
        return customerRepo.getCustomerWithProductCount();
    }
}