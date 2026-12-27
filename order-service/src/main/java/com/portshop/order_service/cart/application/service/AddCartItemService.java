package com.portshop.order_service.cart.application.service;

import com.portshop.order_service.cart.application.mapper.CartItemMapper;
import com.portshop.order_service.cart.application.model.ProductItemInfo;
import com.portshop.order_service.cart.application.port.in.AddCartItemUseCase;
import com.portshop.order_service.cart.application.port.out.CartRepository;
import com.portshop.order_service.cart.application.port.out.CurrentUserPort;
import com.portshop.order_service.cart.application.port.out.ProductPort;
import com.portshop.order_service.cart.domain.exception.CartNotFoundException;
import com.portshop.order_service.cart.domain.model.Cart;
import com.portshop.order_service.cart.domain.model.CartItem;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.UUID;

@Service
@RequiredArgsConstructor
public class AddCartItemService implements AddCartItemUseCase {

    private final CartRepository cartRepository;
    private final CurrentUserPort currentUserPort;
    private final ProductPort productPort;
    private final CartItemMapper cartItemMapper;

    @Override
    @Transactional
    public Cart addCartItem(UUID itemId, Integer quantity) {

        if(itemId == null){
            throw new IllegalArgumentException("itemId cannot be null");
        }

        if(quantity == null){
            throw new IllegalArgumentException("quantity cannot be null");
        }

        // Get user id from authentication
        UUID userId = currentUserPort.getCurrentUserId();

        // Get cart by user id
        Cart cart = cartRepository.findByUserId(userId)
                .orElseThrow(() -> new CartNotFoundException(userId));

        // Get product item from product service
        ProductItemInfo productItemInfo = productPort.getProductItem(itemId);

        // Map product item into domain cart item
        CartItem cartItem = cartItemMapper
                .toDomain(productItemInfo, quantity);

        // Add item to cart
        cart.addItem(cartItem);

        return cartRepository.save(cart);
    }

}
