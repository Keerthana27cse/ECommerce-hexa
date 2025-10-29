package com.example.ecommerce.model;

import java.time.Instant;

import org.hibernate.annotations.CreationTimestamp;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
@Table(name = "customer_products")
public class CustomerProduct {

    @Id
    @GeneratedValue(strategy=GenerationType.IDENTITY)
    private Long id;

    @ManyToOne //@JoinColumn(name = "customer_id")
    private Customer customer;

    @ManyToOne //@JoinColumn(name = "product_id")
    private Product product;

    @CreationTimestamp
    private Instant dateOfPurchase;  
}
