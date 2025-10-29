package com.example.ecommerce.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import com.example.ecommerce.dto.ProductInfoDto;
import com.example.ecommerce.model.Product;

public interface ProductRepo extends JpaRepository<Product, Long> {

   @Query("""
    SELECT new com.example.ecommerce.dto.ProductInfoDto(
        p.id, p.title, p.price, c.name, v.name, v.city)
    FROM Product p
    JOIN p.category c
    JOIN p.vendor v
""")
List<ProductInfoDto> getProductInfoWithCategoryAndVendor(org.springframework.data.domain.Pageable pageable);

}
