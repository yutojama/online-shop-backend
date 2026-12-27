package com.portshop.order_service.cart.application.service;

import com.portshop.order_service.cart.application.mapper.CartItemMapper;
import com.portshop.order_service.cart.application.model.ProductItemInfo;
import com.portshop.order_service.cart.application.port.out.CartRepository;
import com.portshop.order_service.cart.application.port.out.CurrentUserPort;
import com.portshop.order_service.cart.application.port.out.ProductPort;
import com.portshop.order_service.cart.domain.model.Cart;
import com.portshop.order_service.cart.domain.model.CartItem;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.Spy;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.Optional;
import java.util.UUID;

import static com.portshop.order_service.cart.utility.CartTestHelper.*;
import static org.mockito.Mockito.*;
import static org.junit.jupiter.api.Assertions.*;

@ExtendWith(MockitoExtension.class)
public class AddCartItemServiceTest {

    @Spy
    private CartItemMapper cartItemMapper = new CartItemMapper();

    @Mock
    private CartRepository cartRepository;

    @Mock
    private CurrentUserPort currentUserPort;

    @Mock
    private ProductPort productPort;

    @InjectMocks
    private AddCartItemService addCartItemService;

    // CR-APP-005
    @Test
    void shouldAddItemToCart() {

        // Arrange
        Cart cart = createCart();
        UUID userId = cart.getUserId();

        ProductItemInfo itemInfo = createProductItemInfo();
        UUID itemId = itemInfo.getItemId();

        // First get userId
        when(currentUserPort.getCurrentUserId()).thenReturn(userId);

        // Then get cart by useId
        when(cartRepository.findByUserId(userId)).thenReturn(Optional.of(cart));

        // Then get product item by itemId
        when(productPort.getProductItem(itemId)).thenReturn(itemInfo);

        // Finally, the product will be saved as cartItem
        when(cartRepository.save(any(Cart.class))).thenAnswer(i -> i.getArguments()[0]);

        // Act
        Cart result = addCartItemService.addCartItem(itemId,2);

        // Assert
        assertNotNull(result);
        assertEquals(1,result.getCartItems().size());

        CartItem cartItem = result.getCartItems().getFirst();
        assertEquals(itemId,cartItem.getItemId());
        assertEquals(2,cartItem.getQuantity());

        verify(currentUserPort, times(1)).getCurrentUserId();
        verify(cartRepository, times(1)).findByUserId(userId);
        verify(productPort, times(1)).getProductItem(itemId);
        verify(cartRepository, times(1)).save(any(Cart.class));

    }

}
