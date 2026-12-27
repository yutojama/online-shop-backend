package com.portshop.order_service.cart.domain.model;

import com.portshop.order_service.cart.domain.enums.Size;
import lombok.AccessLevel;
import lombok.Builder;
import lombok.Getter;
import lombok.Setter;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.UUID;


/**
 * Represents an individual item in a shopping cart.
 *
 * <p>Stores product details, selected size, quantity, pricing,
 * availability, and delivery information.</p>
 */
@Getter
@Setter(AccessLevel.PACKAGE)
@Builder(toBuilder = true)
public class CartItem {

    /** Unique identifier of the cart item. */
    private UUID id;

    /** Identifier of the shop offering the item. */
    private UUID shopId;

    /** Number of units added to the cart. */
    private Integer quantity;

    /** Selected size of the item. */
    private Size size;

    /** Identifier of the specific product item or variant. */
    private UUID itemId;

    /** Identifier of the associated product. */
    private UUID productId;

    /** Name of the product. */
    private String productName;

    /** URL or reference to the product image. */
    private String image;

    /** Regular unit price of the item. */
    private BigDecimal unitPrice;

    /** Discounted unit price, if applicable. */
    private BigDecimal discountPrice;

    /** Estimated delivery time in days. */
    private Integer daysOfDelivery;

    /** Quantity currently available in stock. */
    private Integer availableQuantity;

    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;

}
