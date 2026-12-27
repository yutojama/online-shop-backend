package com.portshop.order_service.cart.application.service;

import com.portshop.order_service.cart.application.port.in.CreateCartUseCase;
import com.portshop.order_service.cart.application.port.out.CartRepository;
import com.portshop.order_service.cart.application.port.out.CurrentUserPort;
import com.portshop.order_service.cart.domain.exception.CartAlreadyExistsException;
import com.portshop.order_service.cart.domain.model.Cart;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.UUID;

/**
 * Application service responsible for creating shopping carts.
 *
 * <p>Implements the {@link CreateCartUseCase} inbound port and coordinates
 * cart creation using the cart repository and current user port.</p>
 *
 * <p>Ensures that each user can have only one cart.</p>
 */
@Service
@RequiredArgsConstructor
public class CreateCartService implements CreateCartUseCase {

    private final CartRepository cartRepository;
    private final CurrentUserPort currentUserPort;

    /**
     * Creates a shopping cart for the currently authenticated user.
     *
     * <p>Checks whether the user already owns a cart before creating
     * and saving a new one.</p>
     *
     * @return the newly created cart
     * @throws CartAlreadyExistsException if the user already has a cart
     */
    @Override
    @Transactional
    public Cart createCart() {

        UUID userId = currentUserPort.getCurrentUserId();

        // Check whether the user already has a cart
        if(cartRepository.findByUserId(userId).isPresent()){
            throw new CartAlreadyExistsException(userId);
        }

        Cart cart = Cart.builder()
                .userId(userId)
                .build();

        return cartRepository.save(cart);

    }

}
