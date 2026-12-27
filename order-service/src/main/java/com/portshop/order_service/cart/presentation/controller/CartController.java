package com.portshop.order_service.cart.presentation.controller;

import com.portshop.order_service.cart.application.port.in.CreateCartUseCase;
import com.portshop.order_service.cart.application.port.in.GetCartUseCase;
import com.portshop.order_service.cart.domain.model.Cart;
import com.portshop.order_service.cart.presentation.dto.response.CartResponseDTO;
import com.portshop.order_service.cart.presentation.mapper.CartPresentationMapper;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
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
@RequestMapping("/test/v1/carts")
@RequiredArgsConstructor
@Tag(name = "Cart", description = "Shopping cart management APIs")
public class CartController {

    private final CreateCartUseCase createCartUseCase;
    private final GetCartUseCase getCartUseCase;
    private final CartPresentationMapper mapper;

    @Operation(
            summary = "Create a cart",
            description = "Creates a shopping cart for the currently authenticated user."
    )
    @ApiResponses({
            @ApiResponse(
                    responseCode = "201",
                    description = "Cart created successfully"
            ),
            @ApiResponse(
                    responseCode = "409",
                    description = "The user already has a cart"
            ),
            @ApiResponse(
                    responseCode = "401",
                    description = "User is not authenticated"
            )
    })
    @PostMapping("/create")
    public ResponseEntity<CartResponseDTO> createCart() {

        Cart cart = createCartUseCase.createCart();

        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body(mapper.toResponseDTO(cart));

    }

    @Operation(
            summary = "Get current user's cart",
            description = "Retrieves the shopping cart belonging to the currently authenticated user."
    )
    @ApiResponses(value = {
            @ApiResponse(
                    responseCode = "200",
                    description = "Cart retrieved successfully",
                    content = @Content(
                            mediaType = "application/json",
                            schema = @Schema(implementation = CartResponseDTO.class)
                    )
            ),
            @ApiResponse(
                    responseCode = "401",
                    description = "User is not authenticated"
            ),
            @ApiResponse(
                    responseCode = "404",
                    description = "Cart not found"
            )
    })
    @GetMapping("/me")
    public ResponseEntity<CartResponseDTO> getCurrentUserCart() {

        Cart cart = getCartUseCase.getCart();

        return ResponseEntity
                .status(HttpStatus.OK)
                .body(mapper.toResponseDTO(cart));

    }


}
