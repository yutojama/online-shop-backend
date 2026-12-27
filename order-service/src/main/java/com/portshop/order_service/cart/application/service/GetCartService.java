package com.portshop.order_service.cart.application.service;

import com.portshop.order_service.cart.application.port.in.GetCartUseCase;
import com.portshop.order_service.cart.application.port.out.CartRepository;
import com.portshop.order_service.cart.application.port.out.CurrentUserPort;
import com.portshop.order_service.cart.domain.exception.CartNotFoundException;
import com.portshop.order_service.cart.domain.model.Cart;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.UUID;

/**
 * Application service responsible for retrieving the current user's cart.
 *
 * <p>Obtains the authenticated user's ID through {@link CurrentUserPort}
 * and retrieves the corresponding cart using {@link CartRepository}.</p>
 *
 * @see GetCartUseCase
 * @see CartRepository
 * @see CurrentUserPort
 */
@Service
@RequiredArgsConstructor
public class GetCartService implements GetCartUseCase {

    private final CartRepository cartRepository;
    private final CurrentUserPort currentUserPort;

    /**
     * Retrieves the cart belonging to the currently authenticated user.
     *
     * @return the current user's cart
     * @throws CartNotFoundException if no cart exists for the authenticated user
     */
    @Override
    @Transactional(readOnly = true)
    public Cart getCart() {

        UUID userId = currentUserPort.getCurrentUserId();

        return cartRepository.findByUserId(userId)
                .orElseThrow(()->new CartNotFoundException(userId));

    }

}
