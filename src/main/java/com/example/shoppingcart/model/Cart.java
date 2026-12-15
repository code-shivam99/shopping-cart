package com.example.shoppingcart.model;

import java.math.BigDecimal;
import java.util.List;

public class Cart {
    private final List<CartItem> items;
    private final int totalItems;
    private final BigDecimal total;

    public Cart(List<CartItem> items) {
        this.items = items;
        this.totalItems = items.stream().mapToInt(CartItem::getQuantity).sum();
        this.total = items.stream().map(CartItem::getSubtotal).reduce(BigDecimal.ZERO, BigDecimal::add);
    }

    public List<CartItem> getItems() { return items; }
    public int getTotalItems() { return totalItems; }
    public BigDecimal getTotal() { return total; }
}
