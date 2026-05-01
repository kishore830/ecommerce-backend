package com.shopily.ecommerce_backend.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.shopily.ecommerce_backend.entity.CartItem;

public interface CartItemRepository extends JpaRepository<CartItem, Long> {
    
}
