package com.portshop.order_service.cart.application.port.out;

import com.portshop.order_service.cart.application.model.ProductItemInfo;

import java.util.UUID;

public interface ProductPort {

    ProductItemInfo getProductItem(UUID itemId);

}
