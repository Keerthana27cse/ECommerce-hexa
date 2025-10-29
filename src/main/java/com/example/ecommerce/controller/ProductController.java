package com.example.ecommerce.controller;

import lombok.AllArgsConstructor;
import org.springframework.web.bind.annotation.*;

import com.example.ecommerce.dto.ProductInfoDto;
import com.example.ecommerce.service.ProductService;

import java.util.List;

@RestController
@AllArgsConstructor
@RequestMapping("/api/product")
public class ProductController {

    private final ProductService productService;

    @GetMapping("/info")
    public List<ProductInfoDto> getProductInfo(
            @RequestParam(required = false, defaultValue = "0") String page,
            @RequestParam(required = false, defaultValue = "10") String size) {
        return productService.getProductInfoWithCategoryAndVendor(page, size);
    }
}
