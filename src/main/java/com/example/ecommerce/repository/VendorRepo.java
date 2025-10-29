package com.example.ecommerce.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.ecommerce.model.Vendor;

public interface VendorRepo  extends JpaRepository<Vendor,Long>{
    
}
