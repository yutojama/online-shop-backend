package com.portshop.order_service.cart.application.port.in;

import com.portshop.order_service.cart.domain.model.Cart;

import java.util.UUID;

/**
 * Defines the use case for creating a shopping cart.
 */
public interface CreateCartUseCase {

    /**
     * Creates a shopping cart for the specified user.
     *
     * @return the newly created cart
     */
    Cart createCart();

}
