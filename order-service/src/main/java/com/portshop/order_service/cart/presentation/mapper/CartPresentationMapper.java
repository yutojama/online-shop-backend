package com.portshop.order_service.cart.presentation.mapper;

import com.portshop.order_service.cart.domain.model.Cart;
import com.portshop.order_service.cart.presentation.dto.response.CartResponseDTO;
import org.springframework.stereotype.Component;

@Component
public class CartPresentationMapper {

    public CartResponseDTO toResponseDTO(Cart cart){

        return new CartResponseDTO(
          cart.getId(),
          cart.getUserId()
        );

    }

}
