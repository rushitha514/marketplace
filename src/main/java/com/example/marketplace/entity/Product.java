package com.example.marketplace.entity;

import jakarta.persistence.*;
import lombok.Data;

import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "products")
@Data
public class Product {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToMany
    @JoinTable(
            name="product_seller",
            joinColumns=@JoinColumn(name="product_id"),
            inverseJoinColumns= @JoinColumn(name="seller_id")
    )
    private List<Seller> sellers=new ArrayList<>();

    private String productName;

    private String category;

    private Double price;

    private Integer quantity;

    private String imageUrl;

    private String productDescription;

    private Boolean available;

}