package com.shopily.ecommerce_backend.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.shopily.ecommerce_backend.entity.Product;

public interface  ProductRepository extends JpaRepository<Product, Long> {
    
}
