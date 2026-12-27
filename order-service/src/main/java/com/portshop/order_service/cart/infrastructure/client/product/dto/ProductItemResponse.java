package com.portshop.order_service.cart.infrastructure.client.product.dto;

import com.portshop.order_service.cart.domain.enums.Size;
import io.swagger.v3.oas.annotations.media.Schema;

import java.math.BigDecimal;
import java.util.UUID;

@Schema(description = "Product item response")
public record ProductItemResponse(

        @Schema(description = "Unique shop identifier")
        UUID shopId,

        @Schema(description = "Item size")
        Size size,

        @Schema(description = "Unique item identifier")
        UUID itemId,

        @Schema(description = "Unique product identifier")
        UUID productId,

        @Schema(description = "Product name")
        String productName,

        @Schema(description = "Item image url")
        String image,

        @Schema(description = "Item original price")
        BigDecimal unitPrice,

        @Schema(description = "Item discount price")
        BigDecimal discountPrice,

        @Schema(description = "Estimated days of delivery by shop owner")
        Integer daysOfDelivery,

        @Schema(description = "Available item quantity")
        Integer availableQuantity

) { }
