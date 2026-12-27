package com.portshop.order_service.cart.application.port.in;

import com.portshop.order_service.cart.domain.model.Cart;

import java.util.UUID;

/**
 * Defines the use case for adding an item to the current user's cart.
 */
public interface AddCartItemUseCase {

    /**
     * Adds an item to the current user's cart.
     *
     * @param itemId   the identifier of the product variant
     * @param quantity the quantity to add
     * @return the updated cart
     */
    Cart addCartItem(UUID itemId, Integer quantity);

}
