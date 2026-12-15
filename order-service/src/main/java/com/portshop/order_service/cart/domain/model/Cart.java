package com.portshop.order_service.cart.domain.model;

import lombok.Builder;
import lombok.Getter;
import lombok.Setter;

import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

/**
 * Represents a shopping cart belonging to a user.
 *
 * <p>Acts as the aggregate root for cart items and maintains
 * their lifecycle within the cart.</p>
 */
@Getter
@Setter
@Builder
public class Cart {

    /** Unique identifier of the cart. */
    private UUID id;

    /** Identifier of the user who owns the cart. */
    private UUID userId;

    /** Items contained in the cart. */
    @Builder.Default
    private List<CartItem> cartItems = new ArrayList<>();

}
