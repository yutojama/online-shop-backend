package com.portshop.order_service.cart.presentation.controller;

import com.portshop.order_service.cart.application.port.in.CreateCartUseCase;
import com.portshop.order_service.cart.domain.model.Cart;
import com.portshop.order_service.cart.presentation.dto.response.CartResponseDTO;
import com.portshop.order_service.cart.presentation.mapper.CartPresentationMapper;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

/**
 * REST controller providing endpoints for managing shopping carts.
 *
 * <p>Delegates cart creation to the application layer and converts
 * domain objects into API response DTOs.</p>
 */
@RestController
@RequestMapping("/test/carts")
@RequiredArgsConstructor
public class CartController {

    private final CreateCartUseCase createCartUseCase;
    private final CartPresentationMapper mapper;

    /**
     * Creates a new shopping cart for the currently authenticated user.
     *
     * @return a {@link ResponseEntity} containing the created cart
     *         and HTTP status {@code 201 Created}
     */
    @PostMapping("create-cart")
    public ResponseEntity<CartResponseDTO> createCart() {

        Cart cart = createCartUseCase.createCart();

        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body(mapper.toResponseDTO(cart));

    }

}
