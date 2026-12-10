package com.portshop.order_service.cart.infrastructure.persistence.entity;

import com.fasterxml.jackson.annotation.JsonManagedReference;
import jakarta.persistence.*;
import lombok.*;

import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

/**
 * Persistence entity representing a shopping cart.
 *
 * <p>A cart belongs to a single user, identified by their
 * Keycloak user ID, and contains a collection of cart items.</p>
 *
 * <p>The relationship with {@link CartItemEntity} is bidirectional.
 * CartEntity is the inverse side of the relationship, while
 * CartItemEntity owns the foreign key through its {@code cart}
 * association.</p>
 *
 * <p>Cart items are persisted and removed through cascading.
 * The {@code orphanRemoval} setting ensures that items removed
 * from the cart collection are also deleted from the database.</p>
 *
 * @see CartItemEntity
 */
@Entity
@Table(name = "carts")
@Builder
@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
public class CartEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    private UUID id;

    /** Identifier of the user owning the cart. */
    @Column(nullable = false, unique = true)
    private String userId;

    /**
     * Items belonging to this cart.
     *
     * <p>This is the inverse side of the bidirectional relationship.
     * The foreign key is maintained by {@link CartItemEntity}.</p>
     *
     * <p>Changes to this collection are cascaded to the associated
     * entities. Removing an item from the collection also triggers
     * its deletion through orphan removal.</p>
     */
    @OneToMany(
            mappedBy = "cart",
            cascade = CascadeType.ALL,
            orphanRemoval = true
    )
    @JsonManagedReference
    @Builder.Default
    private List<CartItemEntity> cartItems = new ArrayList<>();

    /**
     * Adds an item to this cart and establishes the bidirectional
     * relationship between the cart and the item.
     *
     * @param cartItem the item to add
     */
    public void addCartItem(CartItemEntity cartItem) {
        cartItems.add(cartItem);
        cartItem.setCart(this);
    }

    /**
     * Removes an item from this cart and clears its association
     * with the cart.
     *
     * <p>If this entity is managed by Hibernate, orphan removal
     * causes the removed item to be deleted from the database
     * when the persistence context is flushed.</p>
     *
     * @param cartItem the item to remove
     */
    public void removeCartItem(CartItemEntity cartItem) {
        cartItems.remove(cartItem);
        cartItem.setCart(null);
    }

}
