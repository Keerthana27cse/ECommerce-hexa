package com.example.ecommerce.model;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Vendor {

    @Id
    @GeneratedValue(strategy=GenerationType.IDENTITY)
    private Long vendorId;

    @Column(nullable=false)
    private String name;

    private String city;
}
