package com.portshop.order_service.cart.application.service;

import com.portshop.order_service.cart.application.port.in.RemoveCartItemUseCase;
import com.portshop.order_service.cart.application.port.out.CartRepository;
import com.portshop.order_service.cart.application.port.out.CurrentUserPort;
import com.portshop.order_service.cart.domain.exception.CartNotFoundException;
import com.portshop.order_service.cart.domain.model.Cart;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.UUID;

@Service
@RequiredArgsConstructor
public class RemoveCartItemService implements RemoveCartItemUseCase {

    private final CartRepository cartRepository;
    private final CurrentUserPort currentUserPort;

    @Override
    @Transactional
    public Cart removeCartItem(UUID cartItemId) {

        if(cartItemId == null) {
            throw new IllegalArgumentException("cartItemId cannot be null");
        }

        // Get userId from authentication
        UUID currentUserId = currentUserPort.getCurrentUserId();

        // Get cart by userId
        Cart cart = cartRepository.findByUserId(currentUserId)
                .orElseThrow(() -> new CartNotFoundException(cartItemId));

        // Remove item from cart
        cart.removeItem(cartItemId);

        // Save cart and return update
        return cartRepository.save(cart);
    }
}
