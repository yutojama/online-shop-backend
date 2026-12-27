package com.portshop.order_service.cart.domain.model;

import com.portshop.order_service.cart.domain.exception.CartItemNotFoundException;
import com.portshop.order_service.cart.domain.exception.InsufficientStockException;
import com.portshop.order_service.cart.domain.exception.InvalidCartItemQuantityException;
import lombok.AccessLevel;
import lombok.Builder;
import lombok.Getter;
import lombok.Setter;

import java.util.*;

/**
 * Represents a shopping cart belonging to a user.
 *
 * <p>Acts as the aggregate root for cart items and maintains
 * their lifecycle within the cart.</p>
 */
@Getter
@Builder
public class Cart {

    /** Unique identifier of the cart. */
    private UUID id;

    /** Identifier of the user who owns the cart. */
    private UUID userId;

    /** Items contained in the cart. */
    @Getter(AccessLevel.NONE)
    @Builder.Default
    private List<CartItem> cartItems = new ArrayList<>();


    /**
     * Adds an item to the cart after validating its quantity and stock availability.
     *
     * @param item the cart item to add
     * @throws IllegalArgumentException if the item is null
     * @throws InvalidCartItemQuantityException if the item quantity is zero or negative
     * @throws InsufficientStockException if the requested quantity exceeds available stock
     */
    public void addItem(CartItem item) {

        if(item == null) {
            throw new IllegalArgumentException("item cannot be null");
        }

        /*
         *  check if cartItem already exists.
         *  if so, no new cartItem will be added.
         *  instead, the existing cartItem's quantity will be increased
         */
        getCartItems().stream()
                .filter(cartItem ->
                        cartItem.getItemId().equals(item.getItemId())
                                && cartItem.getProductId().equals(item.getProductId())
                )
                .findFirst().ifPresent(existingItem -> updateItem(
                        existingItem.getId(),
                        existingItem.getQuantity() + item.getQuantity()
                ));

        if(item.getQuantity() <= 0) {
            throw new InvalidCartItemQuantityException(item.getQuantity());
        }

        if(item.getQuantity() > item.getAvailableQuantity()) {
            throw new InsufficientStockException(item);
        }

        cartItems.add(item);
    }


    /**
     * Returns an unmodifiable view of the cart items.
     *
     * @return an unmodifiable list of cart items
     */
    public List<CartItem> getCartItems() {
        return Collections.unmodifiableList(cartItems);
    }

    public CartItem getCartItem(UUID cartItemId) {
        return getCartItems().stream()
                .filter(item -> item.getId().equals(cartItemId))
                .findFirst()
                .orElseThrow(() -> new CartItemNotFoundException(cartItemId));
    }


    /**
     * Retrieves a cart item by its identifier.
     *
     * @param cartItemId the identifier of the cart item
     * @return the matching cart item
     * @throws CartItemNotFoundException if no item with the given identifier exists
     */
    public void updateItem(UUID itemId, Integer quantity) {

        if(itemId == null) {
            throw new IllegalArgumentException("itemId cannot be null");
        }

        if(quantity == null) {
            throw new IllegalArgumentException("quantity cannot be null");
        }

        if(quantity <= 0) {
            throw new InvalidCartItemQuantityException(quantity);
        }

        CartItem item = getCartItem(itemId);

        if(quantity > item.getAvailableQuantity()) {
            throw new InsufficientStockException(item);
        }

        item.setQuantity(quantity);

    }


    /**
     * Updates the quantity of an existing cart item after validating the requested
     * quantity and stock availability.
     *
     * @param itemId the identifier of the cart item to update
     * @param quantity the new quantity
     * @throws IllegalArgumentException if the item ID or quantity is null
     * @throws InvalidCartItemQuantityException if the quantity is zero or negative
     * @throws CartItemNotFoundException if the cart item does not exist
     * @throws InsufficientStockException if the requested quantity exceeds available stock
     */
    public void removeItem(UUID itemId) {

        if(itemId == null) {
            throw new IllegalArgumentException("itemId cannot be null");
        }

        CartItem item = getCartItem(itemId);
        cartItems.remove(item);

    }

    public void clearCart() {
        cartItems.clear();
    }
}
