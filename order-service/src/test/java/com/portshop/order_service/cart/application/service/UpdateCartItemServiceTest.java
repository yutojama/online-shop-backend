package com.portshop.order_service.cart.application.service;

import com.portshop.order_service.cart.application.port.out.CartRepository;
import com.portshop.order_service.cart.application.port.out.CurrentUserPort;
import com.portshop.order_service.cart.domain.model.Cart;
import com.portshop.order_service.cart.domain.model.CartItem;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.UUID;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
public class UpdateCartItemServiceTest {

    @Mock
    private CartRepository cartRepository;

    @Mock
    private CurrentUserPort currentUserPort;

    @InjectMocks
    private UpdateCartItemService updateCartItemService;

    @Test
    void shouldUpdateCartItemQuantity() {

        // Arrange
        UUID userId = UUID.randomUUID();
        UUID cartItemId = UUID.randomUUID();

        Integer newQuantity = 3;

        CartItem cartItem = CartItem.builder()
                .id(cartItemId)
                .quantity(1)
                .availableQuantity(10)
                .build();

        Cart cart = Cart.builder()
                .id(UUID.randomUUID())
                .userId(userId)
                .cartItems(new ArrayList<>(List.of(cartItem)))
                .build();

        when(currentUserPort.getCurrentUserId())
                .thenReturn(userId);

        when(cartRepository.findByUserId(userId))
                .thenReturn(Optional.of(cart));

        when(cartRepository.save(any(Cart.class)))
                .thenAnswer(invocation -> invocation.getArgument(0));

        // Act
        Cart result = updateCartItemService.updateCartItem(
                cartItemId,
                newQuantity
        );

        // Assert
        assertEquals(newQuantity, result.getCartItem(cartItemId).getQuantity());

        verify(cartRepository).findByUserId(userId);
        verify(cartRepository).save(cart);

    }

}
