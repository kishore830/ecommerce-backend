package com.shopily.ecommerce_backend.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.shopily.ecommerce_backend.entity.Cart;
import com.shopily.ecommerce_backend.service.CartService;

@RestController
@RequestMapping("/api/cart")

public class CartController {
      @Autowired
    private CartService cartService;

    @PostMapping("/add")
    public Cart addToCart(
            Authentication authentication,
            @RequestParam Long productId,
            @RequestParam Integer quantity) {

        String email =
                authentication.getName();

        return cartService.addToCart(
                email,
                productId,
                quantity);
    }

    @GetMapping
    public Cart getCart(
            Authentication authentication) {

        String email =
                authentication.getName();

        return cartService.getCart(email);
    }

    @DeleteMapping("/remove/{itemId}")
    public String removeItem(
            @PathVariable Long itemId) {

        cartService.removeItem(itemId);

        return "Item removed";
    }
}
