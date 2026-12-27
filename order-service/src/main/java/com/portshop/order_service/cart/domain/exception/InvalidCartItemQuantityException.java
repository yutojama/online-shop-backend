package com.portshop.order_service.cart.domain.exception;

public class InvalidCartItemQuantityException extends RuntimeException {
    public InvalidCartItemQuantityException(Integer quantity) {
        super("Invalid cart item quantity: " + quantity);
    }
}
