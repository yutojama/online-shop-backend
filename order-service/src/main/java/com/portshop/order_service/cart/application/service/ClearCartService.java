package com.portshop.order_service.cart.application.service;

import com.portshop.order_service.cart.application.port.in.ClearCartUseCase;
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
public class ClearCartService implements ClearCartUseCase {

    private final CartRepository cartRepository;
    private final CurrentUserPort currentUserPort;

    @Override
    @Transactional
    public Cart clearCart() {

        // Get userId from Authentication
        UUID userId = currentUserPort.getCurrentUserId();

        // Get cart from repo
        Cart cart = cartRepository.findByUserId(userId)
                .orElseThrow(() -> new CartNotFoundException(userId));

        // Clear cart
        cart.clearCart();

        // Save cart
        return cartRepository.save(cart);

    }

}
