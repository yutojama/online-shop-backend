package com.portshop.order_service.cart.infrastructure.persistence.repository;

import com.portshop.order_service.cart.infrastructure.persistence.entity.CartEntity;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;
import java.util.UUID;

public interface CartJpaRepository extends JpaRepository<CartEntity, UUID> {

    Optional<CartEntity> findById(UUID cartId);
    Optional<CartEntity> findByUserId(UUID userId);

}
