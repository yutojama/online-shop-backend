package com.portshop.order_service.cart.application.service;

import com.portshop.order_service.cart.application.port.in.CreateCartUseCase;
import com.portshop.order_service.cart.application.port.out.CartRepository;
import com.portshop.order_service.cart.application.port.out.CurrentUserPort;
import com.portshop.order_service.cart.domain.exception.CartAlreadyExistsException;
import com.portshop.order_service.cart.domain.model.Cart;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.UUID;

@Service
@RequiredArgsConstructor
public class CreateCartService implements CreateCartUseCase {

    private final CartRepository cartRepository;
    private final CurrentUserPort currentUserPort;

    @Override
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
