package com.portshop.order_service.cart.application.model;

import com.portshop.order_service.cart.domain.enums.Size;
import lombok.Builder;
import lombok.Getter;
import lombok.Setter;

import java.math.BigDecimal;
import java.util.UUID;

@Getter
@Setter
@Builder
public class ProductItemInfo {

    /** Identifier of the shop offering the item. */
    private UUID shopId;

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

}
