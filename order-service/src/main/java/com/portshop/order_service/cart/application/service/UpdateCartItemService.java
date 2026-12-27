package com.portshop.order_service.cart.application.service;

import com.portshop.order_service.cart.application.port.in.UpdateCartItemUseCase;
import com.portshop.order_service.cart.application.port.out.CartRepository;
import com.portshop.order_service.cart.application.port.out.CurrentUserPort;
import com.portshop.order_service.cart.domain.exception.CartItemNotFoundException;
import com.portshop.order_service.cart.domain.exception.CartNotFoundException;
import com.portshop.order_service.cart.domain.model.Cart;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.UUID;

@Service
@RequiredArgsConstructor
public class UpdateCartItemService implements UpdateCartItemUseCase {

    private final CartRepository cartRepository;
    private final CurrentUserPort currentUserPort;

    @Override
    @Transactional
    public Cart updateCartItem(UUID cartItemId, Integer quantity) {

        if(cartItemId == null){
            throw new IllegalArgumentException("cartItemId cannot be null");
        }

        if(quantity == null){
            throw new IllegalArgumentException("quantity cannot be null");
        }

        // Get userId from Authentication
        UUID currentUserId = currentUserPort.getCurrentUserId();

        // Get cart by userId
        Cart cart = cartRepository.findByUserId(currentUserId)
                .orElseThrow(() -> new CartNotFoundException(cartItemId));

        // Update cart item
        cart.updateItem(cartItemId, quantity);

        // Save updated cart
        cartRepository.save(cart);

        return cart;
    }

}
