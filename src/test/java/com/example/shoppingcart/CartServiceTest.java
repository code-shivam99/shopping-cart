package com.example.shoppingcart;

import com.example.shoppingcart.model.Cart;
import com.example.shoppingcart.service.CartService;
import com.example.shoppingcart.service.ProductService;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.math.BigDecimal;

import static org.junit.jupiter.api.Assertions.*;

class CartServiceTest {

    private CartService cartService;

    @BeforeEach
    void setUp() {
        cartService = new CartService(new ProductService());
    }

    @Test
    void emptyCartHasZeroTotal() {
        Cart cart = cartService.getCart();
        assertEquals(0, cart.getTotalItems());
        assertEquals(0, BigDecimal.ZERO.compareTo(cart.getTotal()));
    }

    @Test
    void addingSameProductIncreasesQuantity() {
        cartService.addItem(5, 1);
        Cart cart = cartService.addItem(5, 2);
        assertEquals(1, cart.getItems().size());
        assertEquals(3, cart.getTotalItems());
        assertEquals(0, new BigDecimal("2400.00").compareTo(cart.getTotal()));
    }

    @Test
    void updateToZeroRemovesItem() {
        cartService.addItem(1, 1);
        Cart cart = cartService.updateQuantity(1, 0);
        assertTrue(cart.getItems().isEmpty());
    }

    @Test
    void removeItemWorks() {
        cartService.addItem(2, 1);
        cartService.addItem(3, 1);
        Cart cart = cartService.removeItem(2);
        assertEquals(1, cart.getItems().size());
    }

    @Test
    void unknownProductIsRejected() {
        assertThrows(IllegalArgumentException.class, () -> cartService.addItem(999, 1));
    }

    @Test
    void invalidQuantityIsRejected() {
        assertThrows(IllegalArgumentException.class, () -> cartService.addItem(1, 0));
    }
}
