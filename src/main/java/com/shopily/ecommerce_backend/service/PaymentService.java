package com.shopily.ecommerce_backend.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.shopily.ecommerce_backend.entity.Order;
import com.shopily.ecommerce_backend.entity.Payment;
import com.shopily.ecommerce_backend.repository.OrderRepository;
import com.shopily.ecommerce_backend.repository.PaymentRepository;

@Service
public class PaymentService {

      @Autowired
    private PaymentRepository paymentRepository;

    @Autowired
    private OrderRepository orderRepository;

    public Payment makePayment(
            Long orderId,
            String paymentMethod) {

        Order order =
                orderRepository
                        .findById(orderId)
                        .orElseThrow();

        // Mock payment success
        Payment payment =
                Payment.builder()
                        .order(order)
                        .paymentMethod(paymentMethod)
                        .status("SUCCESS")
                        .build();

        // Update order status
        order.setStatus("PAID");

        orderRepository.save(order);

        return paymentRepository.save(payment);
    }
    
}
