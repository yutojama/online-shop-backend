package com.portshop.order_service.cart.infrastructure.client.product.adapter;

import com.portshop.order_service.cart.application.model.ProductItemInfo;
import com.portshop.order_service.cart.application.port.out.ProductPort;
import com.portshop.order_service.cart.infrastructure.client.product.client.ProductClient;
import com.portshop.order_service.cart.infrastructure.client.product.dto.ProductItemResponse;
import com.portshop.order_service.cart.infrastructure.client.product.mapper.ProductMapper;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

import java.util.UUID;

@Component
@RequiredArgsConstructor
public class ProductAdapter implements ProductPort {

    private final ProductMapper productMapper;
    private final ProductClient productClient;

    @Override
    public ProductItemInfo getProductItem(UUID itemId) {

        ProductItemResponse response = productClient.getProductItem(itemId);

        return productMapper.toProductItemInfo(response);
    }
}
