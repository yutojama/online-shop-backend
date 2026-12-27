package com.portshop.order_service.cart.application.service;

import com.portshop.order_service.cart.application.port.out.CartRepository;
import com.portshop.order_service.cart.application.port.out.CurrentUserPort;
import com.portshop.order_service.cart.domain.exception.CartAlreadyExistsException;
import com.portshop.order_service.cart.domain.model.Cart;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import static org.mockito.Mockito.*;
import static org.junit.jupiter.api.Assertions.*;

import java.util.Optional;
import java.util.UUID;

@ExtendWith(MockitoExtension.class)
public class CreateCartServiceTest {

    @Mock
    private CartRepository cartRepository;

    @Mock
    private CurrentUserPort currentUserPort;

    @InjectMocks
    private CreateCartService createCartService;

    @Test
    void shouldCreateCartForUser() {

        // Arrange
        UUID userId = UUID.randomUUID();

        Cart cart = Cart.builder()
                .id(UUID.randomUUID())
                .userId(userId)
                .build();

        when(cartRepository.findByUserId(userId))
                .thenReturn(Optional.empty());

        when(currentUserPort.getCurrentUserId())
                .thenReturn(userId);

        when(cartRepository.save(any(Cart.class))).thenAnswer(i -> i.getArgument(0));

        // Assert
        assertDoesNotThrow(() -> createCartService.createCart());

        verify(cartRepository, times(1)).findByUserId(userId);
        verify(currentUserPort, times(1)).getCurrentUserId();
        verify(cartRepository, times(1)).save(any(Cart.class));

    }

    @Test
    void shouldNotCreateSecondCartForUser() {

        UUID userId = UUID.randomUUID();

        Cart existingCart = Cart.builder()
                .id(UUID.randomUUID())
                .userId(userId)
                .build();

        when(cartRepository.findByUserId(userId))
        .thenReturn(Optional.of(existingCart));

        when(currentUserPort.getCurrentUserId())
                .thenReturn(userId);

        assertThrows(
                CartAlreadyExistsException.class,
                ()->createCartService.createCart()
        );

        verify(cartRepository, never()).save(any(Cart.class));

    }

}
