package com.portshop.order_service.cart.infrastructure.client.product.client;

import com.portshop.order_service.cart.infrastructure.client.product.dto.ProductItemResponse;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;
import org.springframework.web.client.RestClient;

import java.util.UUID;

@Component
@RequiredArgsConstructor
public class ProductClient {

    private final RestClient productRestClient;

    public ProductItemResponse getProductItem(UUID itemId) {
        return productRestClient.get()
                .uri("/api/products/items/{itemId}")
                .retrieve()
                .body(ProductItemResponse.class);
    }
}
