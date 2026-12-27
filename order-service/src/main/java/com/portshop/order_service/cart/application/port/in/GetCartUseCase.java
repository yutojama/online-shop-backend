package com.portshop.order_service.cart.application.port.in;

import com.portshop.order_service.cart.domain.exception.CartNotFoundException;
import com.portshop.order_service.cart.domain.model.Cart;

/**
 * Defines the use case for retrieving the current user's cart.
 */
public interface GetCartUseCase {

    /**
     * Retrieves the cart belonging to the authenticated user.
     *
     * @return the user's cart
     * @throws CartNotFoundException if the user has no cart
     */

    Cart getCart();

}
