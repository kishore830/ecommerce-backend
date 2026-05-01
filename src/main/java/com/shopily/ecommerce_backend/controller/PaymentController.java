package com.shopily.ecommerce_backend.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.shopily.ecommerce_backend.entity.Payment;
import com.shopily.ecommerce_backend.service.PaymentService;

@RestController
@RequestMapping("/api/payments")

public class PaymentController {
    
    @Autowired
    private PaymentService paymentService;

    @PostMapping("/pay")
    public Payment pay(
            @RequestParam Long orderId,
            @RequestParam String method) {

        return paymentService.makePayment(
                orderId,
                method);
    }
}
