package com.portshop.order_service.cart.infrastructure.persistence.adapter;

import com.portshop.order_service.cart.application.port.out.CartRepository;
import com.portshop.order_service.cart.domain.exception.CartNotFoundException;
import com.portshop.order_service.cart.domain.model.Cart;
import com.portshop.order_service.cart.infrastructure.persistence.entity.CartEntity;
import com.portshop.order_service.cart.infrastructure.persistence.mapper.CartPersistenceMapper;
import com.portshop.order_service.cart.infrastructure.persistence.repository.CartJpaRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Repository;

import java.util.Optional;
import java.util.UUID;

@Repository
@RequiredArgsConstructor
public class CartPersistenceAdapter implements CartRepository {

    private final CartJpaRepository cartJpaRepository;
    private final CartPersistenceMapper mapper;

    /**
     * Retrieves a cart by its unique identifier.
     *
     * @param cartId the unique identifier of the cart
     * @return an {@link Optional} containing the cart if found, or empty otherwise
     */
    @Override
    public Optional<Cart> findById(UUID cartId) {
        return cartJpaRepository.findById(cartId).map(mapper::toDomain);
    }

    /**
     * Retrieves a cart belonging to a specific user.
     *
     * @param userId the identifier of the cart owner
     * @return an {@link Optional} containing the cart if found, or empty otherwise
     */
    @Override
    public Optional<Cart> findByUserId(UUID userId) {
        return cartJpaRepository.findByUserId(userId).map(mapper::toDomain);
    }

    /**
     * Saves a cart by creating a new persistence entity or updating an existing one.
     *
     * <p>For new carts, creates a new entity. For existing carts, retrieves the
     * corresponding entity and synchronizes it with the domain model before saving.</p>
     *
     * @param cart the domain cart to save
     * @return an {@link Optional} containing the saved cart
     * @throws CartNotFoundException if an existing cart cannot be found
     */
    @Override
    public Cart save(Cart cart) {

        CartEntity entity;

        if(cart.getId() == null){

            /* Cart is new */
            entity = mapper.toNewEntity(cart);

        } else {

            /* Cart already exists.
              -> update the cart
             */
            entity = cartJpaRepository.findById(cart.getId())
                    .orElseThrow(() -> new CartNotFoundException(cart.getId()));

            mapper.updateEntityFromDomain(cart, entity);
        }

        CartEntity savedEntity = cartJpaRepository.save(entity);

        return mapper.toDomain(savedEntity);

    }

    /**
     * Deletes a cart by its unique identifier.
     *
     * @param cartId the unique identifier of the cart to delete
     * @throws CartNotFoundException if no cart exists with the given identifier
     */
    @Override
    public void deleteById(UUID cartId) {

        CartEntity entity = cartJpaRepository.findById(cartId)
                .orElseThrow(() -> new CartNotFoundException(cartId));

        cartJpaRepository.delete(entity);

    }

}
