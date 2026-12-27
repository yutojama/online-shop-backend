package com.portshop.order_service.cart.domain.model;

import com.portshop.order_service.cart.domain.exception.InsufficientStockException;
import com.portshop.order_service.cart.domain.exception.InvalidCartItemQuantityException;
import org.junit.jupiter.api.Test;

import java.util.UUID;

import static com.portshop.order_service.cart.utility.CartTestHelper.createCart;
import static com.portshop.order_service.cart.utility.CartTestHelper.createCartItem;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

public class CartUpdateItemTest {

    // R-DOM-002
    @Test
    void shouldUpdateItemQuantity() {

        // Arrange
        Cart cart = createCart();
        CartItem item = createCartItem(1,2);
        UUID itemId = item.getId();
        cart.addItem(item);

        // Act
        Integer itemQuantity = 2;
        cart.updateItem(itemId, itemQuantity);

        // Assert
        assertEquals(itemQuantity, cart.getCartItem(itemId).getQuantity());

    }

    // CR-DOM-009
    @Test
    void shouldRejectUpdateQuantityAboveAvailableStock() {

        // Arrange
        Cart cart = createCart();
        CartItem item = createCartItem(1,2);
        UUID itemId = item.getId();
        cart.addItem(item);

        // Act
        Integer itemQuantity = 3;

        // Assert
        assertThrows(InsufficientStockException.class, () -> cart.updateItem(itemId, itemQuantity));

    }

    // CR-DOM-010
    @Test
    void shouldRejectUpdateInvalidQuantity() {

        // Arrange
        Cart cart = createCart();
        CartItem item = createCartItem(1,2);
        UUID itemId = item.getId();
        cart.addItem(item);

        // Act
        Integer itemQuantity = 0;

        // Assert
        assertThrows(InvalidCartItemQuantityException.class, () -> cart.updateItem(itemId, itemQuantity));

    }

}
