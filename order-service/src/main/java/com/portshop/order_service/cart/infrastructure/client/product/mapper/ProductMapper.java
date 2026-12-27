package com.portshop.order_service.cart.infrastructure.client.product.mapper;

import com.portshop.order_service.cart.application.model.ProductItemInfo;
import com.portshop.order_service.cart.infrastructure.client.product.dto.ProductItemResponse;
import org.springframework.stereotype.Component;

@Component
public class ProductMapper {
    public ProductItemInfo toProductItemInfo(ProductItemResponse response) {
        return ProductItemInfo.builder()
                .shopId(response.shopId())
                .size(response.size())
                .itemId(response.itemId())
                .productId(response.productId())
                .productName(response.productName())
                .image(response.image())
                .unitPrice(response.unitPrice())
                .discountPrice(response.discountPrice())
                .daysOfDelivery(response.daysOfDelivery())
                .availableQuantity(response.availableQuantity())
                .build();
    }
}
