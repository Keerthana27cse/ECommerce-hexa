package com.example.ecommerce.service;

import com.example.ecommerce.dto.ProductInfoDto;
import com.example.ecommerce.repository.ProductRepo;

import lombok.AllArgsConstructor;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@AllArgsConstructor
public class ProductService {

    private final ProductRepo productRepository;

    public List<ProductInfoDto> getProductInfoWithCategoryAndVendor(String page, String size) {
        Pageable pageable = PageRequest.of(Integer.parseInt(page), Integer.parseInt(size));
        return productRepository.getProductInfoWithCategoryAndVendor(pageable);
    }
}