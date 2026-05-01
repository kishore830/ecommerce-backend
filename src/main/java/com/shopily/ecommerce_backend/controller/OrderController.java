package com.shopily.ecommerce_backend.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.shopily.ecommerce_backend.entity.Order;
import com.shopily.ecommerce_backend.service.OrderService;

@RestController
@RequestMapping("/api/orders")
public class OrderController {

     @Autowired
    private OrderService orderService;

    @PostMapping("/place")
    public Order placeOrder(
            Authentication authentication) {

        String email =
                authentication.getName();

        return orderService.placeOrder(email);
    }

    @GetMapping
    public List<Order> getUserOrders(
            Authentication authentication) {

        String email =
                authentication.getName();

        return orderService.getUserOrders(email);
    }
    
}
