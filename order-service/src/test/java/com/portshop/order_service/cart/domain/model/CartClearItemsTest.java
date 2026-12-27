package com.portshop.order_service.cart.domain.model;

import org.junit.jupiter.api.Test;

import static com.portshop.order_service.cart.utility.CartTestHelper.createCart;
import static com.portshop.order_service.cart.utility.CartTestHelper.createCartItem;
import static org.junit.jupiter.api.Assertions.*;

public class CartClearItemsTest {

    @Test
    void shouldClearCart() {

        // Arrange
        Cart cart = createCart();
        CartItem item = createCartItem(1,2);
        cart.addItem(item);

        // Act
        cart.clearCart();

        // Assert
        assertTrue(cart.getCartItems().isEmpty());

    }

}
