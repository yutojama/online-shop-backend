package com.portshop.order_service.cart.domain.model;

import lombok.Builder;
import lombok.Getter;
import lombok.Setter;

import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

@Getter
@Setter
@Builder
public class Cart {

    private UUID id;
    private UUID userId;
    @Builder.Default
    private List<CartItem> cartItems = new ArrayList<>();

}
