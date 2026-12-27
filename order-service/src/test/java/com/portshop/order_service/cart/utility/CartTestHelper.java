package com.portshop.order_service.cart.utility;

import com.portshop.order_service.cart.application.model.ProductItemInfo;
import com.portshop.order_service.cart.domain.model.Cart;
import com.portshop.order_service.cart.domain.model.CartItem;

import java.util.UUID;

public class CartTestHelper {

    public static Cart createCart() {
        return Cart.builder()
                .id(UUID.randomUUID())
                .userId(UUID.randomUUID())
                .build();
    }

    public static CartItem createCartItem(
            Integer quantity,
            Integer availableQuantity
    ) {
        return CartItem.builder()
                .id(UUID.randomUUID())
                .productId(UUID.randomUUID())
                .itemId(UUID.randomUUID())
                .quantity(quantity)
                .availableQuantity(availableQuantity)
                .build();
    }

    public static ProductItemInfo createProductItemInfo() {
        UUID itemId = UUID.randomUUID();
        return ProductItemInfo.builder()
                .productId(UUID.randomUUID())
                .itemId(itemId)
                .productName("Product-"+itemId.toString().substring(0,4))
                .availableQuantity(5)
                .build();
    }

}
