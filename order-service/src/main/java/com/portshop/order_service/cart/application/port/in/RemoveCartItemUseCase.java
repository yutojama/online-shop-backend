package com.portshop.order_service.cart.application.port.in;

import com.portshop.order_service.cart.domain.model.Cart;

import java.util.UUID;

/**
 * Defines the use case for removing an item from the current user's cart.
 */
public interface RemoveCartItemUseCase {

    /**
     * Removes an item from the current user's cart.
     *
     * @param cartItemId the identifier of the cart item to remove
     * @return
     */
    Cart removeCartItem(UUID cartItemId);

}
