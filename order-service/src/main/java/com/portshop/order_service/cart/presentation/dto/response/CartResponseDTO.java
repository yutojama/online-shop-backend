package com.portshop.order_service.cart.presentation.dto.response;

import java.util.UUID;

public record CartResponseDTO(
        UUID id,
        UUID userId
) {}
