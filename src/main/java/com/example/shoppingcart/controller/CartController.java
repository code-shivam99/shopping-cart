package com.example.shoppingcart.controller;

import com.example.shoppingcart.model.Cart;
import com.example.shoppingcart.service.CartService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

@RestController
@RequestMapping("/api/cart")
public class CartController {

    private final CartService cartService;

    public CartController(CartService cartService) {
        this.cartService = cartService;
    }

    @GetMapping
    public Cart view() {
        return cartService.getCart();
    }

    @PostMapping("/items")
    public Cart add(@RequestParam long productId, @RequestParam(defaultValue = "1") int quantity) {
        return cartService.addItem(productId, quantity);
    }

    @PutMapping("/items/{productId}")
    public Cart update(@PathVariable long productId, @RequestParam int quantity) {
        return cartService.updateQuantity(productId, quantity);
    }

    @DeleteMapping("/items/{productId}")
    public Cart remove(@PathVariable long productId) {
        return cartService.removeItem(productId);
    }

    @DeleteMapping
    public ResponseEntity<Void> clear() {
        cartService.clear();
        return ResponseEntity.noContent().build();
    }

    @ExceptionHandler(IllegalArgumentException.class)
    public ResponseEntity<Map<String, String>> badRequest(IllegalArgumentException ex) {
        return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(Map.of("error", ex.getMessage()));
    }
}
