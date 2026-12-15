package com.portshop.order_service.cart.domain.exception;

import java.util.UUID;

public class CartAlreadyExistsException extends RuntimeException {
    public CartAlreadyExistsException(UUID userId) {
        super("Cart already exists for user with Id: " + userId);
    }
}
