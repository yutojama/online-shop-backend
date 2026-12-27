package com.portshop.order_service.cart.application.service;

import com.portshop.order_service.cart.application.port.out.CartRepository;
import com.portshop.order_service.cart.application.port.out.CurrentUserPort;
import com.portshop.order_service.cart.domain.exception.CartNotFoundException;
import com.portshop.order_service.cart.domain.model.Cart;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.Optional;
import java.util.UUID;

import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class DeleteCartServiceTest {

    @Mock
    private CartRepository cartRepository;

    @Mock
    private CurrentUserPort currentUserPort;

    @InjectMocks
    private DeleteCartService deleteCartService;

    @Test
    void shouldDeleteCart() {
        // Arrange
        UUID userId = UUID.randomUUID();
        UUID cartId = UUID.randomUUID();

        Cart cart = Cart.builder()
                .id(cartId)
                .userId(userId)
                .build();

        when(currentUserPort.getCurrentUserId())
                .thenReturn(userId);

        when(cartRepository.findByUserId(userId))
                .thenReturn(Optional.of(cart));

        // Act
        deleteCartService.deleteCart();

        // Assert
        verify(currentUserPort).getCurrentUserId();
        verify(cartRepository).findByUserId(userId);
        verify(cartRepository).deleteById(cartId);

        verify(cartRepository, never()).save(any(Cart.class));
    }

    @Test
    void shouldThrowExceptionWhenCartNotFound() {
        // Arrange
        UUID userId = UUID.randomUUID();

        when(currentUserPort.getCurrentUserId())
                .thenReturn(userId);

        when(cartRepository.findByUserId(userId))
                .thenReturn(Optional.empty());

        // Act & Assert
        assertThrows(
                CartNotFoundException.class,
                () -> deleteCartService.deleteCart()
        );

        verify(currentUserPort).getCurrentUserId();
        verify(cartRepository).findByUserId(userId);
        verify(cartRepository, never()).deleteById(any(UUID.class));
    }
}