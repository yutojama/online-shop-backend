package com.portshop.order_service.cart.application.mapper;

import com.portshop.order_service.cart.application.model.ProductItemInfo;
import com.portshop.order_service.cart.domain.model.CartItem;
import org.springframework.stereotype.Component;

@Component
public class CartItemMapper {

    public CartItem toDomain(ProductItemInfo info, Integer quantity) {
        return CartItem.builder()
                .shopId(info.getShopId())
                .size(info.getSize())
                .quantity(quantity)
                .itemId(info.getItemId())
                .productId(info.getProductId())
                .productName(info.getProductName())
                .image(info.getImage())
                .unitPrice(info.getUnitPrice())
                .discountPrice(info.getDiscountPrice())
                .daysOfDelivery(info.getDaysOfDelivery())
                .availableQuantity(quantity)
                .build();
    }

}
