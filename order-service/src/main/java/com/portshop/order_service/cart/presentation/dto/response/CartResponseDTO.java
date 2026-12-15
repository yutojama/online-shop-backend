package com.portshop.order_service.cart.presentation.dto.response;

import io.swagger.v3.oas.annotations.media.Schema;

import java.util.UUID;

@Schema(description = "Cart response")
public record CartResponseDTO(

        @Schema(description = "Unique cart identifier")
        UUID id,

        @Schema(description = "Identifier of the cart owner")
        UUID userId

) {}
