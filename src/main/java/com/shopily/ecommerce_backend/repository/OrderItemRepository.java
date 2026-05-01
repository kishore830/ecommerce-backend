package com.shopily.ecommerce_backend.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.shopily.ecommerce_backend.entity.OrderItem;

public interface OrderItemRepository  extends JpaRepository<OrderItem, Long>{
    
}
