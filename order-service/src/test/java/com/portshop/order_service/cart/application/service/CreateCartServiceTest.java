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

/**
 * Unit tests for {@link CreateCartService}.
 *
 * <p>Uses Mockito to mock the service dependencies and verify
 * cart creation behavior.</p>
 */
@ExtendWith(MockitoExtension.class)
public class CreateCartServiceTest {

    @Mock
    private CartRepository cartRepository;

    @Mock
    private CurrentUserPort currentUserPort;

    @InjectMocks
    private CreateCartService createCartService;

    /**
     * Verifies that a second cart cannot be created for a user
     * who already has an existing cart.
     *
     * <p>Expects a {@link CartAlreadyExistsException} to be thrown
     * and verifies that no new cart is saved.</p>
     */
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
