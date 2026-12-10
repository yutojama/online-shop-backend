package com.portshop.order_service.cart.infrastructure.persistence.entity;

import com.fasterxml.jackson.annotation.JsonBackReference;
import com.portshop.order_service.cart.domain.enums.Size;
import jakarta.persistence.*;
import lombok.*;
import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.UpdateTimestamp;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.UUID;

/**
 * Persistence entity representing an individual item in a shopping cart.
 *
 * <p>Each cart item belongs to a {@link CartEntity} and stores the product
 * information selected by the user, including its size, quantity, pricing,
 * availability, and delivery information.</p>
 *
 * <p>This entity is the owning side of the bidirectional relationship with
 * {@link CartEntity}. The {@code cart_id} foreign key is maintained through
 * the {@code cart} association.</p>
 *
 * <p>Product-related information is stored as a snapshot in the cart item.
 * This allows the cart to retain the relevant product details even when
 * information in the product catalog changes.</p>
 *
 * <p>The {@code createdAt} and {@code updatedAt} fields are automatically
 * managed by Hibernate when the entity is persisted and updated.</p>
 *
 * @see CartEntity
 * @see Size
 */

@Entity
@Table(name = "cart_items")
@Builder
@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
public class CartItemEntity {

    /** Unique identifier of the cart item. */
    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    private UUID id;

    /** Identifier of the shop offering the product. */
    @Column(nullable = false)
    private UUID shopId;

    /** Number of units of this product in the cart. */
    @Column(nullable = false)
    private Integer quantity;

    /** Selected size of the product, stored as its enum name. */
    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private Size size;

    /** Identifier of the specific product item or variant. */
    @Column(nullable = false)
    private UUID itemId;

    @Column(nullable = false)
    private UUID productId;

    @Column(nullable = false)
    private String productName;

    /** Image reference or URL associated with the product. */
    @Column(nullable = false)
    private String image;

    @Column(precision = 10, scale = 2, nullable = false)
    private BigDecimal unitPrice;

    @Column(precision = 10, scale = 2, nullable = true)
    private BigDecimal discountPrice;

    @Column(nullable = false)
    private Integer daysOfDelivery;

    @Column(nullable = false)
    private Integer availableQuantity;

    /**
     * Cart to which this item belongs.
     *
     * <p>This is the owning side of the relationship and maintains the
     * {@code cart_id} foreign key in the {@code cart_items} table.</p>
     */
    @ManyToOne
    @JoinColumn(name = "cart_id")
    @JsonBackReference
    private CartEntity cart;

    @CreationTimestamp
    @Column(nullable = false, updatable = false)
    private LocalDateTime createdAt;

    @UpdateTimestamp
    @Column(nullable = false)
    private LocalDateTime updatedAt;

}
