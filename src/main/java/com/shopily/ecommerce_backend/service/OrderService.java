package com.shopily.ecommerce_backend.service;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.shopily.ecommerce_backend.entity.Cart;
import com.shopily.ecommerce_backend.entity.CartItem;
import com.shopily.ecommerce_backend.entity.Order;
import com.shopily.ecommerce_backend.entity.OrderItem;
import com.shopily.ecommerce_backend.entity.User;
import com.shopily.ecommerce_backend.repository.CartRepository;
import com.shopily.ecommerce_backend.repository.OrderRepository;
import com.shopily.ecommerce_backend.repository.UserRepository;

@Service
public class OrderService {

      @Autowired
    private CartRepository cartRepository;

    @Autowired
    private OrderRepository orderRepository;

    @Autowired
    private UserRepository userRepository;

    public Order placeOrder(String email) {

        User user =
                userRepository
                        .findByEmail(email)
                        .orElseThrow();

        Cart cart =
                cartRepository
                        .findByUser(user)
                        .orElseThrow();

        List<OrderItem> orderItems =
                new ArrayList<>();

        double totalAmount = 0;

        Order order = Order.builder()
                .user(user)
                .status("PLACED")
                .createdAt(LocalDateTime.now())
                .build();

        for (CartItem cartItem : cart.getItems()) {

            OrderItem orderItem =
                    OrderItem.builder()
                            .order(order)
                            .product(cartItem.getProduct())
                            .quantity(cartItem.getQuantity())
                            .price(cartItem
                                    .getProduct()
                                    .getPrice())
                            .build();

            totalAmount +=
                    cartItem.getQuantity()
                            * cartItem.getProduct().getPrice();

            orderItems.add(orderItem);
        }

        order.setItems(orderItems);
        order.setTotalAmount(totalAmount);

        Order savedOrder =
                orderRepository.save(order);

        // Clear cart
        cart.getItems().clear();
        cartRepository.save(cart);

        return savedOrder;
    }

    public List<Order> getUserOrders(String email) {

        User user =
                userRepository
                        .findByEmail(email)
                        .orElseThrow();

        return orderRepository
                .findByUser(user);
    }
}
