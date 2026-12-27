package com.portshop.order_service.cart.presentation.dto.response;

import com.portshop.order_service.cart.domain.enums.Size;
import io.swagger.v3.oas.annotations.media.Schema;

import java.math.BigDecimal;
import java.util.UUID;

@Schema(description = "Response containing the details of an item in a shopping cart")
public record CartItemResponseDTO(

        @Schema(
                description = "Unique identifier of the cart item",
                example = "550e8400-e29b-41d4-a716-446655440000"
        )
        UUID id,

        @Schema(
                description = "Unique identifier of the shop selling the product",
                example = "550e8400-e29b-41d4-a716-446655440001"
        )
        UUID shopId,

        @Schema(
                description = "Quantity of the product in the cart",
                example = "2",
                minimum = "1"
        )
        Integer quantity,

        @Schema(
                description = "Selected size of the product",
                example = "M"
        )
        Size size,

        @Schema(
                description = "Unique identifier of the selected product item or variant",
                example = "550e8400-e29b-41d4-a716-446655440002"
        )
        UUID itemId,

        @Schema(
                description = "Unique identifier of the catalog product",
                example = "550e8400-e29b-41d4-a716-446655440003"
        )
        UUID productId,

        @Schema(
                description = "Name of the product",
                example = "Classic Cotton T-Shirt"
        )
        String productName,

        @Schema(
                description = "URL of the product image",
                example = "https://example.com/images/tshirt.jpg"
        )
        String image,

        @Schema(
                description = "Original unit price of the product",
                example = "29.99"
        )
        BigDecimal unitPrice,

        @Schema(
                description = "Discounted unit price, if a discount is available",
                example = "24.99",
                nullable = true
        )
        BigDecimal discountPrice,

        @Schema(
                description = "Estimated delivery time in days",
                example = "3"
        )
        Integer daysOfDelivery,

        @Schema(
                description = "Currently available stock quantity",
                example = "15"
        )
        Integer availableQuantity

) {
}
