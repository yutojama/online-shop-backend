package com.portshop.order_service.cart.application.service;

import com.portshop.order_service.cart.application.port.out.CartRepository;
import com.portshop.order_service.cart.application.port.out.CurrentUserPort;
import com.portshop.order_service.cart.domain.model.Cart;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.Mockito;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.test.context.junit.jupiter.SpringExtension;
import static org.mockito.Mockito.*;
import static org.junit.jupiter.api.Assertions.*;

import java.util.Optional;
import java.util.UUID;

@ExtendWith(MockitoExtension.class)
public class GetCartServiceTest {

    @Mock
    private CartRepository cartRepository;

    @Mock
    private CurrentUserPort currentUserPort;

    @InjectMocks
    private GetCartService getCartService;

    @Test
    void shouldReturnCurrentUserCart() {

        UUID userId = UUID.randomUUID();

        Cart expectedCart  = Cart.builder()
                .id(UUID.randomUUID())
                .userId(userId)
                .build();

        when(cartRepository.findByUserId(userId))
                .thenReturn(Optional.of(expectedCart));

        when(currentUserPort.getCurrentUserId())
                .thenReturn(userId);

        // Act
        Cart actualCart = getCartService.getCart();

        // Assert
        assertNotNull(actualCart);
        assertEquals(expectedCart.getUserId(), actualCart.getUserId());
        assertEquals(userId, actualCart.getUserId());

        verify(currentUserPort).getCurrentUserId();
        verify(cartRepository).findByUserId(userId);
        verify(cartRepository, never()).save(any(Cart.class));

    }

}
