package com.portshop.order_service.cart.presentation.controller;

import com.portshop.order_service.cart.application.port.in.AddCartItemUseCase;
import com.portshop.order_service.cart.domain.model.Cart;
import com.portshop.order_service.cart.presentation.dto.request.AddCartItemRequestDTO;
import com.portshop.order_service.cart.presentation.dto.response.CartResponseDTO;
import com.portshop.order_service.cart.presentation.mapper.CartPresentationMapper;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/test/v1/carts")
@RequiredArgsConstructor
@Tag(name = "CartItem", description = "Shopping cart item management APIs")
public class CartItemController {

    private final AddCartItemUseCase addCartItemUseCase;
    private final CartPresentationMapper cartPresentationMapper;

    @Operation(
            summary = "Add an item to the cart",
            description = "Adds a product item to the authenticated user's shopping cart."
    )
    @ApiResponses(value = {
            @ApiResponse(
                    responseCode = "201",
                    description = "Item successfully added to the cart"
            ),
            @ApiResponse(
                    responseCode = "400",
                    description = "Invalid request data"
            ),
            @ApiResponse(
                    responseCode = "401",
                    description = "User is not authenticated"
            ),
            @ApiResponse(
                    responseCode = "404",
                    description = "Cart or product item not found"
            ),
            @ApiResponse(
                    responseCode = "409",
                    description = "Requested quantity exceeds available stock"
            )
    })
    @PostMapping("/me/items")
    public ResponseEntity<CartResponseDTO> addCartItem(
            @Valid @RequestBody AddCartItemRequestDTO addCartItemDTO
            ) {

        Cart cart = addCartItemUseCase.addCartItem(
                addCartItemDTO.itemId(),
                addCartItemDTO.quantity());

        return ResponseEntity.status(HttpStatus.CREATED).body(cartPresentationMapper.toResponseDTO(cart));

    }

}
