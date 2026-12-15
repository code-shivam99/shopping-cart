package com.example.shoppingcart.service;

import com.example.shoppingcart.model.Product;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.util.List;
import java.util.Optional;

@Service
public class ProductService {

    private final List<Product> products = List.of(
            new Product(1, "Laptop", new BigDecimal("55000.00")),
            new Product(2, "Smartphone", new BigDecimal("20000.00")),
            new Product(3, "Headphones", new BigDecimal("2500.00")),
            new Product(4, "Keyboard", new BigDecimal("1500.00")),
            new Product(5, "Mouse", new BigDecimal("800.00")),
            new Product(6, "USB Cable", new BigDecimal("250.00"))
    );

    public List<Product> findAll() {
        return products;
    }

    public Optional<Product> findById(long id) {
        return products.stream().filter(p -> p.getId() == id).findFirst();
    }
}
