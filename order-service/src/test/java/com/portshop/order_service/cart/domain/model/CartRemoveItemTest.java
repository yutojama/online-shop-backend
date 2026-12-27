package com.portshop.order_service.cart.domain.model;

import com.portshop.order_service.cart.domain.exception.CartItemNotFoundException;
import org.junit.jupiter.api.Test;

import java.util.UUID;

import static com.portshop.order_service.cart.utility.CartTestHelper.createCart;
import static com.portshop.order_service.cart.utility.CartTestHelper.createCartItem;
import static org.junit.jupiter.api.Assertions.*;

public class CartRemoveItemTest {

    // CR-DOM-003
    @Test
    void shouldRemoveItemFromCart() {

        // Arrange
        Cart cart = createCart();
        CartItem item = createCartItem(1,2);
        UUID itemId = item.getId();
        cart.addItem(item);

        // Act
        cart.removeItem(itemId);

        // Assert
        assertThrows(CartItemNotFoundException.class, () -> cart.getCartItem(itemId));

    }

}
