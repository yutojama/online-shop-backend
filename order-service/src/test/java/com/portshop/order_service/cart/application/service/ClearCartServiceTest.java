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

import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
public class ClearCartServiceTest {

    @Mock
    private CartRepository cartRepository;

    @Mock
    private CurrentUserPort currentUserPort;

    @InjectMocks
    private ClearCartService clearCartService;

    @Test
    void shouldClearCart() {

        // Arrange
        UUID userId = UUID.randomUUID();
        UUID cartId = UUID.randomUUID();

        CartItem item1 = CartItem.builder()
                .id(UUID.randomUUID())
                .quantity(2)
                .availableQuantity(10)
                .build();

        CartItem item2 = CartItem.builder()
                .id(UUID.randomUUID())
                .quantity(1)
                .availableQuantity(5)
                .build();

        Cart cart = Cart.builder()
                .id(cartId)
                .userId(userId)
                .cartItems(new ArrayList<>(List.of(item1, item2)))
                .build();

        when(currentUserPort.getCurrentUserId())
                .thenReturn(userId);

        when(cartRepository.findByUserId(userId))
                .thenReturn(Optional.of(cart));

        when(cartRepository.save(any(Cart.class)))
                .thenAnswer(invocation -> invocation.getArgument(0));

        // Act
        Cart result = clearCartService.clearCart();

        // Assert
        assertTrue(result.getCartItems().isEmpty());

        verify(cartRepository).findByUserId(userId);
        verify(cartRepository).save(cart);
    }

}
