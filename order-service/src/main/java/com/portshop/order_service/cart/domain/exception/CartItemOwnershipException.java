package com.portshop.order_service.cart.domain.exception;

import java.util.UUID;

public class CartItemOwnershipException extends RuntimeException {

    public CartItemOwnershipException(UUID itemId) {
        super("Cart item does not belong to this cart: " + itemId);
    }

}
