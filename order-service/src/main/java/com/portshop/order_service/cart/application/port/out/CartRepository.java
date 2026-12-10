package com.portshop.order_service.cart.application.port.out;

import com.portshop.order_service.cart.infrastructure.persistence.entity.CartEntity;

import java.util.Optional;
import java.util.UUID;

public interface CartRepository {

    Optional<CartEntity> findById(UUID id);

    Optional<CartEntity> findByUserId(String userId);

    Optional<CartEntity> save(CartEntity cart);

}
