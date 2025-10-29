package com.example.ecommerce.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import com.example.ecommerce.dto.CustomerPurchaseCountDto;
import com.example.ecommerce.model.Customer;

public interface CustomerRepo extends JpaRepository<Customer, Long> {

   @Query("""
    SELECT new com.example.ecommerce.dto.CustomerPurchaseCountDto(
        c.customerId, c.name, COUNT(cp.product.id))
    FROM Customer c
    LEFT JOIN CustomerProduct cp ON cp.customer = c
    GROUP BY c.customerId, c.name
""")
List<CustomerPurchaseCountDto> getCustomerWithProductCount();
}

