package com.portshop.order_service.cart.infrastructure.persistence.adapter;

import com.portshop.order_service.cart.application.port.out.CartRepository;
import com.portshop.order_service.cart.infrastructure.persistence.entity.CartEntity;
import com.portshop.order_service.cart.infrastructure.persistence.repository.CartJpaRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Repository;

import java.util.Optional;
import java.util.UUID;

@Repository
@RequiredArgsConstructor
public class CartPersistenceAdapter implements CartRepository {

    private final CartJpaRepository cartJpaRepository;

    @Override
    public Optional<CartEntity> findById(UUID id) {
        return Optional.empty();
    }

    @Override
    public Optional<CartEntity> findByUserId(String userId) {
        return Optional.empty();
    }

    @Override
    public Optional<CartEntity> save(CartEntity cart) {
        return Optional.empty();
    }
}
