package com.portshop.order_service.cart.domain.exception;

import java.util.UUID;

public class CartItemNotFoundException extends RuntimeException {
    public CartItemNotFoundException(UUID cartItemId) {
        super("Could not find cart item with id: " + cartItemId);
    }
}
