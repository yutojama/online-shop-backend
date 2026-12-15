package com.portshop.order_service.cart.domain.exception;

import java.util.UUID;

public class CartNotFoundException extends RuntimeException {

    public CartNotFoundException(UUID cartId) {
        super("Cart not found with id:" + cartId);
    }

}
