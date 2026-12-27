package com.portshop.order_service.cart.presentation.dto.request;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;

import java.util.UUID;

@Schema(description = "Request to add a product item to the shopping cart")
public record AddCartItemRequestDTO(

        @Schema(
                description = "Unique identifier of the product item or variant",
                example = "550e8400-e29b-41d4-a716-446655440000",
                requiredMode = Schema.RequiredMode.REQUIRED
        )
        @NotNull(message = "Item ID is required")
        UUID itemId,

        @Schema(
                description = "Quantity of the item to add",
                example = "2",
                minimum = "1",
                requiredMode = Schema.RequiredMode.REQUIRED
        )
        @NotNull(message = "Quantity is required")
        @Positive(message = "Quantity must be greater than zero")
        @Min(1)
        Integer quantity

) {}