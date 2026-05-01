package com.shopily.ecommerce_backend.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.shopily.ecommerce_backend.dto.LoginRequest;
import com.shopily.ecommerce_backend.dto.RegisterRequest;
import com.shopily.ecommerce_backend.service.AuthService;

@RestController
@RequestMapping("/api/auth")
public class AuthController {

     @Autowired
    private AuthService authService;

    @PostMapping("/register")
    public String register(
            @RequestBody RegisterRequest request) {

        return authService.register(request);
    }

    @PostMapping("/login")
    public String login(
            @RequestBody LoginRequest request) {

        return authService.login(request);
    }
 
}
