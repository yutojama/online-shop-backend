package com.portshop.order_service.cart.domain.exception;

import com.portshop.order_service.cart.domain.model.CartItem;

public class InsufficientStockException extends RuntimeException {
    public InsufficientStockException(CartItem item) {
        super("Insufficient stock for cartItem: " + item.getItemId() +
                " available stock: " + item.getAvailableQuantity());
    }
}
