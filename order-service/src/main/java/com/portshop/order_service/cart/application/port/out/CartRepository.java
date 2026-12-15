package com.portshop.order_service.cart.application.port.out;

import com.portshop.order_service.cart.domain.model.Cart;

import java.util.Optional;
import java.util.UUID;

public interface CartRepository {

    Optional<Cart> findById(UUID cartId);

    Optional<Cart> findByUserId(UUID userId);

    Cart save(Cart cart);

    void deleteById(UUID cartId);

}
