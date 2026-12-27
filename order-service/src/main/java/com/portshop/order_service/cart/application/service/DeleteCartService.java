package com.portshop.order_service.cart.application.service;

import com.portshop.order_service.cart.application.port.in.DeleteCartUseCase;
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
public class DeleteCartService implements DeleteCartUseCase {

    private final CartRepository cartRepository;
    private final CurrentUserPort currentUserPort;

    @Override
    @Transactional
    public void deleteCart() {

        // Get current authenticated user
        UUID userId = currentUserPort.getCurrentUserId();

        // Find user's cart
        Cart cart = cartRepository.findByUserId(userId)
                .orElseThrow(() -> new CartNotFoundException(userId));

        // Delete cart
        cartRepository.deleteById(cart.getId());

    }

}
