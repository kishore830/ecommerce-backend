package com.shopily.ecommerce_backend.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.shopily.ecommerce_backend.entity.Order;
import com.shopily.ecommerce_backend.entity.User;

public interface OrderRepository  extends JpaRepository<Order, Long> {
     List<Order> findByUser(User user);
}
