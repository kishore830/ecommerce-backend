package com.shopily.ecommerce_backend.service;

import java.util.ArrayList;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.shopily.ecommerce_backend.entity.Cart;
import com.shopily.ecommerce_backend.entity.CartItem;
import com.shopily.ecommerce_backend.entity.Product;
import com.shopily.ecommerce_backend.entity.User;
import com.shopily.ecommerce_backend.repository.CartItemRepository;
import com.shopily.ecommerce_backend.repository.CartRepository;
import com.shopily.ecommerce_backend.repository.ProductRepository;
import com.shopily.ecommerce_backend.repository.UserRepository;

@Service
public class CartService {

      @Autowired
    private CartRepository cartRepository;

    @Autowired
    private ProductRepository productRepository;

    @Autowired
    private UserRepository userRepository;

    public Cart addToCart(
            String email,
            Long productId,
            Integer quantity) {

        User user =
                userRepository
                        .findByEmail(email)
                        .orElseThrow();

        Cart cart =
                cartRepository
                        .findByUser(user)
                        .orElseGet(() -> {

                            Cart newCart =
                                    Cart.builder()
                                            .user(user)
                                            .items(new ArrayList<>())
                                            .build();

                            return cartRepository.save(newCart);
                        });

        Product product =
                productRepository
                        .findById(productId)
                        .orElseThrow();

        CartItem item =
                CartItem.builder()
                        .cart(cart)
                        .product(product)
                        .quantity(quantity)
                        .build();

        cart.getItems().add(item);

        return cartRepository.save(cart);
    }

    public Cart getCart(String email) {

        User user =
                userRepository
                        .findByEmail(email)
                        .orElseThrow();

        return cartRepository
                .findByUser(user)
                .orElseThrow();
    }

    public void removeItem(Long itemId) {

        cartItemRepository.deleteById(itemId);

    }

    @Autowired
    private CartItemRepository cartItemRepository;
    
}
