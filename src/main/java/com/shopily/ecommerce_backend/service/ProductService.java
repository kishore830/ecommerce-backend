package com.shopily.ecommerce_backend.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.shopily.ecommerce_backend.entity.Product;
import com.shopily.ecommerce_backend.repository.ProductRepository;

@Service
public class ProductService {
     @Autowired
    private ProductRepository productRepository;

    public Product addProduct(Product product) {

        return productRepository.save(product);

    }

    public List<Product> getAllProducts() {

        return productRepository.findAll();

    }

    public Product getProductById(Long id) {

        return productRepository
                .findById(id)
                .orElseThrow(() ->
                        new RuntimeException(
                                "Product not found"));

    }

    public Product updateProduct(
            Long id,
            Product product) {

        Product existing =
                getProductById(id);

        existing.setName(product.getName());
        existing.setDescription(product.getDescription());
        existing.setPrice(product.getPrice());
        existing.setStockQuantity(
                product.getStockQuantity());

        return productRepository.save(existing);
    }

    public void deleteProduct(Long id) {

        productRepository.deleteById(id);

    }
}
