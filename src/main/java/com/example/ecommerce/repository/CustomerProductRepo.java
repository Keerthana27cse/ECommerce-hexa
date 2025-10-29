package com.example.ecommerce.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import com.example.ecommerce.dto.ProductInfoDto;
import com.example.ecommerce.model.CustomerProduct;

public interface CustomerProductRepo extends JpaRepository<CustomerProduct, Long> {
     @Query("""
        SELECT new com.example.ecommerce.dto.ProductInfoDto(
            p.id, p.title, p.price, 
            c.name, v.name, v.city)
        FROM CustomerProduct cp
        JOIN cp.product p
        JOIN p.category c
        JOIN p.vendor v
        WHERE cp.customer.customerId = :customerId
        """)
    List<ProductInfoDto> getProductsByCustomer(Long customerId);
}
    

