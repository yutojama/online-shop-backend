package com.portshop.order_service.cart.application.port.in;

/**
 * Defines the use case for deleting the current user's cart.
 */
public interface DeleteCartUseCase {

    /**
     * Deletes the current user's cart.
     */
    void deleteCart();

}
