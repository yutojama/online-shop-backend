package com.portshop.order_service.cart.application.port.in;

import com.portshop.order_service.cart.domain.model.Cart;

import java.util.UUID;

/**
 * Defines the use case for updating an item in the current user's cart.
 */
public interface UpdateCartItemUseCase {

    /**
     * Updates the quantity of a cart item.
     *
     * @param cartItemId the identifier of the cart item
     * @param quantity   the new quantity
     * @return the updated cart
     */
    Cart updateCartItem(UUID cartItemId, Integer quantity);

}
