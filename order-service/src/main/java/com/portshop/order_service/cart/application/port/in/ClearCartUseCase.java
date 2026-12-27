package com.portshop.order_service.cart.application.port.in;

import com.portshop.order_service.cart.domain.model.Cart;

/**
 * Defines the use case for clearing the current user's cart.
 */
public interface ClearCartUseCase {

    /**
     * Removes all items from the current user's cart.
     *
     * @return
     */
    Cart clearCart();

}
