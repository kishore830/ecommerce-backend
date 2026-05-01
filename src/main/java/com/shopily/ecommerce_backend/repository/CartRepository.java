package com.shopily.ecommerce_backend.repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.shopily.ecommerce_backend.entity.Cart;
import com.shopily.ecommerce_backend.entity.User;

public interface CartRepository  extends JpaRepository<Cart, Long> {
    Optional<Cart> findByUser(User user);
}
