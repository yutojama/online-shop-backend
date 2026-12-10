package com.portshop.order_service.cart.infrastructure.persistence.mapper;

import com.portshop.order_service.cart.domain.exception.CartItemOwnershipException;
import com.portshop.order_service.cart.domain.model.Cart;
import com.portshop.order_service.cart.domain.model.CartItem;
import com.portshop.order_service.cart.infrastructure.persistence.entity.CartEntity;
import com.portshop.order_service.cart.infrastructure.persistence.entity.CartItemEntity;
import org.springframework.stereotype.Component;

import java.util.*;
import java.util.function.Function;
import java.util.stream.Collectors;

@Component
public class CartPersistenceMapper {

    /**
     * Converts a CartEntity into a domain Cart.
     *
     * The Cart is the aggregate root, so its CartItems are mapped
     * as children. CartItem does not need a reference back to Cart.
     */
    public Cart toDomain(CartEntity cartEntity) {
        return Cart.builder()
                .id(cartEntity.getId())
                .userId(cartEntity.getUserId())
                .cartItems(cartEntity.getCartItems().stream()
                        .map(this::toDomain)
                        .collect(Collectors.toList()))
                .build();
    }

    /**
     * Converts a CartItemEntity into a domain CartItem.
     *
     * The parent Cart is intentionally not mapped here.
     */
    private CartItem toDomain(CartItemEntity cartItemEntity) {

        return CartItem.builder()
                .id(cartItemEntity.getId())
                .shopId(cartItemEntity.getShopId())
                .quantity(cartItemEntity.getQuantity())
                .size(cartItemEntity.getSize())
                .itemId(cartItemEntity.getItemId())
                .productId(cartItemEntity.getProductId())
                .productName(cartItemEntity.getProductName())
                .image(cartItemEntity.getImage())
                .unitPrice(cartItemEntity.getUnitPrice())
                .discountPrice(cartItemEntity.getDiscountPrice())
                .daysOfDelivery(cartItemEntity.getDaysOfDelivery())
                .availableQuantity(cartItemEntity.getAvailableQuantity())
                .createdAt(cartItemEntity.getCreatedAt())
                .updatedAt(cartItemEntity.getUpdatedAt())
                .build();

    }

    /**
     * Creates a new {@link CartEntity} from a domain {@link Cart},
     * including all associated cart items.
     *
     * @param cart the domain cart to convert
     * @return the newly created cart entity
     */
    public CartEntity toNewEntity(Cart cart) {

        CartEntity cartEntity = CartEntity.builder()
                .userId(cart.getUserId())
                .build();

        cart.getCartItems().forEach(item ->
                cartEntity.addCartItem(toNewEntity(item))
        );

        return cartEntity;

    }

    /**
     * Creates a new {@link CartItemEntity} from a domain {@link CartItem}.
     *
     * @param cartItem the domain cart item to convert
     * @return the newly created cart item entity
     */
    private CartItemEntity toNewEntity(CartItem cartItem) {

        return CartItemEntity.builder()
                .shopId(cartItem.getShopId())
                .quantity(cartItem.getQuantity())
                .size(cartItem.getSize())
                .itemId(cartItem.getItemId())
                .productId(cartItem.getProductId())
                .productName(cartItem.getProductName())
                .image(cartItem.getImage())
                .unitPrice(cartItem.getUnitPrice())
                .discountPrice(cartItem.getDiscountPrice())
                .daysOfDelivery(cartItem.getDaysOfDelivery())
                .availableQuantity(cartItem.getAvailableQuantity())
                .build();

    }

    /**
     * Synchronizes an existing {@link CartEntity} with the state of a
     * domain {@link Cart}, updating existing items, adding new items,
     * and removing items no longer present in the domain cart.
     *
     * @param cart       the domain cart containing the desired state
     * @param cartEntity the existing persistence entity to update
     * @throws CartItemOwnershipException if an item does not belong to the cart
     */
    public void updateEntityFromDomain(Cart cart, CartEntity cartEntity) {

        cartEntity.setUserId(cart.getUserId());

        Map<UUID,CartItemEntity> existingItems =
                cartEntity.getCartItems().stream()
                        .filter(item->item.getId()!=null)
                        .collect(Collectors.toMap(
                                CartItemEntity::getId, Function.identity()
                        ));

        Set<UUID> incomingIds = new HashSet<>();

        for (CartItem item : cart.getCartItems()) {

            CartItemEntity itemEntity;

            if (item.getId()!=null) {
                itemEntity = existingItems.get(item.getId());

                /**
                 * It is invalid that the item id is found in cart but not in cartEntity.
                 * An item should ALWAYS be deleted from the domain model first.
                 * So it is impossible that the cart entity has something that domain doesn't.
                 */
                if (itemEntity==null) {
                    throw new CartItemOwnershipException(item.getId());
                }

                incomingIds.add(item.getId());
                updateItemEntity(item, itemEntity);

            } else  {
                itemEntity = toNewEntity(item);
                cartEntity.addCartItem(itemEntity);
            }
        }

        /**
         * Remove items no longer present in the domain aggregate.
         */
        for (CartItemEntity existingItem :
                new ArrayList<>(cartEntity.getCartItems())) {

            if(existingItem.getId()!=null
                    &&!incomingIds.contains(existingItem.getId())) {
                cartEntity.removeCartItem(existingItem);
            }

        }

    }

    /**
     * Updates the properties of an existing {@link CartItemEntity}
     * using the values from a domain {@link CartItem}.
     *
     * @param item       the domain cart item containing the updated values
     * @param itemEntity the persistence entity to update
     */
    private void updateItemEntity(
            CartItem item,
            CartItemEntity itemEntity
    ) {

        itemEntity.setShopId(item.getShopId());
        itemEntity.setQuantity(item.getQuantity());
        itemEntity.setSize(item.getSize());
        itemEntity.setItemId(item.getItemId());
        itemEntity.setProductId(item.getProductId());
        itemEntity.setProductName(item.getProductName());
        itemEntity.setImage(item.getImage());
        itemEntity.setUnitPrice(item.getUnitPrice());
        itemEntity.setDiscountPrice(item.getDiscountPrice());
        itemEntity.setDaysOfDelivery(item.getDaysOfDelivery());
        itemEntity.setAvailableQuantity(item.getAvailableQuantity());

    }

}
