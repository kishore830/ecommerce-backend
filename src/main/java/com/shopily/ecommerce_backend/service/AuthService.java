package com.shopily.ecommerce_backend.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import com.shopily.ecommerce_backend.config.JwtUtil;
import com.shopily.ecommerce_backend.dto.LoginRequest;
import com.shopily.ecommerce_backend.dto.RegisterRequest;
import com.shopily.ecommerce_backend.entity.Role;
import com.shopily.ecommerce_backend.entity.User;
import com.shopily.ecommerce_backend.repository.UserRepository;

@Service
public class AuthService {
    
     @Autowired
    private UserRepository userRepository;

    @Autowired
    private PasswordEncoder passwordEncoder;

    @Autowired
    private JwtUtil jwtUtil;

    public String register(
            RegisterRequest request) {

         Role role = Role.USER;

    // allow admin creation manually
    if (request.getEmail().contains("admin")) {
        role = Role.ADMIN;
    }

    User user = User.builder()
            .name(request.getName())
            .email(request.getEmail())
            .password(
                    passwordEncoder.encode(
                            request.getPassword()))
            .role(role)
            .build();

    userRepository.save(user);

    return "User Registered Successfully";
    }

    public String login(
            LoginRequest request) {

        User user =
                userRepository
                        .findByEmail(request.getEmail())
                        .orElseThrow();

        if (passwordEncoder.matches(
                request.getPassword(),
                user.getPassword())) {

            return jwtUtil.generateToken(
                    user.getEmail());
        }

        throw new RuntimeException(
                "Invalid Password");
    }
}
