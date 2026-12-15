package com.example.shoppingcart.service;

import com.example.shoppingcart.model.Cart;
import com.example.shoppingcart.model.CartItem;
import com.example.shoppingcart.model.Product;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.Map;

@Service
public class CartService {

    private final ProductService productService;
    private final Map<Long, CartItem> items = new LinkedHashMap<>();

    public CartService(ProductService productService) {
        this.productService = productService;
    }

    public synchronized Cart getCart() {
        return new Cart(new ArrayList<>(items.values()));
    }

    public synchronized Cart addItem(long productId, int quantity) {
        if (quantity <= 0) {
            throw new IllegalArgumentException("Quantity must be greater than zero");
        }
        Product product = productService.findById(productId)
                .orElseThrow(() -> new IllegalArgumentException("Product not found: " + productId));
        CartItem existing = items.get(productId);
        if (existing == null) {
            items.put(productId, new CartItem(product, quantity));
        } else {
            existing.setQuantity(existing.getQuantity() + quantity);
        }
        return getCart();
    }

    public synchronized Cart updateQuantity(long productId, int quantity) {
        CartItem existing = items.get(productId);
        if (existing == null) {
            throw new IllegalArgumentException("Item not in cart: " + productId);
        }
        if (quantity <= 0) {
            items.remove(productId);
        } else {
            existing.setQuantity(quantity);
        }
        return getCart();
    }

    public synchronized Cart removeItem(long productId) {
        items.remove(productId);
        return getCart();
    }

    public synchronized void clear() {
        items.clear();
    }
}
