package com.portshop.order_service.cart.domain.model;

import com.portshop.order_service.cart.domain.exception.CartItemNotFoundException;
import org.junit.jupiter.api.Test;

import java.util.List;
import java.util.UUID;

import static com.portshop.order_service.cart.utility.CartTestHelper.createCart;
import static com.portshop.order_service.cart.utility.CartTestHelper.createCartItem;
import static org.junit.jupiter.api.Assertions.*;

public class CartGetItemTest {

    // CR-DOM-006
    @Test
    void shouldGetItemsFromCart() {

        // Arrange
        Cart cart = createCart();
        CartItem expectedItem1 = createCartItem(1,2);
        CartItem expectedItem2 = createCartItem(2,3);

        cart.addItem(expectedItem1);
        cart.addItem(expectedItem2);

        // Act
        List<CartItem> cartItems = cart.getCartItems();

        // Assert
        assertTrue(cartItems.contains(expectedItem1));
        assertTrue(cartItems.contains(expectedItem2));

    }

    // CR-DOM-007
    @Test
    void shouldGetItemFromCart() {

        // Arrange
        Cart cart = createCart();
        CartItem expectedItem = createCartItem(1,2);
        UUID cartItemId = expectedItem.getId();
        cart.addItem(expectedItem);

        // Act
        CartItem item = cart.getCartItem(cartItemId);

        // Assert
        assertEquals(expectedItem, item);

    }

    // CR-DOM-008
    @Test
    void shouldRejectGetCartItemWithWrongId() {

        // Arrange
        Cart cart = createCart();
        CartItem expectedItem = createCartItem(1,2);
        UUID cartItemId = UUID.randomUUID();
        cart.addItem(expectedItem);

        // Act & Assert
        assertThrows(CartItemNotFoundException.class, () -> cart.getCartItem(cartItemId));

    }

}
