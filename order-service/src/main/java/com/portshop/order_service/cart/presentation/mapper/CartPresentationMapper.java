package com.portshop.order_service.cart.presentation.mapper;

import com.portshop.order_service.cart.domain.model.Cart;
import com.portshop.order_service.cart.domain.model.CartItem;
import com.portshop.order_service.cart.presentation.dto.response.CartItemResponseDTO;
import com.portshop.order_service.cart.presentation.dto.response.CartResponseDTO;
import org.springframework.stereotype.Component;

@Component
public class CartPresentationMapper {

    public CartResponseDTO toResponseDTO(Cart cart){

        return new CartResponseDTO(
                cart.getId(),
                cart.getUserId(),
                cart.getCartItems().stream().map(this::toCartItemResponseDTO).toList()
        );

    }

    private CartItemResponseDTO toCartItemResponseDTO(CartItem cartItem){

        return new CartItemResponseDTO(
                cartItem.getId(),
                cartItem.getShopId(),
                cartItem.getQuantity(),
                cartItem.getSize(),
                cartItem.getItemId(),
                cartItem.getProductId(),
                cartItem.getProductName(),
                cartItem.getImage(),
                cartItem.getUnitPrice(),
                cartItem.getDiscountPrice(),
                cartItem.getDaysOfDelivery(),
                cartItem.getAvailableQuantity()
        );

    }

}
