package com.portshop.order_service.cart.domain.model;

import com.portshop.order_service.cart.domain.exception.InsufficientStockException;
import com.portshop.order_service.cart.domain.exception.InvalidCartItemQuantityException;
import org.junit.jupiter.api.Test;

import java.util.UUID;

import static com.portshop.order_service.cart.utility.CartTestHelper.createCart;
import static com.portshop.order_service.cart.utility.CartTestHelper.createCartItem;
import static org.junit.jupiter.api.Assertions.*;

public class CartAddItemTest {

    // CR-DOM-001
    @Test
    void shouldAddItemToCart() {

        // Arrange
        Cart cart = createCart();
        CartItem item = createCartItem(1,2);

        // Act
        cart.addItem(item);

        // Assert
        assertTrue(cart.getCartItems().contains(item));

    }

    // CR-DOM-004
    @Test
    void shouldRejectQuantityAboveAvailableStock() {

        // Arrange
        Cart cart = createCart();
        CartItem item = createCartItem(3,2);

        // Act&Assert
        assertThrows(InsufficientStockException.class, () -> cart.addItem(item));

    }

    // CR-DOM-005
    @Test
    void shouldRejectInvalidQuantity() {

        // Arrange
        Cart cart = createCart();
        CartItem item = createCartItem(-1,3);

        // Act&Assert
        assertThrows(InvalidCartItemQuantityException.class, () -> cart.addItem(item));
    }

    // CR-DOM-12
    @Test
    void shouldAddCartItemQuantity() {

        // Arrange
        Cart cart = createCart();
        CartItem existingItem = createCartItem(1,2);
        UUID cartItemId = existingItem.getId();
        cart.addItem(existingItem);

        // create new cartItem, whose cartItemId should be null
        CartItem newItem = existingItem.toBuilder().build();
        newItem.setId(null);

        // Act
        cart.addItem(newItem);

        // Assert
        assertEquals(2, cart.getCartItem(cartItemId).getQuantity());

    }

}
