package com.portshop.order_service.cart.domain.model;

import com.portshop.order_service.cart.domain.enums.Size;
import lombok.Builder;
import lombok.Getter;
import lombok.Setter;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.UUID;

@Getter
@Setter
@Builder
public class CartItem {

    private UUID id;
    private UUID shopId;
    private Integer quantity;
    private Size size;
    private UUID itemId;
    private UUID productId;
    private String productName;
    private String image;
    private BigDecimal unitPrice;
    private BigDecimal discountPrice;
    private Integer daysOfDelivery;
    private Integer availableQuantity;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;

}
